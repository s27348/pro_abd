import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';


import './App.css';
import WelcomePage from "./Components/WelcomePage";
import LogIn from "./Components/LogIn";
import Reminder from "./Components/Reminder";
import SignUp from "./Components/SignUp";
import TrainingPlans from "./Components/TrainingPlans";
import ProductDatabase from "./Components/ProductDatabase";
import ExerciseDatabase from "./Components/ExerciseDatabase";
import TrainingDetails from "./Components/TrainingDetails";

function App() {
  return (
    <BrowserRouter>
      <div className="App">
        <header className="App-header">
          <Link to="/" className="link"><h1>NAZWA</h1></Link>
          <div className="Header-buttons">
            <Link to="/login" className="link"><button className="App-signin">Zaloguj</button></Link>
            <Link to="/signup" className="link"><button className="App-signup">Zarejestruj</button></Link>
          </div>
            <img src="person1.png" alt="person" />
        </header>
        <Routes>
          <Route path="/" element={<WelcomePage />} >
            <Route path="/traing-plans">
              <Route index element={<TrainingPlans />} />
              <Route path="training-details" element={<TrainingDetails />} />
            </Route>
            <Route path="/product-database" element={<ProductDatabase />} />
            <Route path="/exercise-database" element={<ExerciseDatabase />} />
          </Route>
          <Route path="/login" element={<LogIn />} />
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
