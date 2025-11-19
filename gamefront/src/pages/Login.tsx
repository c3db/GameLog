import { SetStateAction, useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Input, Button, Box, Alert } from '@mui/joy';
import { Stack } from '@mui/system';

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [alertVisible, setAlertVisible] = useState(false);
  const [alertMessage, setAlertMessage] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
      const response: Response = await fetch(`${process.env.REACT_APP_SERVER}/auth/login`, {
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

    } catch (error) {
      let errorMessage: string = "";
      if (error instanceof Error) {
        errorMessage = error.message;
      }
      console.log(typeof errorMessage);
      setAlertMessage(errorMessage);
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
      <Stack spacing={5}
        sx={{ '--hue': Math.min(password.length * 10, 120) }}>
        <h2>Login</h2>
        <Stack spacing={1}>
          <Input placeholder='Username' size='lg' variant='outlined' sx={{ mb: 1 }} onChange={(e) => {
            setUsername(e.target.value);
          }} />
          <Input type="password" placeholder='Password' size='lg' variant='outlined' onChange={(e) => {
            setPassword(e.target.value);
          }} />
        </Stack>
        <Box>
          <Button size='lg' variant='solid' sx={{ mr: 2 }} onClick={() => {
            handleLogin();
          }}>Login</Button>
          <Link to="/register" className='link'>
            Don't have and account? Register
          </Link>
        </Box>
      </Stack >
    </Box >
  )
}

export default Login;
