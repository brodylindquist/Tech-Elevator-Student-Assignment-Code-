import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import BookmarkService from '../../services/BookmarkService';

import styles from './AddEditBookmarkForm.module.css';

export default function AddEditBookmarkForm({
  bookmark,
  successHandler,
  closeHandler,
  setNotification,
}) {
  const navigate = useNavigate();

  const [bookmarkId, setBookmarkId] = useState(null);
  const [isPublic, setIsPublic] = useState('false');
  const [title, setTitle] = useState('');
  const [url, setUrl] = useState('');
  const [description, setDescription] = useState('');
  // Array of selected tag ids in the dropdown list
  const [tagSelection, setTagSelection] = useState([]);
  // All available tags for the dropdown list
  const [allTags, setAllTags] = useState([]);

  function initializeForm() {
    // If passed an existing bookmark, this is an edit, so copy over the values into state for editing.
    if (bookmark.bookmarkId) {
      setBookmarkId(bookmark.bookmarkId);
      setIsPublic(bookmark.public);
      setTitle(bookmark.title);
      setUrl(bookmark.url);
      setDescription(bookmark.description);

      // We shouldn't rely on the string AllTags to handle tags updates, so get objects with ids
      BookmarkService.getTagsForBookmark(bookmark)
        .then((response) => {
          const tags = response.data;
          setTagSelection(tags.map((tag) => tag.id));
        })
        .catch((error) => {
          const response = error.response;
          if (response?.status === 401) {
            // Token expired
            setNotification({ type: 'error', message: 'Session expired.', });
            navigate('/logout');
          } else {
            // Something unexpected happened, report the error but allow the edit to continue
            const message = error.response?.message || error.message;
            console.error('Error getting current bookmark tags.', message);
            setNotification({
              type: 'error',
              message: 'Error getting the current bookmark tags.',
            });
          }
        });
    }
  }

  function getAllTags() {
    // Get the Tags for the multi-select list
    BookmarkService.getAllTags()
      .then((response) => {
        setAllTags(response.data);
      })
      .catch((error) => {
        const response = error.response;
        if (response?.status === 401) {
          // Token expired
          setNotification({ type: 'error', message: 'Session expired.', });
          navigate('/logout');
        } else {
          // Something unexpected happened, report the error and close the form
          const message = error.response?.message || error.message;
          console.error('Error getting available bookmark tags.', message);
          setNotification({
            type: 'error',
            message: 'Error getting available tags for bookmarks. Unable to add or update bookmarks at this time.',
          });
          closeHandler();
        }
      });
  }

  function handleSubmit(event) {
    event.preventDefault();

    const bookmark = {
      public: isPublic,
      title: title,
      url: url,
      description: description,
      tags: tagSelection.map((id) =>
        allTags.find((tag) => tag.id === Number(id))
      ),
    };

    if (bookmarkId) {
      // Set the id
      bookmark.bookmarkId = bookmarkId;
      // Do the update
      BookmarkService.updateBookmark(bookmark)
        .then(() => {
          closeHandler();
          successHandler();
          setNotification({
            type: 'success',
            message: 'Bookmark updated successfully.',
          });
        })
        .catch((error) => {
          const response = error.response;
          if (response.status === 401) {
            // Token expired
            setNotification({ type: 'error', message: 'Session expired.', });
            navigate('/logout');
          } else {
            // Something else unexpected happened
            const message = error.response?.message || error.message;
            console.error('Error updating the bookmark.', message);
            setNotification({
              type: 'error',
              message: 'Update failed. An unexpected error occurred.',
            });
          }
        });
    } else {
      BookmarkService.addBookmark(bookmark)
        .then(() => {
          closeHandler();
          successHandler();
          setNotification({
            type: 'success',
            message: 'Bookmark added successfully.',
          });
        })
        .catch((error) => {
          const response = error.response;
          if (response.status === 401) {
            // Token expired
            setNotification({ type: 'error', message: 'Session expired.', });
            navigate('/logout');
          } else {
            // Something else unexpected happened
            const message = error.response?.message || error.message;
            console.error('Error adding the bookmark.', message);
            setNotification({
              type: 'error',
              message: 'Failed to add bookmark. An unexpected error occurred.',
            });
          }
        });
    }
  }

  function handleTagSelection(event) {
    // Get the list of selected option ids
    const options = [...event.target.selectedOptions];
    const values = options.map((option) => option.value);
    setTagSelection(values);
  }

  useEffect(() => {
    getAllTags();
    initializeForm();
    // Disable the linter rule about missing dependencies because passing an empty array is valid to have this effect run only once when the component first mounts
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <>
      {allTags && (
        <div className={styles.modalBackdrop}>
          <div className={styles.modal} role="dialog">
            <header className={styles.modalHeader}>
              <h3>{bookmark.bookmarkId ? 'Edit Bookmark' : 'Add Bookmark'}</h3>
              <button className="icon-button" onClick={closeHandler}>
                <FontAwesomeIcon icon="fa-solid fa-xmark" title="Close" />
              </button>
            </header>

            <section className={styles.modalBody}>
              <form onSubmit={handleSubmit}>
                <div className={styles.formControl}>
                  <label htmlFor="visibility">Visibility:</label>
                  <select
                    id="visibility"
                    value={isPublic}
                    onChange={(event) => setIsPublic(event.target.value)}
                  >
                    <option value={false}>Private</option>
                    <option value={true}>Public</option>
                  </select>
                </div>
                <div className={styles.formControl}>
                  <label htmlFor="title">Title:</label>
                  <input
                    type="text"
                    id="title"
                    size="80"
                    value={title}
                    onChange={(event) => setTitle(event.target.value)}
                    required
                  />
                </div>
                <div className={styles.formControl}>
                  <label htmlFor="title">Url:</label>
                  <input
                    type="text"
                    id="url"
                    size="80"
                    value={url}
                    onChange={(event) => setUrl(event.target.value)}
                    required
                  />
                </div>
                <div className={styles.formControl}>
                  <label htmlFor="description">Description:</label>
                  <textarea
                    id="description"
                    rows="3"
                    cols="80"
                    value={description || ''}
                    onChange={(event) => setDescription(event.target.value)}
                  />
                </div>
                <div className={styles.formControl}>
                  <label htmlFor="tags">Tags:</label>
                  <select
                    id="tags"
                    value={tagSelection}
                    onChange={handleTagSelection}
                    multiple={true}
                  >
                    {allTags.map((tag) => (
                      <option value={tag.id} key={tag.id}>
                        {tag.name}
                      </option>
                    ))}
                  </select>
                </div>
                <div className={styles.buttonGroup}>
                  <button type="submit" className="btn-primary">
                    Save
                  </button>
                  <button type="button" onClick={closeHandler}>
                    Cancel
                  </button>
                </div>
              </form>
            </section>
          </div>
        </div>
      )}
    </>
  );
}
