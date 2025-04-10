import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './UserProfile.module.css';

export default function UserProfile({ userProfile }) {
  return (
    <div className={styles.userProfile}>
      {userProfile.profileImageUrl ? (
        <img
          className={styles.imgProfile}
          src={userProfile.profileImageUrl}
          alt="profile image"
        />
      ) : (
        <FontAwesomeIcon
          className={styles.imgProfile}
          icon="fa-solid fa-user"
        />
      )}
      <div>
        <div className={styles.userName}>
          {userProfile.displayName
            ? userProfile.displayName
            : userProfile.username}
        </div>
        <p>{userProfile.shortBio}</p>
      </div>
    </div>
  );
}
