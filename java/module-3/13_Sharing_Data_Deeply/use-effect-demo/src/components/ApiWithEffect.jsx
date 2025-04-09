import { useState, useEffect } from 'react';
import CatService from '../services/CatService';


// Example WITH useEffect (correct approach)
export default function ApiWithEffect() {
  const [fact, setFact] = useState('');
  const [fetchFact, setFetchFact] = useState(false);
  

  function getCatFact() {
    CatService.getCatFact() 
    .then((response) => {
        // console.log(response.data);
        setFact(response.data.fact);
        setFetchFact(false);
    })
  }

  function handleCatFact() {
    setFetchFact( true);
  }

  useEffect(() => {
    if (fetchFact){
    getCatFact();
    }
  }, [fetchFact]); // Runs only when getFact turns true

  return (
    <div>
      <p>{fact}</p>
      <button onClick={handleCatFact}>Click me</button>
    </div>
  );
}

