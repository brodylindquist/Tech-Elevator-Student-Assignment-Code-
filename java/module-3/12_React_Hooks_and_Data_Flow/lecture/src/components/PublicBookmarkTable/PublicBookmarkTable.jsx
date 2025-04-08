import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './PublicBookmarkTable.module.css';

export default function PublicBookmarkTable({ bookmarks, user }) {

  function handleReportClick(event) {
    event.target.textContent = 'Reported';
    event.target.title = 'Reported';
    event.target.classList.add(styles.reportButtonInactive);
    event.target.disabled = true;
  }

  return (
    <table className={styles.tableFull}>
      <thead>
        <tr>
          <th>Link</th>
          <th>Description</th>
          <th>Tags</th>
          <th>User</th>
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
            <td>{bookmark.userDisplayName}</td>
            <td>
              {user && bookmark.userId != user?.id && (
                <button
                  className={bookmark.flagged ? styles.reportButtonInactive : styles.reportButton}
                  title={bookmark.flagged ? 'Reported' : 'Report this bookmark'}
                  disabled={bookmark.flagged}
                  onClick={handleReportClick}
                >
                  {bookmark.flagged ? ('Reported') : ('Report')}
                </button>
              )}
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
