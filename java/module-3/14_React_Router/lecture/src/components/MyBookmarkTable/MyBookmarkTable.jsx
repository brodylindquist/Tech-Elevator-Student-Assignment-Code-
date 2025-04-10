import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import AddEditBookmarkForm from '../AddEditBookmarkForm/AddEditBookmarkForm';
import ConfirmationDialog from '../ConfirmationDialog/ConfirmationDialog';
import BookmarkService from '../../services/BookmarkService';

import styles from './MyBookmarkTable.module.css';

export default function MyBookmarkTable({ bookmarks, refreshData, setNotification }) {
  const navigate = useNavigate();

  const [selectedBookmark, setSelectedBookmark] = useState({});
  const [showAddEditForm, setShowAddEditForm] = useState(false);
  const [showDeleteConfirmation, setShowDeleteConfirmation] = useState(false);

  /* Note: while this is just an ordinary function, the JSX for the public/private toggle icon sets up an onClick event handler
   *   with an arrow function that calls this function. This creates a closure (https://developer.mozilla.org/en-US/docs/Web/JavaScript/Closures#closure)
   *   that allows the appropriate bookmark data to be passed into this function. (Remember this function can't be used as the event handler,
   *   because event handler functions are only passed an event parameter.)
   */
  function togglePublic(bookmark) {
    // Make a copy of the bookmark to modify and send to server.
    let modified = { ...bookmark };
    modified.public = !modified.public;

    BookmarkService.updateBookmark(modified)
      .then(() => {
        // Tell the parent component to refresh myBookmarks
        refreshData();
        // Post success message
        setNotification({ type: 'success', message: 'Bookmark visibility updated.' });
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
            message: 'Sorry, you are not able to alter visibility for this bookmark.',
          });
        } else {
          // For any other error, log details and display message for user
          const message = error.response?.message || error.message;
          console.error(`Could not update the bookmark visibility: ${bookmark.bookmarkId}`, message);
          setNotification({
            type: 'error',
            message: 'Update failed. An unexpected error occurred.',
          });
        }
      });
  }

  function editBookmark(bookmark) {
    setSelectedBookmark(bookmark);
    setShowAddEditForm(true);
  }

  function closeUpdateForm() {
    setSelectedBookmark({});
    setShowAddEditForm(false);
  }

  function promptDeleteBookmark(bookmark) {
    setSelectedBookmark(bookmark);
    setShowDeleteConfirmation(true);
  }

  function cancelDelete() {
    setSelectedBookmark({});
    setShowDeleteConfirmation(false);
  }

  function deleteBookmark() {
    BookmarkService.deleteBookmarkById(selectedBookmark.bookmarkId)
      .then(() => {
        // Tell the parent component to refresh myBookmarks
        refreshData();
        // Post success message
        setNotification({ type: 'success', message: 'Bookmark deleted.' });
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.' });
          navigate('/logout');
        } else if (error.response?.status === 403) {
          // User is unable to delete bookmark
          setNotification({
            type: 'error',
            message: 'Sorry, you are not able to delete this bookmark.',
          });
        } else {
          // Something else unexpected happened
          const message = error.response?.message || error.message;
          console.error('Error deleting the bookmark.', message);
          setNotification({
            type: 'error',
            message: 'Delete failed. An unexpected error occurred.',
          });
        }
      });
  }

  function createBookmarkCountMessage() {
    const publicCount = bookmarks.filter((b) => b.public).length;
    const privateCount = bookmarks.filter((b) => !b.public).length;
    const publicString = `${publicCount} public ${
      publicCount == 1 ? 'bookmark' : 'bookmarks'
    }`;
    const privateString = `${privateCount} private ${
      privateCount == 1 ? 'bookmark' : 'bookmarks'
    }`;
    return `You have ${publicString} and ${privateString}.`;
  }

  return (
    <>
      {bookmarks.length === 0 ? (
        <p> No bookmarks to show. To get started, add a new bookmark.</p>
      ) : (
        <>
          {showAddEditForm && (
            <AddEditBookmarkForm
              bookmark={selectedBookmark}
              successHandler={refreshData}
              closeHandler={closeUpdateForm}
              setNotification={setNotification}
            />
          )}

          {showDeleteConfirmation && (
            <ConfirmationDialog
              message="Are you sure you want to delete this bookmark?"
              okHandler={deleteBookmark}
              cancelHandler={cancelDelete}
            />
          )}

          <div className={styles.bookmarkCounts}>
            {createBookmarkCountMessage()}
          </div>
          <table className={styles.tableFull}>
            <thead>
              <tr>
                <th>Visibility</th>
                <th>Link</th>
                <th>Description</th>
                <th>Tags</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {bookmarks.map((bookmark) => (
                <tr key={bookmark.bookmarkId}>
                  <td>
                    <button
                      className={
                        bookmark.public
                          ? 'icon-button'
                          : 'icon-button icon-button-inactive'
                      }
                      title="Toggle Public/Private"
                      onClick={() => togglePublic(bookmark)}
                    >
                      <FontAwesomeIcon icon="fa-solid fa-users" />
                    </button>
                  </td>
                  <td>
                    <a href={bookmark.url} target="_blank">
                      {bookmark.title}
                    </a>
                    <FontAwesomeIcon className="external-link" icon="fa-solid fa-external-link" />
                  </td>
                  <td>{bookmark.description}</td>
                  <td>{bookmark.allTags}</td>
                  <td>
                    <button
                      className="icon-button"
                      onClick={() => editBookmark(bookmark)}
                    >
                      <FontAwesomeIcon icon="fa-solid fa-pencil" title="Edit" />
                    </button>
                    &nbsp;
                    <button
                      className="icon-button"
                      onClick={() => promptDeleteBookmark(bookmark)}
                    >
                      <FontAwesomeIcon
                        icon="fa-solid fa-trash-can"
                        title="Delete"
                      />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </>
      )}
    </>
  );
}
