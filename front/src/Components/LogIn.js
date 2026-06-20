import React, {useState, useEffect} from 'react';
import {useNavigate, useParams} from 'react-router-dom';


const LogIn = ({onLoginSuccess}) => {
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        username: '',
        password: ''
    })
    const [success, setSuccess] = useState(null);
    const [error, setError] = useState(null);
    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData({...formData, [name]: value});
    }

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError(null);
        setSuccess(null);
        try {
            const response = await fetch('http://localhost:8080/api/users/login', {
                method: 'POST',
                headers: {
                  'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    username: formData.username,
                    password: formData.password
                })
            });
            if (!response.ok) {
                const errorMessage = await response.text();
                throw new Error(errorMessage || 'Error');
            }
            const userData = await response.json();
            setSuccess(userData);
            setLoading(false);
            onLoginSuccess(userData);
            setTimeout(() => { navigate('/'); }, 2000);

        } catch (e) {
            setError(e.message);
            setLoading(false);
        }
    };


    return (
        <div className="Login-container">
            {success ? (
                <div className="Signup-form" style={{ textAlign: "center", padding: "40px 20px" }}>
                    <h2 style={{ color: "green", marginBottom: "15px" }}>Zalogowano jako {success.username}</h2>
                </div>
            ) : (
            <form className="Login-form" onSubmit={handleSubmit}>

                <div className="Input-group">
                    <label htmlFor="login">Login</label>
                    <input type="text" id="login" name="username" value={formData.username} onChange={handleChange} required/>
                </div>

                <div className="Input-group">
                    <label htmlFor="password">Hasło</label>
                    <input type="password" id="password" name="password" value={formData.password} onChange={handleChange} required/>
                </div>

                <button type="submit" className="Login-submit">
                    Zaloguj
                </button>

                <div className="Login-footer">
                    <a href="#">Przypomnij hasło</a><br/><br/>
                    <span>Nie masz konta? </span>
                    <a href="/signup">Zarejestruj się</a>
                </div>

            </form>
                )}
        </div>
    );
};

export default LogIn;
