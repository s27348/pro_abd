import React, {useEffect, useState} from 'react';

function ExerciseList({user}) {
    const [exercise, setExercise] = React.useState([]);
    const [loading, setLoading] = React.useState(true);
    const[error, setError] = React.useState(null);

    useEffect(() => {
        const fetchExercise = async () => {
            try
            {
                const response = await fetch('http://localhost:8080/api/exercises');
                if (!response.ok) {
                    throw new Error("Nie udało się pobrać listy ćwiczeń")
                }
                const data = await response.json();
                setExercise(data);
                setLoading(false);
            } catch (error) {
                setError(error.message);
                setLoading(false);
            }
        };
        fetchExercise();
    }, []);

    if (loading) return <div className="Exercise-container-table"><p>Ładowanie ćwiczeń...</p></div>;
    if (error) return <div className="Exercise-container-table"><p style={{ color: 'red' }}>Błąd: {error}</p></div>;
    const isAdmin = user && user.role === 'ADMIN';
    return (
        <div className="Exercise-container-table">
            <h2>Baza ćwiczeń</h2>

            <div className="Exercise-search-table">
                <input type="text" placeholder="Wyszukaj ćwiczenie" />
                <span className="Search-icon-table">🔍</span>
            </div>

            <table className="Exercise-table">
                <thead>
                <tr>
                    <th>Nazwa ćwiczenia</th>
                    <th>Partia mięśniowa</th>
                    <th>Kategoria</th>
                    <th>Kcal/h</th>
                    <th>Film instruktażowy</th>
                    {isAdmin && <th></th>}
                    {isAdmin && <th></th>}
                </tr>
                </thead>
                <tbody>
                {exercise.map((ex, index) => (
                    <tr key={index}>
                        <td>{ex.name}</td>
                        <td>{ex.bodyParts && ex.bodyParts.join(', ')}</td>
                        <td>
                            {ex.categories && ex.categories.join(', ')}
                        </td>
                        <td> {ex.kcalPerHour} kcal</td>
                        <td>
                            <a href={ex.videoURL} target="_blank" rel="noreferrer" className="video-btn">
                                Zobacz film
                            </a>
                        </td>
                        {isAdmin && <td><button className="video-btn">Edytuj</button></td>}
                        {isAdmin && <td><button className="video-btn">Usuń</button></td>}
                    </tr>
                ))}
                </tbody>
            </table>

            <div className="Database-footer">
                <div className="Pagination">Strona 1 z 5 ↻</div>
            </div>
        </div>
    );
}

export default ExerciseList;