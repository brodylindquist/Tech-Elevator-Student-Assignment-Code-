import { useState, useEffect } from 'react';
import BookmarkService from '../../services/BookmarkService';
import PublicBookmarkTable from '../../components/PublicBookmarkTable/PublicBookmarkTable';
import SearchBox from '../../components/SearchBox/SearchBox';
import Notification from '../../components/Notification/Notification';
import LoadingSpinner from '../../components/LoadingSpinner/LoadingSpinner';

import styles from './PublicBookmarksView.module.css';

export default function PublicBookmarksView({ user }) {
  const [notification, setNotification] = useState(null);
  const [isLoading, setIsLoading] = useState(false);
  const [bookmarks, setBookmarks] = useState([]);

  function getPageData(searchText) {
    setIsLoading(true);

    BookmarkService.getPublicBookmarks(searchText)
      .then((response) => {
        setBookmarks(response.data);
        setIsLoading(false);
      })
      .catch((error) => {
        // Log details and display message for user
        const message = error.response?.message || error.message;
        console.error('Could not get public bookmarks.', message);
        setNotification({ type: 'error', message: 'Sorry, unable to access bookmark data at this time. Please try again later.' });
        // Stop loading spinner
        setIsLoading(false);
      });
  }

  // Get the bookmark data from the server when the view loads
  useEffect(() => {
    getPageData();
  }, []);

  return (
    <div id="view-public-bookmarks">
      <header className={styles.viewHeader}>
        <h2>Public Bookmarks</h2>
        <SearchBox searchFunction={getPageData} />
      </header>

      <Notification notification={notification} clearNotification={() => setNotification(null)} />

      {isLoading ? (
        <LoadingSpinner />
      ) : (
        <div className={styles.viewContent}>
          <PublicBookmarkTable
            bookmarks={bookmarks}
            refreshData={getPageData}
            setNotification={setNotification}
            user={user}
          />
        </div>
      )}
    </div>
  );
}
