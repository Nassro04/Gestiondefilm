import { useState, useEffect } from 'react';
import axios from 'axios';
import { Star } from 'lucide-react';

function RecosPage() {
    const [users, setUsers] = useState([]);
    const [selectedUser, setSelectedUser] = useState('');
    const [selectedUserObj, setSelectedUserObj] = useState(null);
    const [selectedGenre, setSelectedGenre] = useState('');
    const [recommendations, setRecommendations] = useState([]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        // Fetch users for dropdown
        axios.get('/users/users')
            .then(response => {
                const data = response.data._embedded ? response.data._embedded.users : [];
                setUsers(data);
            })
            .catch(error => console.error("Error fetching users:", error));
    }, []);

    const handleUserChange = (e) => {
        const userId = e.target.value;
        setSelectedUser(userId);
        setSelectedGenre(''); // Reset genre when user changes
        setRecommendations([]);

        if (userId) {
            const user = users.find(u => u._links.self.href === userId);
            setSelectedUserObj(user);
        } else {
            setSelectedUserObj(null);
        }
    };

    const handleGenreChange = (e) => {
        const genre = e.target.value;
        setSelectedGenre(genre);

        if (selectedUser && genre) {
            fetchRecommendations(selectedUser, genre);
        } else {
            setRecommendations([]);
        }
    };

    const fetchRecommendations = (userUrl, genre) => {
        setLoading(true);

        // Extract ID from HREF manually as fallback
        const urlParts = userUrl.split('/');
        const actualId = urlParts[urlParts.length - 1];

        // Prepare query param
        const query = genre ? `?genre=${genre}` : '';

        axios.get(`/recommendations/recommendations/${actualId}${query}`)
            .then(response => {
                setRecommendations(response.data);
                setLoading(false);
            })
            .catch(error => {
                console.error("Error fetching recommendations:", error);
                setLoading(false);
                setRecommendations([]);
            });
    };

    return (
        <div>
            <div style={{ marginBottom: '2rem', textAlign: 'center' }}>
                <h2>Personalized Recommendations</h2>
                <p style={{ color: 'var(--secondary-color)', marginBottom: '1.5rem' }}>
                    Select a user and their favorite genre to get tailored suggestions.
                </p>

                <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: '1rem' }}>
                    <select onChange={handleUserChange} value={selectedUser} style={{ padding: '0.5rem', borderRadius: '4px', border: '1px solid #ced4da', width: '300px' }}>
                        <option value="">1. Select a User...</option>
                        {users.map(user => (
                            <option key={user._links.self.href} value={user._links.self.href}>
                                {user.nom} ({user.email})
                            </option>
                        ))}
                    </select>

                    {selectedUserObj && (
                        <select onChange={handleGenreChange} value={selectedGenre} style={{ padding: '0.5rem', borderRadius: '4px', border: '1px solid #ced4da', width: '300px' }}>
                            <option value="">2. Select ANY Genre...</option>
                            {['Sci-Fi', 'Drama', 'Action', 'Comedy', 'Horror', 'Romance', 'Fantasy', 'Animation', 'Crime', 'History'].map((genre, index) => (
                                <option key={index} value={genre}>
                                    {genre}
                                </option>
                            ))}
                        </select>
                    )}
                </div>
            </div>

            {loading && <div style={{ textAlign: 'center', margin: '2rem' }}>Generating {selectedGenre} recommendations...</div>}

            <div className="grid">
                {recommendations.map((movie, index) => (
                    <div key={index} className="card" style={{ borderColor: '#ffe69c', backgroundColor: '#fff9e6' }}>
                        {movie.posterUrl ? (
                            <img src={movie.posterUrl} alt={movie.titre} style={{ width: '100%', height: '300px', objectFit: 'cover', borderRadius: '8px', marginBottom: '1rem' }} />
                        ) : (
                            <div style={{ height: '200px', backgroundColor: '#fff3cd', borderRadius: '8px', marginBottom: '1rem', display: 'flex', alignItems: 'center', justifyContent: 'center', color: '#ffc107' }}>
                                <Star size={48} fill="#ffc107" />
                            </div>
                        )}
                        <h3>{movie.titre}</h3>
                        <p style={{ color: '#495057', fontSize: '0.9rem', lineHeight: '1.5' }}>{movie.description}</p>
                        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginTop: '1rem' }}>
                            <span className="tag" style={{ backgroundColor: '#fff3cd', color: '#856404' }}>{movie.genre}</span>
                            <span style={{ fontSize: '0.9rem', color: '#6c757d' }}>{movie.annee}</span>
                        </div>
                    </div>
                ))}
            </div>

            {!loading && selectedUser && selectedGenre && recommendations.length === 0 && (
                <div style={{ textAlign: 'center', marginTop: '2rem', color: 'var(--secondary-color)' }}>
                    No {selectedGenre} recommendations found for this user.
                </div>
            )}
        </div>
    );
}

export default RecosPage;
