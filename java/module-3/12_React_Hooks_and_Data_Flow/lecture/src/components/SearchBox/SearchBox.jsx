
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './SearchBox.module.css';

export default function SearchBox() {

  function handleSearchCall(event) {
    // If the user pressed Enter or clicked the button, call the search function
    if (event.key === 'Enter' || event.type === 'click') {
      searchFunction(searchText);
    }
  }

  return (
    <div className={styles.search}>
      <input type="text" className={styles.searchInput} placeholder="Search..." />
      <button className={styles.searchButton} >
        <FontAwesomeIcon icon="fa-solid fa-magnifying-glass" title="Search" />
      </button>
    </div>
  )
}
