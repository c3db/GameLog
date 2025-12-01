import { useState } from "react";
import { Link, useNavigate } from "react-router";
import { TextField, Button, Box, Alert, Typography } from '@mui/material';
import { Stack } from '@mui/system';

const Register = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [alertVisible, setAlertVisible] = useState(false);
  const [alertMessage, setAlertMessage] = useState("");
  const navigate = useNavigate();

  const handleRegister = async () => {
    try {
      const response: Response = await fetch(`${import.meta.env.VITE_SERVER}/auth/register`, {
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

      navigate('/login');

    } catch (error) {
      let errorMessage: string = "";
      if (error instanceof Error) {
        errorMessage = error.message;
      }
      setAlertMessage(errorMessage);
      setAlertVisible(true);
      setTimeout(() => setAlertVisible(false), 3000);
    }
  }

  return (
    <Box
      sx={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        height: '100vh',
        width: '100vw',
        position: 'relative'
      }}>
      <Box
        sx={{ position: 'fixed', top: 16, left: '50%', transform: 'translateX(-50%)' }}>
        {alertVisible && <Alert severity="error">{alertMessage}</Alert>}
      </Box>
      <Stack spacing={5}
        sx={{ '--hue': Math.min(password.length * 10, 120) }}>
        <h2>Register</h2>
        <Stack spacing={1}>
          <TextField placeholder='Username' sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
            setUsername(e.target.value);
          }} />
          <TextField type="password" placeholder='Password' sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
            setPassword(e.target.value);
          }} />
          <Typography sx={{ alignSelf: 'flex-end', color: 'hsl(var(--hue) 90% 50%)' }}>
            {password.length > 0 && password.length < 3 && 'Very weak'}
            {password.length >= 3 && password.length < 8 && 'Weak'}
            {password.length >= 8 && password.length < 12 && 'Strong'}
            {password.length >= 12 && 'Very strong'}
          </Typography>
        </Stack>
        <Box>
          <Button variant='contained' sx={{ mr: 2 }} onClick={() => {
            handleRegister();
          }}>Register</Button>
          <Link to="/login" className='link'>
            Already have an account? Login
          </Link>
        </Box>

      </Stack>
    </Box>
  )
}

export default Register;
