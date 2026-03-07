import './App.css';
import { Routes, Route } from 'react-router';
import Login from './pages/Login';
import Register from './pages/Register';
import Home from './pages/Home';
import Search from './pages/Search.tsx'
import GamePage from './pages/GamePage.tsx';

function App() {
  return (
    <div className='App'>
      <div className='App-header'>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/" element={<Home />} />
          <Route path="/search/:name" element={<Search />} />
          <Route path="/game/:slug" element={<GamePage />} />
        </Routes>
      </div>
    </div >
  );
}

export default App;
