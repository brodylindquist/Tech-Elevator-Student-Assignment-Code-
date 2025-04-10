import styles from './LoadingSpinner.module.css';
import spinner from '../../assets/spinner.gif';

export default function LoadingSpinner() {
  return (
    <div className={styles.spinner}>
      <img src={spinner} alt="Loading..." />
    </div>
  );
}
