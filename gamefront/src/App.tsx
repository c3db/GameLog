import './App.css';
import { Routes, Route } from 'react-router';
import Login from './pages/Login';
import Register from './pages/Register';
import Home from './pages/Home';
import Search from './pages/Search.tsx'
import GamePage from './pages/GamePage.tsx';
import ReviewsPage from './pages/ReviewsPage.tsx';
import UserPage from './pages/UserPage.tsx';
import TopBar from './components/TopBar.tsx';
import { Auth } from './components/Auth.tsx';
import ProtectedRoute from './components/ProtectedRoute.tsx';
import { AlertProvider } from './AlertProvider.tsx';
import UserGamePage from './pages/UserGamePage.tsx';
import { Toolbar } from '@mui/material';
import UserBackLogPage from './pages/UserBacklogPage.tsx';
import Popular from './pages/Popular.tsx';

function App() {
  return (
    <div className='App'>
      <div className='App-header'>
        <Auth>
          <AlertProvider>
            <TopBar />
            <Toolbar />
            <Routes>
              <Route path="/login" element={<Login />} />
              <Route path="/register" element={<Register />} />
              <Route element={<ProtectedRoute />}>
                <Route path="/" element={<Home />} />
                <Route path="/search/:name" element={<Search />} />
                <Route path="/game/:slug" element={<GamePage />} />
                <Route path="/reviews/:gameId" element={<ReviewsPage />} />
                <Route path="/user/:username" element={<UserPage />} />
                <Route path="/user/:username/games" element={<UserGamePage />} />
                <Route path="/user/:username/backlog" element={<UserBackLogPage />} />
                <Route path="/popular" element={<Popular />} />
              </Route>
            </Routes>
          </AlertProvider>
        </Auth>
      </div>
    </div >
  );
}

export default App;
