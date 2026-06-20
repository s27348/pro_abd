import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';
import React, {useState} from "react";


import './App.css';
import WelcomePage from "./Components/WelcomePage";
import LogIn from "./Components/LogIn";
import Reminder from "./Components/Reminder";
import SignUp from "./Components/SignUp";
import TrainingPlans from "./Components/TrainingPlans";
import ProductDatabase from "./Components/ProductDatabase";
import ExerciseDatabase from "./Components/ExerciseDatabase";
import TrainingDetails from "./Components/TrainingDetails";
import UserDatabase from "./Components/UserDatabase";

function App() {
  const [user, setUser] = useState(()=> {
    const savedUser = sessionStorage.getItem("loggedUser");
    return savedUser ? JSON.parse(savedUser) : null;
  });

  const handleLoginSuccess = (userData) => {
    setUser(userData);
    sessionStorage.setItem("loggedUser", JSON.stringify(userData));
  }

  const handleLogout = () => {
    setUser(null)
    sessionStorage.removeItem("loggedUser");
  };

  return (
    <BrowserRouter>
      <div className="App">
        <header className="App-header">
          <Link to="/" className="link"><h1>NAZWA</h1></Link>
          <div className="Header-buttons">

            {user ? (
                <div style={{ display: 'flex', alignItems: 'center', gap: '15px', color: 'white' }}>
                  <span>Zalogowano jako: <strong>{user.username}</strong></span>
                  <button onClick={handleLogout} className="App-signin">Wyloguj</button>
                </div>
            ) : (
                <>
            <Link to="/login" className="link"><button className="App-signin">Zaloguj</button></Link>
            <Link to="/signup" className="link"><button className="App-signup">Zarejestruj</button></Link>
            </>
            )}
          </div>
            <img src="person1.png" alt="person" />
        </header>
        <Routes>
          <Route path="/" element={<WelcomePage user={user}/>} >
            <Route path="/training-plans">
              <Route index element={<TrainingPlans />} />
              <Route path="/training-plans/:name" element={<TrainingDetails />} />
            </Route>
            <Route path="/product-database" element={<ProductDatabase user={user}/>} />
            <Route path="/exercise-database" element={<ExerciseDatabase user={user}/>} />
            <Route path="/users-database" element={<UserDatabase></UserDatabase>} ></Route>
          </Route>
          <Route path="/login" element={<LogIn onLoginSuccess={handleLoginSuccess} />} />
          <Route path="/signup" element={<SignUp />} />
          <Route path="/reminder" element={<Reminder />} />
        </Routes>
        <footer className="App-footer">

        </footer>
      </div>
    </BrowserRouter>
  );
}

export default App;
