import '../styles/Login.css';
import { SetStateAction, useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Input, Button, Box, Alert } from '@mui/joy';
import { link } from 'fs';

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [alertVisible, setAlertVisible] = useState(false);
  const [alertMessage, setAlertMessage] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
      const response = await fetch(`${process.env.REACT_APP_SERVER}/auth/login`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({ username, password })
      });

      if (!response.ok) {
        const error = await response.json();
        throw new Error(error.error);
      }

      const data = await response.json();
      const token = data.token;
      localStorage.setItem('authKey', token);
      navigate('/home');

    } catch (e) {
      let error = "";
      if (e instanceof Error) {
        error = e.message;
      }
      setAlertMessage(error);
      setAlertVisible(true);
      setTimeout(() => setAlertVisible(false), 3000);
    }
  };

  return (
    <Box>
      <Box
        sx={{ position: 'fixed', top: 16, left: '50%', transform: 'translateX(-50%)' }}>
        {alertVisible && <Alert variant="solid" color='danger' size='lg'>{alertMessage}</Alert>}
      </Box>
      <Box
        sx={{ display: 'grid', gap: 2, alignItems: 'center', flexWrap: 'wrap' }}>
        <h2>Login</h2>
        <Box>
          <Input placeholder='Username' size='lg' variant='outlined' sx={{ mb: 1 }} onChange={(e) => {
            setUsername(e.target.value);
          }} />
          <Input placeholder='Password' size='lg' variant='outlined' onChange={(e) => {
            setPassword(e.target.value);
          }} />
        </Box>
        <Box>
          <Button size='lg' variant='solid' sx={{ mr: 2 }} onClick={() => {
            handleLogin();
          }}>Login</Button>
          <Link to="/register" className='link'>
            Don't have and account? Register
          </Link>
        </Box>
      </Box >
    </Box >
  )
}

export default Login;
