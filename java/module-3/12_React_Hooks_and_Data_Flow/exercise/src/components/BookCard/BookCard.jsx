import styles from './BookCard.module.css';

export default function BookCard() {
  const likeText = '🤍 Like';
  const likedText = '❤️ Liked';

  return (
    <article className={styles.bookCard}>
      <img
        className={styles.cover}
      />
      <section className={styles.details}>
        <h2 className={styles.title}></h2>
        <p className={styles.overview}></p>
        <button>
          Click me
        </button>
      </section>
    </article>
  );
}