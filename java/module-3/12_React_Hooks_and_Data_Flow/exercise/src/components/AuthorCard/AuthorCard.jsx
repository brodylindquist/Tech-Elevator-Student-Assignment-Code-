import styles from './AuthorCard.module.css';

export default function AuthorCard() {
  return (
    <article className={styles.authorCard}>
      <img
        className={styles.profile}
      />
      <section className={styles.details}>
        <h2 className={styles.name}></h2>
        <p className={styles.bio}></p>
      </section>
    </article>
  );
}
