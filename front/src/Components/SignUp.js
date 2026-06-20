import React, {useState} from "react";
import {useNavigate, Link} from "react-router-dom";

const SignUp = () => {
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        username: "",
        email: "",
        password: "",
        confirmPassword: "",
    })

    const [success, setSuccess] = useState(null);
    const [error, setError] = useState(null);
    const [loading, setLoading] = useState(false);
    const isPasswordMismatched = formData.confirmPassword.length>0 && formData.password !== formData.confirmPassword;

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData({...formData, [name]: value});
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        if(formData.password!==formData.confirmPassword){
            setError("Passwords don't match");
            return;
        }
        setLoading(true);
        setError(null);
        setSuccess(null);

        try {
            const response = await fetch('http://localhost:8080/api/users/register', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    username: formData.username,
                    email: formData.email,
                    password: formData.password
                })
            });
            const message = await response.text();

            if (!response.ok) {
                throw new Error(message || 'Error');
            }
            setSuccess(message || "Konto zostało utworzone pomyślnie");
            setLoading(false);

            setTimeout(()=>{
                navigate("/login");
            },4000);
        } catch (error) {
            setError(error.message);
            setLoading(false);
        }
    };

    return (
        <div className="Signup-container">
            {success ? (
                <div className="Signup-form" style={{ textAlign: "center", padding: "40px 20px" }}>
                    <h2 style={{ color: "green", marginBottom: "15px" }}>Sukces!</h2>
                    <p style={{ color: "green", marginBottom: "15px" }}>następuje przeniesienie do strony logowania</p>
                </div>
            ) : (
            <form className="Signup-form" onSubmit={handleSubmit}>
                <h2>Utwórz konto</h2>

                <div className="Input-group">
                    <label htmlFor="email">E-Mail</label>
                    <input type="email" id="email" name="email" value={formData.email} onChange={handleChange} required/>
                </div>

                <div className="Input-group">
                    <label htmlFor="login">Login</label>
                    <input type="text" id="login" name="username" value={formData.username} onChange={handleChange} required />
                </div>

                <div className="Input-group">
                    <label htmlFor="password">Hasło</label>
                    <input type="password" id="password" name="password" value={formData.password} onChange={handleChange} required />
                </div>

                <div className="Input-group">
                    <label htmlFor="confirmPassword">Powtórz hasło</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" value={formData.confirmPassword} onChange={handleChange} required />
                    {isPasswordMismatched && (
                        <span style={{ color: 'red', fontSize: '12px', marginTop: '5px', textAlign: 'left' }}>
                            Hasła nie są identyczne
                        </span>
                    )}
                    {!isPasswordMismatched && formData.confirmPassword.length > 0 && (
                        <span style={{ color: 'green', fontSize: '12px', marginTop: '5px', textAlign: 'left' }}>
                            Hasła się zgadzają
                        </span>
                    )}
                </div>

                <button type="submit" className="Signup-submit" disabled={loading || isPasswordMismatched}>
                    Zarejestruj się
                </button>

                <div className="Signup-footer">
                    <span>Masz już konto? </span>
                    <a href="/login">Zaloguj się</a>
                </div>

            </form>
            )};
        </div>
    );
};

export default SignUp;
