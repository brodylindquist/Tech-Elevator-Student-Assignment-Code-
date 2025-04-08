import styles from './BooksView.module.css';

export default function BooksView() {

  return (
    <>
      {false ? (
        <p>Loading...</p>
      ) : (
        <>
          <p className={styles.totalCounter}>Total Books: </p>
          <p className={styles.likeCounter}>Liked Books: </p>
          <div className={styles.bookList}>

          </div>
        </>
      )}
    </>
  );
}
