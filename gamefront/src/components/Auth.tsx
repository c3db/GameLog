import { createContext, useContext, useEffect, useState, type ReactNode } from "react";
import { useNavigate } from "react-router";

type AuthContextType = {
  isAuthenticated: boolean;
  username: string | null;
  token: string | null;
  login: (username: string, token: string) => void;
  logout: () => void;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);

const Auth: React.FC<{ children?: ReactNode }> = ({ children }) => {
  const [isAuthenticated, setIsAuthenticated] = useState(localStorage.getItem('isAuthenticated') === 'true');
  const [username, setUsername] = useState(localStorage.getItem('username'));
  const [token, setToken] = useState(localStorage.getItem('token'));

  const login = (username: string, token: string) => {
    setIsAuthenticated(true);
    setToken(token);
    setUsername(username);
    localStorage.setItem('username', username);
    localStorage.setItem('isAuthenticated', 'true');
    localStorage.setItem('token', token);
  }

  const logout = () => {
    setIsAuthenticated(false);
    setToken(null);
    setUsername(null);
    localStorage.removeItem('username');
    localStorage.removeItem('isAuthenticated');
    localStorage.removeItem('token');
  };

  const value: AuthContextType = {
    isAuthenticated,
    username,
    token,
    login,
    logout,
  }

  return (
    <AuthContext.Provider value={value}>
      {children}
    </AuthContext.Provider>
  );
};

const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an Auth');
  }
  return context;
};

export { Auth, useAuth };
