import { BrowserRouter as Router, Routes, Route, Link, useLocation } from 'react-router-dom';
import HomePage from './pages/HomePage';
import RecosPage from './pages/RecosPage';
import { Film, User } from 'lucide-react';

function NavLink({ to, children, icon: Icon }) {
  const location = useLocation();
  const isActive = location.pathname === to;
  return (
    <Link to={to} className={isActive ? 'active' : ''} style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
      <Icon size={18} />
      {children}
    </Link>
  );
}

function App() {
  return (
    <Router>
      <div className="container">
        <header>
          <h1>Movie Recommender</h1>
          <nav style={{ display: 'flex' }}>
            <NavLink to="/" icon={Film}>Movies</NavLink>
            <NavLink to="/recommendations" icon={User}>Recommendations</NavLink>
          </nav>
        </header>

        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/recommendations" element={<RecosPage />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
