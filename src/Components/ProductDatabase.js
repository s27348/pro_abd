import React from 'react';

const ProductDatabase = () => {
    const products = [
        { name: "Ananas", type: "Owoc", kcal: 50, protein: 0.5, fat: 0.1, carbs: 13 },
        { name: "Awokado", type: "Owoc", kcal: 160, protein: 2, fat: 15, carbs: 8.5 },
        { name: "Banan", type: "Owoc", kcal: 89, protein: 1.1, fat: 0.3, carbs: 23 },
        { name: "Bób", type: "Warzywo", kcal: 88, protein: 8, fat: 0.7, carbs: 18 },
        { name: "Brokuł", type: "Warzywo", kcal: 34, protein: 2.8, fat: 0.4, carbs: 6.6 },
        { name: "Brukselka", type: "Warzywo", kcal: 43, protein: 3.4, fat: 0.3, carbs: 9 },
    ];

    return (
        <div className="Database-container">
            <h2>Baza produktów</h2>

            <table className="Product-table">
                <thead>
                <tr className="Table-Header">
                    <th>Nazwa</th>
                    <th>Rodzaj</th>
                    <th>kcal/100g</th>
                    <th>Białko</th>
                    <th>Tłuszcz</th>
                    <th>Węglowodany</th>
                </tr>
                </thead>
                <tbody>
                {products.map((p, index) => (
                    <tr key={index}>
                        <td>{p.name}</td>
                        <td>{p.type}</td>
                        <td>{p.kcal}</td>
                        <td>{p.protein}</td>
                        <td>{p.fat}</td>
                        <td>{p.carbs}</td>
                    </tr>
                ))}
                </tbody>
            </table>

            <div className="Database-footer">
                <div className="Pagination">
                    Strona 1 z 30 <span className="Refresh-icon">↻</span>
                </div>
                <div className="Search-bar">
                    <span className="Search-icon">🔍</span>
                    <input type="text" placeholder="Wyszukaj produkt" />
                </div>
            </div>
        </div>
    );
};

export default ProductDatabase;