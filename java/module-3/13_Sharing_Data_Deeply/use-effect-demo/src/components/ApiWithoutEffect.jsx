import { useState } from 'react';
import CatService from '../services/CatService';

// Example WITHOUT useEffect (potential issues)
export default function ApiWithoutEffect() {
  const [fact, setFact] = useState('');
  document.title = 'Cat Fact'; // Directly modifying the document title

  function getCatFact() {
    CatService.getCatFact() 
    .then((response) => {
         console.log(response.data);
        setFact(response.data.text);
    })
  }
  return (
    <div>
      <p>{fact}</p>
      <button onClick={getCatFact}>Click me</button>
    </div>
  );
}
