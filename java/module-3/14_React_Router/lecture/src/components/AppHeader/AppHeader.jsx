import { Link } from 'react-router-dom';
import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './AppHeader.module.css';

/*
 * The AppHeader inherits some base styles from the global.css, but manages additional styles in
 * its own CSS Module AppHeader.module.css, isolating these styles from the rest of the application.
 */
export default function AppHeader({ title }) {
  const user = useContext(UserContext);

  return (
    <header id="app-header" className={styles.headerGrid}>
      <div id="app-info" className={styles.infoGrid}>
        <img className="app-logo" src="/images/logo.png" alt="app logo" />
        <h1>{title}</h1>
      </div>
      {user && (
        <div className={styles.userInfo}>
          <div className={styles.userLogout}>
            <div className={styles.userName}>
              {user.displayName ? user.displayName : user.username}
            </div>
            <Link to="/logout">Logout</Link>
          </div>
          {user.profileImageUrl ? (
            <img
              className={styles.imgProfile}
              src={user.profileImageUrl}
              alt="profile image"
            />
          ) : (
            <FontAwesomeIcon
              className={styles.imgProfile}
              icon="fa-solid fa-user"
            />
          )}
        </div>
      )}
    </header>
  );
}
