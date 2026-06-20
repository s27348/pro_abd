import React, {useState, useEffect} from 'react';
import {Link} from "react-router-dom";

function TrainingPlans() {
    const [trainingPlans, setTrainingPlans] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const fetchTrainingPlans = async () => {
            try {
                const response = await fetch('http://localhost:8080/api/readyplans');
                if (!response.ok) {
                    throw new Error('Nie udało się wczytać planów treningowych')
                }
                const data = await response.json();
                setTrainingPlans(data);
                setLoading(false);
            } catch (error) {
                setError(error.message);
                setLoading(false);
            }
        };
        fetchTrainingPlans();
    },[]);

    if(loading) return <p>Ładowanie gotowych planów treningowych</p>;
    if(error) return <p style={{ color: 'red' }}>Błąd: {error}</p>;

    return (
        <div className="Cards-wrapper">
            <div className="Cards-list">
                {trainingPlans.map(plan => (
                    <div className="Training-card">
                        <h2>{plan.name}</h2>
                        <p>{plan.description}</p>
                        <Link to={`/training-plans/${encodeURIComponent(plan.name)}`}>
                        <button className="btn-check">SPRAWDZAM</button>
                        </Link>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default TrainingPlans;