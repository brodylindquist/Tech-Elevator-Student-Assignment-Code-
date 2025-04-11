import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import BookmarkService from '../../services/BookmarkService';
import AddEditBookmarkForm from '../../components/AddEditBookmarkForm/AddEditBookmarkForm';
import MyBookmarkTable from '../../components/MyBookmarkTable/MyBookmarkTable';
import Notification from '../../components/Notification/Notification';
import LoadingSpinner from '../../components/LoadingSpinner/LoadingSpinner';

import styles from './MyBookmarksView.module.css';

export default function MyBookmarksView() {
  const navigate = useNavigate();

  const [notification, setNotification] = useState(null);
  const [isLoading, setIsLoading] = useState(false);
  const [showAddEditForm, setShowAddEditForm] = useState(false);
  const [myBookmarks, setMyBookmarks] = useState([]);

  function getPageData() {
    setIsLoading(true);

    BookmarkService.getMyBookmarks()
      .then((response) => {
        // Update state
        setMyBookmarks(response.data);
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
          const message = error.response?.message || error.message;
          console.error('Could not get bookmarks for user.', message);
          setNotification({ type: 'error', message: 'Sorry, unable to access bookmark data at this time. Please try again later.' });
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
    <div id="view">
      <header className={styles.viewHeader}>
        <h2>My Bookmarks</h2>
        <button
          className="icon-button"
          onClick={() => setShowAddEditForm(true)}
        >
          Add Bookmark&nbsp;
          <FontAwesomeIcon
            icon="fa-solid fa-circle-plus"
            title="Add Bookmark"
          />
        </button>
      </header>

      {showAddEditForm && (
        <AddEditBookmarkForm
          bookmark={{}}
          successHandler={getPageData}
          closeHandler={() => setShowAddEditForm(false)}
          setNotification={setNotification}
        />
      )}

      <Notification notification={notification} clearNotification={() => setNotification(null)} />

      {isLoading ? (
        <LoadingSpinner />
      ) : (
        <div className={styles.viewContent}>
          <MyBookmarkTable bookmarks={myBookmarks} refreshData={getPageData} setNotification={setNotification} />
        </div>
      )}
    </div>
  );
}
