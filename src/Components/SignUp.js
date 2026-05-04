import { Link, Outlet } from "react-router-dom";

const SignUp = () => {
    return (
        <div className="Signup-container">
            <form className="Signup-form" onSubmit={(e) => e.preventDefault()}>

                <div className="Input-group">
                    <label htmlFor="login">Login</label>
                    <input type="text" id="login" name="login" />
                </div>

                <div className="Input-group">
                    <label htmlFor="password">Hasło</label>
                    <input type="password" id="password" name="password" />
                </div>

                <div className="Input-group">
                    <label htmlFor="confirmPassword">Powtórz hasło</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" />
                </div>

                <button type="submit" className="Signup-submit">
                    Zarejestruj się
                </button>

                <div className="Signup-footer">
                    <span>Masz już konto? </span>
                    <a href="/login">Zaloguj się</a>
                </div>

            </form>
        </div>
    );
};

export default SignUp;
