import React, {useState, useEffect} from 'react';

function ProductList({user}) {
    const [products, setProducts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const fetchProducts = async () => {
            try {
                const response = await fetch('http://localhost:8080/api/products');

                if (!response.ok) {
                    throw new Error('Nie udało się pobrać listy produktów');
                }
                const data = await response.json();
                setProducts(data);
                setLoading(false);
            } catch (err) {
                setError(err.message);
                setLoading(false);
            }
        };

        fetchProducts();

        const handleDelete = async (productId, productName) => {

        }
    }, []);


    if (loading) return <p>Ładowanie produktów...</p>;
    if (error) return <p style={{ color: 'red' }}>Błąd: {error}</p>;
    const isAdmin = user && user.role === 'ADMIN';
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
                    {isAdmin && <th></th>}
                    {isAdmin && <th></th>}
                </tr>
                </thead>
                <tbody>
                {products.map((p, index) => (
                    <tr key={index}>
                        <td>{p.name}</td>
                        <td>{p.categoryName}</td>
                        <td>{p.kcalPer100g}</td>
                        <td>{p.protein}</td>
                        <td>{p.fat}</td>
                        <td>{p.carbs}</td>
                        {isAdmin && <td><button className="video-btn">Edytuj</button></td>}
                        {isAdmin && <td><button className="video-btn">Usuń</button></td>}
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

export default ProductList;