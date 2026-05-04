import React from 'react';
import { useNavigate } from 'react-router-dom';

const TrainingDetails = () => {
    const navigate = useNavigate();
    const exercises = [
        { id: 1, name: "Przysiady", series: 3, reps: 12, weight: "60kg" },
        { id: 2, name: "Wykroki", series: 3, reps: 10, weight: "20kg" },
        { id: 3, name: "Prostowanie nóg", series: 4, reps: 15, weight: "40kg" },
        { id: 4, name: "Uginanie nóg", series: 4, reps: 15, weight: "30kg" },
        { id: 5, name: "Wspięcia na palce", series: 3, reps: 20, weight: "BW" },
    ];

    return (
        <div className="Training-details-container">
            <div className="Details-info-section">
                <div className="Info-card">
                    <h3>GIGA POMPA</h3>
                    <p>GIGA POMPA to nie jest zwykły trening – to protokół ukierunkowany na maksymalną hipertrofię...</p>
                    <div className="Info-stats">
                        <div className="stat-item"><strong>Czas:</strong> 45-60 min</div>
                        <div className="stat-item"><strong>Trudność:</strong> Średnia</div>
                    </div>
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
                        <th>Ciężar</th>
                    </tr>
                    </thead>
                    <tbody>
                    {exercises.map(ex => (
                        <tr key={ex.id}>
                            <td>{ex.id}. {ex.name}</td>
                            <td>{ex.series}</td>
                            <td>{ex.reps}</td>
                            <td>{ex.weight}</td>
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