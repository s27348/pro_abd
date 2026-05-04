import { Link, Outlet } from "react-router-dom";

const WelcomePage = () => {
    return (
            <div className="App-main">
                <div className="side-bar">
                    <ul>
                        <Link to="traing-plans" className="link"><li className="item">Gotowe plany treningowe</li></Link>
                        <Link to="product-database" className="link"><li className="item">Baza produktów</li></Link>
                        <Link to="exercise-database" className="link"><li className="item">Baza ćwiczeń</li></Link>
                    </ul>
                </div>
                <div className="main-display">
                    <Outlet />
                </div>
            </div>
    );
};

export default WelcomePage;
