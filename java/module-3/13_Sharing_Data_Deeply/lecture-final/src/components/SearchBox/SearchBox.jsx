import { useState } from 'react';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './SearchBox.module.css';

export default function SearchBox({ searchFunction }) {
  const [searchText, setSearchText] = useState('');

  function handleSearchTextChange(event) {
    const newValue = event.target.value;
    setSearchText(newValue);
  }

  function handleSearch(event) {
    if (event.key === 'Enter' || event.type === 'click') {
      searchFunction(searchText);
    }
  }

  return (
    <div className={styles.search}>
      <input type="text" className={styles.searchInput} placeholder="Search..." onChange={handleSearchTextChange} onKeyDown={handleSearch} />
      <button className={styles.searchButton} onClick={handleSearch}>
        <FontAwesomeIcon icon="fa-solid fa-magnifying-glass" title="Search" />
      </button>
    </div>
  )
}
