import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';

export default function MainNav() {
  const user = useContext(UserContext);

  return (
    <nav className="nav-list">
      {user ? (
        <>
          <div className="nav-link">
            <a className={window.location.pathname === ('/myProfile') ? 'active' : ''} href="/myProfile">
              Profile
            </a>
          </div>
          <div className="nav-link">
            <a className={window.location.pathname === ('/bookmarks') ? 'active' : ''} href="/bookmarks">
              My Bookmarks
            </a>
          </div>
        </>
      ) : (
        <div className="nav-link">
          <a className={window.location.pathname === ('/login') ? 'active' : ''} href="/login">
            Login
          </a>
        </div>
      )}
      <div className="nav-link">
        <a className={window.location.pathname === ('/publicBookmarks') ? 'active' : ''} href="/publicBookmarks">
          Public Bookmarks
        </a>
      </div>
    </nav>
  );
}
