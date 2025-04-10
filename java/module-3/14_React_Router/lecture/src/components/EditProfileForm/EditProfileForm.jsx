import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import AuthService from '../../services/AuthService';

import styles from './EditProfileForm.module.css';

export default function EditProfileForm({ userProfile, updateUser, setNotification }) {
  const navigate = useNavigate();

  // Since the username isn't editable, it's not copied into state
  const [displayName, setDisplayName] = useState(userProfile.displayName || '');
  const [profileImageUrl, setProfileImageUrl] = useState(
    userProfile.profileImageUrl || ''
  );
  const [shortBio, setShortBio] = useState(userProfile.shortBio || '');

  function handleSubmit(event) {
    event.preventDefault();

    // Assemble object for API request
    const payload = { ...userProfile, displayName, profileImageUrl, shortBio };
    // Remove any role information
    delete payload.authorities;

    AuthService.updateUserProfile(payload)
      .then((response) => {
        // Dispatch success message
        setNotification({ type: 'success', message: 'Profile update successful' });

        updateUser(response.data);

        // Navigate to the home page
        navigate('/');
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
            'Could not update user profile.',
            payload,
            response.message
          );
          setNotification({
            type: 'error',
            message: 'Sorry, unable to update the user profile at this time. Please try again later.',
          });
        }
      });
  }

  function handleCancel() {
    // Clear form data and navigate home
    setDisplayName('');
    setProfileImageUrl('');
    setShortBio('');
    navigate('/');
  }

  return (
    <form onSubmit={handleSubmit}>
      <div className={styles.formControl}>
        <label className={styles.formLabel}>Username:</label>
        <div id="userName" className={styles.formInput}>
          {userProfile.username}
        </div>
      </div>
      <div className={styles.formControl}>
        <label htmlFor="displayName" className={styles.formLabel}>
          Display Name:
        </label>
        <input
          type="text"
          id="displayName"
          className={styles.formInput}
          value={displayName}
          size="40"
          autoFocus
          onChange={(event) => setDisplayName(event.target.value)}
        />
      </div>
      <div className={styles.formControl}>
        <label htmlFor="imageUrl" className={styles.formLabel}>
          Profile Image Url:
        </label>
        <input
          type="text"
          id="imageUrl"
          className={styles.formInput}
          value={profileImageUrl}
          size="82"
          onChange={(event) => setProfileImageUrl(event.target.value)}
        />
      </div>
      <div className={styles.formControl}>
        <label htmlFor="shortBio" className={styles.formLabel}>
          Short Bio:
        </label>
        <textarea
          id="shortBio"
          rows="3"
          className={styles.formInput}
          value={shortBio}
          cols="80"
          onChange={(event) => setShortBio(event.target.value)}
        />
      </div>
      <div className={styles.buttonGroup}>
        <button type="submit">Save</button>
        <button type="button" onClick={handleCancel}>
          Cancel
        </button>
      </div>
    </form>
  );
}
