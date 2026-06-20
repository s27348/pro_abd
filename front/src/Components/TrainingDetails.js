import React, {useState, useEffect} from 'react';
import {useNavigate, useParams} from 'react-router-dom';

const TrainingDetails = () => {
    const navigate = useNavigate();
    const { name} = useParams();
    const [planDetails, setPlanDetails] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const fetchPlanDetails = async () => {
            try{
                const response = await fetch(`http://localhost:8080/api/readyplans/${encodeURIComponent(name)}`);
                if (!response.ok) {throw new Error("Could not find plan!");}
                const data = await response.json();
                setPlanDetails(data);
                setLoading(false);
            } catch (error) {
                setError(error.message);
                setLoading(false);
            }
        };
        fetchPlanDetails();
    }, [name]);

    if (loading) return <div className="Training-details-container"><p>Ładowanie szczegółów treningu...</p></div>;
    if (error) return <div className="Training-details-container"><p style={{ color: 'red' }}>Błąd: {error}</p></div>;
    if (!planDetails) return <div className="Training-details-container"><p>Nie znaleziono planu.</p></div>;


    return (
        <div className="Training-details-container">
            <div className="Details-info-section">
                <div className="Info-card">
                    <h3>{planDetails.name}</h3>
                    <button className="start-training-btn">ZACZNIJ TRENING</button>
                </div>
            </div>

            <div className="Details-table-section">
                <table className="Details-table">
                    <thead>
                    <tr>
                        <th>Ćwiczenie</th>
                        <th>Serie</th>
                        <th>Powtórzenia</th>
                    </tr>
                    </thead>
                    <tbody>
                    {planDetails.exercises && planDetails.exercises.map((ex, index) => (
                        <tr key={index}>
                            <td>{ex.exerciseName}</td>
                            <td>{ex.targetSets}</td>
                            <td>{ex.targetReps}</td>
                        </tr>
                    ))}
                    </tbody>
                </table>

                <button className="btn-back" onClick={() => navigate(-1)}>
                    POWRÓT
                </button>
            </div>
        </div>
    );
};

export default TrainingDetails;