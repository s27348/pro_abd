import { Link, Outlet } from "react-router-dom";

const LogIn = () => {
    return (
        <div className="Login-container">
            <form className="Login-form" onSubmit={(e) => e.preventDefault()}>

                <div className="Input-group">
                    <label htmlFor="login">Login</label>
                    <input type="text" id="login" name="login" />
                </div>

                <div className="Input-group">
                    <label htmlFor="password">Hasło</label>
                    <input type="password" id="password" name="password" />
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
        </div>
    );
};

export default LogIn;
