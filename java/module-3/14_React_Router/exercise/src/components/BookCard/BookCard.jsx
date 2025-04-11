import styles from './BookCard.module.css';

export default function BookCard({ book }) {
  return (
    <article className={styles.bookCard}>
      <img
        className={styles.cover}
        src={`https://teapi.netlify.app${book.coverImage}`}
      />
      <section className={styles.details}>
        <h2 className={styles.title}>{book.title}</h2>
        <p className={styles.overview}>{book.overview}</p>
      </section>
    </article>
  );
}
