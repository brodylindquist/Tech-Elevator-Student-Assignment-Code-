import styles from './ConfirmationDialog.module.css'

export default function ConfirmationDialog({message, okHandler, cancelHandler}) {

  return (
    <div className={styles.modalBackdrop}>
      <div className={styles.modal} role="dialog">
        <section className={styles.modalBody}>
          <p>{message}</p>
          <div className={styles.buttonGroup}>
            <button onClick={okHandler} className={styles.btnPrimary}>Continue</button>
            <button onClick={cancelHandler}>Cancel</button>
          </div>
        </section>
      </div>
    </div>
  );
}