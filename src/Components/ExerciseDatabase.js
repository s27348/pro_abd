import React from 'react';

const ExerciseDatabase = () => {
    const exercises = [
        { id: 1, name: "Przysiady", muscle: "Nogi", category: "Siłowe", videoUrl: "https://youtube.com/..." },
        { id: 2, name: "Pompki", muscle: "Klatka piersiowa", category: "Siłowe", videoUrl: "https://youtube.com/..." },
        { id: 3, name: "Bieganie", muscle: "Całe ciało", category: "Cardio", videoUrl: "https://youtube.com/..." },
        { id: 4, name: "Burpees", muscle: "Całe ciało", category: "Crossfit", videoUrl: "https://youtube.com/..." },
        { id: 5, name: "Plank", muscle: "Brzuch", category: "Izometryczne", videoUrl: "https://youtube.com/..." },
    ];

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
                    <th>Film instruktażowy</th>
                </tr>
                </thead>
                <tbody>
                {exercises.map((ex) => (
                    <tr key={ex.id}>
                        <td>{ex.name}</td>
                        <td>{ex.muscle}</td>
                        <td>
                                <span className={`category-badge ${ex.category.toLowerCase()}`}>
                                    {ex.category}
                                </span>
                        </td>
                        <td>
                            <a href={ex.videoUrl} target="_blank" rel="noreferrer" className="video-btn">
                                Zobacz film
                            </a>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>

            <div className="Database-footer">
                <div className="Pagination">Strona 1 z 5 ↻</div>
            </div>
        </div>
    );
};

export default ExerciseDatabase;