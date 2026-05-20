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

function App() {
  return (
    <div className='App'>
      <div className='App-header'>
        <Auth>
          <AlertProvider>
            <TopBar />
            <Routes>
              <Route path="/login" element={<Login />} />
              <Route path="/register" element={<Register />} />
              <Route element={<ProtectedRoute />}>
                <Route path="/" element={<Home />} />
                <Route path="/search/:name" element={<Search />} />
                <Route path="/game/:slug" element={<GamePage />} />
                <Route path="/reviews/:gameId" element={<ReviewsPage />} />
                <Route path="/user/:username" element={<UserPage />} />
              </Route>
            </Routes>
          </AlertProvider>
        </Auth>
      </div>
    </div >
  );
}

export default App;
