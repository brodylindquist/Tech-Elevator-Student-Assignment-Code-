import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';

import styles from './MainNav.module.css';

/*
 * Base styling for the MainNav is found in the global.css file, but it uses additional styles in
 * its own CSS Module MainNav.module.css, isolating these styles from the rest of the application.
 */
export default function MainNav({ viewName, onNavChange }) {
  const user = useContext(UserContext);

  return (
    <nav className="nav-list">
      {user ? (
        <div className="nav-link">
          <a href="#" className={(viewName === 'USER') ? styles.navLinkActive : ''}
              onClick={() => onNavChange('USER')}>My Bookmarks</a>
        </div>
      ) : (
        <div className="nav-link">
          <a href="#" className={(viewName === 'LOGIN') ? styles.navLinkActive : ''}
              onClick={() => onNavChange('LOGIN')}>Login</a>
        </div>
      )}
      <div className="nav-link">
        <a href="#" className={(viewName === 'PUBLIC') ? styles.navLinkActive : ''}
            onClick={() => onNavChange('PUBLIC')}>Public Bookmarks</a>
      </div>
    </nav>
  );
}
