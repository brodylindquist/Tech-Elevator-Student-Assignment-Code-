import styles from './AuthorsView.module.css';

export default function AuthorsView() {

  return (
    <>
      {false ? (
        <p>Loading...</p>
      ) : (
        <>
          <p className={styles.authorCounter}>Total Authors: </p>
          <div className={styles.authorList}>

          </div>
        </>
      )}
    </>
  );
}
