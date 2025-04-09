import LoginView from '../views/LoginView/LoginView';
import MyBookmarksView from '../views/MyBookmarksView/MyBookmarksView';
import PublicBookmarksView from '../views/PublicBookmarksView/PublicBookmarksView';

export default function ViewManager({ viewName, onLogin, user }) {

  function handleLogin(userData) {
    onLogin(userData);
  }

  return (
    <main id="main-content">
      {viewName === 'LOGIN' && <LoginView onLogin={handleLogin} />}
      {user && viewName === 'USER' && <MyBookmarksView />}
      {viewName === 'PUBLIC' && <PublicBookmarksView user={user} />}
    </main>
  );
}
