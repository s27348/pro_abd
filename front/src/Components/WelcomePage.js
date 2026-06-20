import { Link, Outlet } from "react-router-dom";
import React from "react";

const WelcomePage = ({user}) => {
    return (
            <div className="App-main">
                <div className="side-bar">
                    <ul>
                        <Link to="training-plans" className="link"><li className="item">Gotowe plany treningowe</li></Link>
                        <Link to="product-database" className="link"><li className="item">Baza produktów</li></Link>
                        <Link to="exercise-database" className="link"><li className="item">Baza ćwiczeń</li></Link>
                        {user && user.role === 'APPUSER' && (
                            <>
                                <Link className="link"><li className="item">Twoje plany treningowe</li></Link>
                                <Link className="link"><li className="item">Twoje posiłki</li></Link>
                                <Link className="link"><li className="item">Lista znajomych</li></Link>
                                <Link className="link"><li className="item">Suplementacja</li></Link>
                                <Link className="link"><li className="item">Rankingi</li></Link>
                            </>
                        )}
                        {user && user.role === 'ADMIN' && (
                            <>
                                <Link to="users-database" className="link"><li className="item">Użytkownicy</li></Link>
                            </>
                        )}
                    </ul>
                </div>
                <div className="main-display">
                    <Outlet />
                </div>
            </div>
    );
};

export default WelcomePage;
