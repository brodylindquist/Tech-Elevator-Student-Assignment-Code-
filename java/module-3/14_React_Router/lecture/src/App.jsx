import { useState, useEffect } from 'react';
import AppHeader from './components/AppHeader/AppHeader';
import AppFooter from './components/AppFooter';
import MainNav from './components/MainNav/MainNav';
import { UserContext } from './context/UserContext';
import AuthService from './services/AuthService';
import axios from 'axios';

export default function App() {
  const [user, setUser] = useState(null);

  function handleLogin(userData) {
    setUser(userData);
  }

  function handleLogout() {
    // Remove auth data from local storage
    localStorage.removeItem('user');
    localStorage.removeItem('token');

    // Clear auth token from axios
    delete axios.defaults.headers.common['Authorization'];

    // Clear the auth context
    setUser(null);
  }

  // When a user comes back to the app or refreshes the page, check for user/token in local storage and validate it
  useEffect(() => {
    const user = JSON.parse(localStorage.getItem('user'));
    const token = localStorage.getItem('token');

    if (user && token) {
      // Set the token in the axios default headers
      axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;

      // Make API request to ensure token is still valid
      AuthService.getUserProfile(user.id)
        .then((response) => {
          // Token is still valid, act like user just logged in
          handleLogin(response.data);
        })
        .catch(() => {
          // Token is not valid, act lke user just logged out
          handleLogout();
        });
    }
  }, []);

  return (
    // Wrap application with <BrowserRouter> to provide router context to <Routes> and <Route>
    <div id="book-app">
        <UserContext.Provider value={user}>
          <AppHeader title="Bookmark Manager" />
          <MainNav />
          <main id="main-content">
            {/* Declare <Routes> where content should be displayed in your hierarchy */}

              {/* Declare a <Route> component for each view */}
          </main>
          <AppFooter />
        </UserContext.Provider>
    </div>
  );
}
