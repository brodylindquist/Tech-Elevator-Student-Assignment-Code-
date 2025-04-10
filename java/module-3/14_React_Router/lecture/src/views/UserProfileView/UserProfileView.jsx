import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import AuthService from '../../services/AuthService';
import BookmarkService from '../../services/BookmarkService';
import PublicBookmarkTable from '../../components/PublicBookmarkTable/PublicBookmarkTable';
import UserProfile from '../../components/UserProfile/UserProfile';
import Notification from '../../components/Notification/Notification';
import LoadingSpinner from '../../components/LoadingSpinner/LoadingSpinner';

import styles from './UserProfileView.module.css';

export default function UserProfileView() {
  const navigate = useNavigate();
  const userId = 1;

  const [notification, setNotification] = useState(null);
  const [isUserLoading, setIsUserLoading] = useState(false);
  const [isTableLoading, setIsTableLoading] = useState(false);
  const [userProfile, setUserProfile] = useState({});
  const [bookmarks, setBookmarks] = useState([]);

  function getUserData() {
    setIsUserLoading(true);
    AuthService.getUserProfile(userId)
      .then((response) => {
        // Update state
        setUserProfile(response.data);
        // Stop loading spinner
        setIsUserLoading(false);
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.' });
          navigate('/logout');
        } else {
          // For any other error, log details and display message for user
          const message = error.response?.message || error.message;
          console.error(`Could not get profile for user ${userId}.`, message);
          setNotification({
            type: 'error',
            message: 'Sorry, unable to access user profile at this time. Please try again later.',
          });
        }
        // Stop loading spinner
        setIsUserLoading(false);
      });
  }

  function getBookmarkData() {
    setIsTableLoading(true);
    BookmarkService.getPublicBookmarksForUser(userId)
      .then((response) => {
        // Update state
        setBookmarks(response.data);
        // Stop loading spinner
        setIsTableLoading(false);
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.' });
          navigate('/logout');
        } else {
          // For any other error, log details and display message for user
          const message = error.response?.message || error.message;
          console.error('Could not get bookmark data for user.', message);
          setNotification({
            type: 'error',
            message: 'Sorry, unable to access bookmark data at this time. Please try again later.',
          });
        }
        // Stop loading spinner
        setIsTableLoading(false);
      });
  }

  useEffect(() => {
    getUserData();
    getBookmarkData();
    // Disable the linter rule about missing dependencies because passing an empty array (or just variables that can change)
    // is valid to have this effect run only once when the component first mounts (or when userId changes)
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [userId]);

  return (
    <div id="view-user-profile">
      <header className={styles.viewHeader}>
        <h2>User Profile</h2>
      </header>

      <Notification notification={notification} clearNotification={() => setNotification(null)} />

      {isUserLoading ? (
        <LoadingSpinner />
      ) : (
        <div className={styles.viewContent}>
          <UserProfile userProfile={userProfile} />

          {isTableLoading ? (
            <LoadingSpinner />
          ) : (
            <>
              <h3>Public Bookmarks</h3>
              <PublicBookmarkTable
                bookmarks={bookmarks}
                refreshData={getBookmarkData}
                hideUser={true}
              />
            </>
          )}
        </div>
      )}
    </div>
  );
}
