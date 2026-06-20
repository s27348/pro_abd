import React, {useState, useEffect} from "react";

function UserList() {
    const [users, setUsers] = useState([]);
    const [error, setError] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchUsers = async () => {
            try {
                const response = await fetch("http://localhost:8080/api/users");
                if (!response.ok) {
                    throw new Error('Nie udało się pobrać listy użytkowników')
                }
                const data = await response.json();
                setUsers(data);
                setLoading(false);
        } catch (error) {
            setError(error.message);
            setLoading(false);
            }
        };
        fetchUsers();
    },[]);

    if(loading) return <p>Loading...</p>;
    if (error) return <p>Error: {error.message}</p>;
    return (
        <div className="Database-container">
            <h2>Użytkownicy</h2>
            <table className="">
                <thead>
                <tr className="Table-Header">
                    <th>Username</th>
                    <th>Data dołączenia</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                {users.map((u, index) => (
                    <tr key={index}>
                        <td>{u.username}</td>
                        <td>{u.createdAt}</td>
                        <td><button className="video-btn">USUN</button></td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    )
}
export default UserList;