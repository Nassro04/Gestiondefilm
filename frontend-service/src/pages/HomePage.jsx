import { useState, useEffect } from 'react';
import axios from 'axios';
import { Play } from 'lucide-react';

function HomePage() {
    const [movies, setMovies] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        axios.get('/movies/movies')
            .then(response => {
                // Spring Data REST returns result in _embedded
                const data = response.data._embedded ? response.data._embedded.movies : [];
                setMovies(data);
                setLoading(false);
            })
            .catch(err => {
                console.error("Error fetching movies:", err);
                setError(err.message || "Unknown Error");
                setLoading(false);
            });
    }, []);

    if (loading) return <div style={{ textAlign: 'center', marginTop: '4rem' }}>Loading movies...</div>;

    return (
        <div>
            <div style={{ marginBottom: '2rem' }}>
                <h2>Available Movies</h2>
                <p style={{ color: 'var(--secondary-color)' }}>Browse our extensive collection of films.</p>
            </div>

            <div className="grid">
                {movies.map(movie => (
                    <div key={movie._links.self.href} className="card">
                        {movie.posterUrl ? (
                            <img src={movie.posterUrl} alt={movie.titre} style={{ width: '100%', height: '300px', objectFit: 'cover', borderRadius: '8px', marginBottom: '1rem' }} />
                        ) : (
                            <div style={{ height: '300px', backgroundColor: '#e9ecef', borderRadius: '8px', marginBottom: '1rem', display: 'flex', alignItems: 'center', justifyContent: 'center', color: '#adb5bd' }}>
                                <Play size={48} />
                            </div>
                        )}
                        <h3>{movie.titre}</h3>
                        <p style={{ color: '#495057', fontSize: '0.9rem', lineHeight: '1.5' }}>{movie.description}</p>
                        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginTop: '1rem' }}>
                            <span className="tag">{movie.genre}</span>
                            <span style={{ fontSize: '0.9rem', color: '#6c757d' }}>{movie.annee}</span>
                        </div>
                    </div>
                ))}
            </div>

            {error && (
                <div style={{ textAlign: 'center', color: 'red', marginTop: '2rem' }}>
                    <p>Error connecting to server: {error}</p>
                    <p style={{ fontSize: '0.8rem', color: '#666' }}>Please ensure ALL backend services (Discovery, Gateway, Movie) are running.</p>
                </div>
            )}

            {movies.length === 0 && !loading && !error && (
                <p style={{ textAlign: 'center', color: 'var(--secondary-color)' }}>No movies found. Please initialize the database.</p>
            )}
        </div>
    );
}

export default HomePage;
