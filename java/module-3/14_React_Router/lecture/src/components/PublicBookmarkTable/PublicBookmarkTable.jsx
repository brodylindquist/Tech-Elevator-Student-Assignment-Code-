import { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { UserContext } from '../../context/UserContext';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import BookmarkService from '../../services/BookmarkService';

import styles from './PublicBookmarkTable.module.css';

export default function PublicBookmarkTable({ hideUser, bookmarks, refreshData, setNotification }) {
  const navigate = useNavigate();
  const user = useContext(UserContext);


  /* Note: while this is just an ordinary function, the JSX for the report inappropriate icon sets up an onClick event handler
   *   with an arrow function that calls this function. This creates a closure (https://developer.mozilla.org/en-US/docs/Web/JavaScript/Closures#closure)
   *   that allows the appropriate bookmark data to be passed into this function. (Remember this function can't be used as the event handler,
   *   because event handler functions are only passed an event parameter.)
   */
  function toggleFlagged(bookmark) {
    // Make a copy of the bookmark to modify and send to server.
    let modified = { ...bookmark };
    modified.flagged = !modified.flagged;

    BookmarkService.updateBookmark(modified)
      .then(() => {
        // Tell the parent component to refresh myBookmarks
        refreshData();
        // Post success message
        setNotification({ type: 'success', message: 'Bookmark reported.' });
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.' });
          navigate('/logout');
        } else if (error.response?.status === 403) {
          // User is unable to alter report flag
          setNotification({
            type: 'error',
            message: 'Sorry, you are not able to alter the report flag for this bookmark.',
          });
        } else {
          // For any other error, log details and display message for user
          const message = error.response?.message || error.message;
          console.error(`Could not report the bookmark ${bookmark.bookmarkId}`, message);
          setNotification({
            type: 'error',
            message: 'Sorry, unable to report the bookmark at this time. Please try again later.',
          });
        }
      });
  }

  return (
    <table className={styles.tableFull}>
      <thead>
        <tr>
          <th>Link</th>
          <th>Description</th>
          <th>Tags</th>
          {!hideUser && <th>User</th>}
          <th>&nbsp;</th>
        </tr>
      </thead>
      <tbody>
        {bookmarks.map((bookmark) => (
          <tr key={bookmark.bookmarkId}>
            <td>
              <a href={bookmark.url} target="_blank">
                {bookmark.title}
              </a>
              <FontAwesomeIcon className="external-link" icon="fa-solid fa-external-link" />
            </td>
            <td>{bookmark.description}</td>
            <td>{bookmark.allTags}</td>
            {!hideUser && (
              <td>
                <Link to={`/userProfile/${bookmark.userId}`}>
                  {bookmark.userDisplayName}
                </Link>
              </td>
            )}
            <td>
              {bookmark.flagged ? (
                <div
                  className={
                    bookmark.flagged
                      ? 'icon-button'
                      : 'icon-button icon-button-inactive'
                  }
                  title="Reported as inappropriate"
                >
                  <FontAwesomeIcon icon="fa-solid fa-triangle-exclamation" />
                </div>
              ) : (
                <div>
                  {bookmark.userId != user?.id && (
                    <button
                      className={
                        bookmark.flagged
                          ? 'icon-button'
                          : 'icon-button icon-button-inactive'
                      }
                      onClick={() => toggleFlagged(bookmark)}
                      title="Report as inappropriate"
                    >
                      <FontAwesomeIcon icon="fa-solid fa-triangle-exclamation" />
                    </button>
                  )}
                </div>
              )}
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
