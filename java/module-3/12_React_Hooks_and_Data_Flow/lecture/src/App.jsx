import { useEffect, useState } from 'react';
import axios from 'axios';
import styles from './App.module.css';

import AuthService from './services/AuthService';
import AppHeader from './components/AppHeader/AppHeader';
import PublicBookmarksView from './views/PublicBookmarksView/PublicBookmarksView';
import AppFooter from './components/AppFooter';
import MyBookmarksView from './views/MyBookmarksView/MyBookmarksView';

export default function App() {
  const [user, setUser] = useState(null);
  const [viewName, setViewName] = useState('PUBLIC');

  // When a user comes back to the app or refreshes the page, restore user/token from local storage
  useEffect(() => { // only on first render
    const user = localStorage.getItem('user');
    const token = localStorage.getItem('token');

    if (user && token) {
      // Set the token in the axios default headers
      axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
      // Update the auth info in state
      setUser(JSON.parse(user));
    }
  }, []);

  // Mock login and logout until authentication is taught. In a real application, you'd get this from a user authentication service.
  function handleLogin() {
    // hard coded credentials for now
    const username = 'newbie_coder';
    const password = 'password'; // NEVER store passwords in plain text in a real application
    AuthService.login({ username, password })
      .then((response) => {
        // Save auth info to state and local storage
        setUser(response.data.user);
        localStorage.setItem('user', JSON.stringify(response.data.user));
        localStorage.setItem('token', response.data.token);

        // Set the token in the axios default headers
        axios.defaults.headers.common['Authorization'] = `Bearer ${response.data.token}`;

        // Change the view
        setViewName('USER');
      })
      .catch((error) => {
        // Check for a response message, but display a default if that doesn't exist
        const message = error.response?.message || error.message;
        console.log('Login error:', message);
      });
  }

  function handleLogout() {
    // Clear the auth data from state
    setUser(null);
    localStorage.removeItem('user');
    localStorage.removeItem('token');
    // Clear auth token from axios
    delete axios.defaults.headers.common['Authorization'];

    setViewName('PUBLIC');
  }

  return (
    <div id="book-app">
      <AppHeader title="Bookmark Manager" user={user} onLogin={handleLogin} onLogout={handleLogout} />

      <nav className="nav-list">
        {user && (
          <div className="nav-link">
            <a href="#" className={(viewName==='USER') ? styles.navLinkActive : ''}
                onClick={() => setViewName('USER')}>My Bookmarks</a>
          </div>
        )}
        <div className="nav-link">
          <a href="#" className={(viewName==='PUBLIC') ? styles.navLinkActive : ''}
              onClick={() => setViewName('PUBLIC')}>Public Bookmarks</a>
        </div>
      </nav>

      <main id="main-content">
        {(user && viewName === 'USER') &&
            <MyBookmarksView /> }
        {(viewName === 'PUBLIC') &&
            <PublicBookmarksView user={user} /> }
      </main>

      <AppFooter />
    </div>
  );
}
