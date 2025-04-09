import { useState } from 'react' 
import './App.css'
import  ApiWithEffect  from './components/ApiWithEffect'
import  ApiWithoutEffect  from './components/ApiWithoutEffect'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
    <h2>Cat Fact API - With Effect</h2>
      <ApiWithEffect />
      <h2>Cat Fact API - Without Effect</h2>
      <ApiWithoutEffect />
    </>
  )
}

export default App
