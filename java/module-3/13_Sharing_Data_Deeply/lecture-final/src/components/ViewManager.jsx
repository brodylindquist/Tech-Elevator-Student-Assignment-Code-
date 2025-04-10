import { useContext } from 'react';
import { UserContext } from '../context/UserContext';
import LoginView from '../views/LoginView/LoginView';
import MyBookmarksView from '../views/MyBookmarksView/MyBookmarksView';
import PublicBookmarksView from '../views/PublicBookmarksView/PublicBookmarksView';

export default function ViewManager({ viewName, onLogin }) {
  const user = useContext(UserContext);

  function handleLogin(userData) {
    onLogin(userData);
  }

  return (
    <main id="main-content">
      {viewName === 'LOGIN' && <LoginView onLogin={handleLogin} />}
      {user && viewName === 'USER' && <MyBookmarksView />}
      {viewName === 'PUBLIC' && <PublicBookmarksView />}
    </main>
  );
}
