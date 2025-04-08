import { useState } from 'react';

export default function App() {
  let localCounter = 0; // Local variable
  const [stateCounter, setStateCounter] = useState(0); // State variable

  const incrementLocalCounter = () => {
    localCounter += 1;
    console.log('Local Counter:', localCounter);
  };

  const incrementStateCounter = () => {
    setStateCounter(stateCounter + 1);
  };

  return (
    <div>
      <h1>Counter Example</h1>
      <div>
        <h2>Local Counter: {localCounter}</h2>
        <button onClick={incrementLocalCounter}>Increment Local Counter</button>
      </div>
      <div>
        <h2>State Counter: {stateCounter}</h2>
        <button onClick={incrementStateCounter}>Increment State Counter</button>
      </div>
    </div>
  );
}
