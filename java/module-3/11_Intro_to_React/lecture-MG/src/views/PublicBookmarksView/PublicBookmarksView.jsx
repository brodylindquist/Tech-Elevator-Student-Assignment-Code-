import styles from './PublicBookmarksView.module.css';

export default function PublicBookmarksView() {

  let bookmarks = [];
  let notification = {};



  return (
    <>
      <header className={styles.viewHeader}>
        <h2>Public Bookmarks</h2>
      </header>

      {notification.message && (
        <div className={styles.notifications}>
          <div role="alert" className={`${styles.alert} ${styles.error}`}>
            <span className={styles.message}>{notification.message}</span>
          </div>
        </div>
      )}

      {bookmarks.length > 0 && (
        <div>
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

            </tbody>
          </table>
        </div>
      )}
    </>
  );
}
