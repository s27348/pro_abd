import React from 'react';
import {Link} from "react-router-dom";

const TrainingPlans = () => {
    const plans = [
        {
            id: 1,
            title: "TURBO spalacz",
            description: "TURBO SPALACZ ma sprawić, że pot będzie kapał z Ciebie szybciej niż sok z dojrzałego ananasa. To trening typu HIIT, który podkręca Twój metabolizm na najwyższe obroty..."
        },
        {
            id: 2,
            title: "GIGA POMPA",
            description: "GIGA POMPA to nie jest zwykły trening – to protokół ukierunkowany na maksymalną hipertrofię sarkoplazmatyczną. Krótko mówiąc: pompujemy mięśnie do granic możliwości..."
        }
    ];

    return (
        <div className="Cards-wrapper">
            <div className="Cards-list">
                {plans.map(plan => (
                    <div className="Training-card" key={plan.id}>
                        <h2>{plan.title}</h2>
                        <p>{plan.description}</p>
                        <Link to="training-details">
                            <button className="btn-check">SPRAWDZAM</button>
                        </Link>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default TrainingPlans;