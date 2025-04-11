import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';
import AuthService from '../../services/AuthService';
import EditProfileForm from '../../components/EditProfileForm/EditProfileForm';
import Notification from '../../components/Notification/Notification';
import LoadingSpinner from '../../components/LoadingSpinner/LoadingSpinner';

import styles from './MyProfileView.module.css';

export default function MyProfileView({ updateUser }) {
  const user = useContext(UserContext);
  const navigate = useNavigate();

  const [notification, setNotification] = useState(null);
  const [isLoading, setIsLoading] = useState(false);
  const [userProfile, setUserProfile] = useState({});

  // Get the profile data from the server
  function getPageData() {
    const id = user.id;

    setIsLoading(true);

    AuthService.getUserProfile(id)
      .then((response) => {
        // Update state
        setUserProfile(response.data);

        // Stop loading spinner
        setIsLoading(false);
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.' });
          navigate('/logout');
        } else {
          // For any other error, log details and display message for user
          let response = error.response;
          console.error(
            `Could not get user profile for user id ${id}.`,
            response.message
          );
          setNotification({
            type: 'error',
            message: 'Sorry, unable to access the user profile at this time. Please try again later.',
          });
        }
        // Stop loading spinner
        setIsLoading(false);
      });
  }

  useEffect(() => {
    getPageData();
    // Disable the linter rule about missing dependencies because passing an empty array is valid to have this effect run only once when the component first mounts
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <div id="view-my-profile">
      <header className={styles.viewHeader}>
        <h2>My Profile</h2>
      </header>

      <Notification notification={notification} clearNotification={() => setNotification(null)} />

      {isLoading ? (
        <LoadingSpinner />
      ) : (
        <div id="view-content">
          <EditProfileForm userProfile={userProfile} updateUser={updateUser} setNotification={setNotification} />
        </div>
      )}
    </div>
  );
}
