import { SetStateAction, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Input, Button, Box, Alert, Typography } from '@mui/joy';
import { Stack } from '@mui/system';

const Register = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [alertVisible, setAlertVisible] = useState(false);
  const [alertMessage, setAlertMessage] = useState("");
  const navigate = useNavigate();

  const handleRegister = async () => {
    try {
      const response: Response = await fetch(`${process.env.REACT_APP_SERVER}/auth/register`, {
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
    <Box>
      <Box
        sx={{ position: 'fixed', top: 16, left: '50%', transform: 'translateX(-50%)' }}>
        {alertVisible && <Alert variant="solid" color='danger' size='lg'>{alertMessage}</Alert>}
      </Box>
      <Stack spacing={5}
        sx={{ '--hue': Math.min(password.length * 10, 120) }}>
        <h2>Register</h2>
        <Stack spacing={1}>
          <Input placeholder='Username' size='lg' variant='outlined' sx={{ mb: 1 }} onChange={(e) => {
            setUsername(e.target.value);
          }} />
          <Input type="password" placeholder='Password' size='lg' variant='outlined' onChange={(e) => {
            setPassword(e.target.value);
          }} />
          <Typography level="body-xs" sx={{ alignSelf: 'flex-end', color: 'hsl(var(--hue) 90% 50%)' }}>
            {password.length > 0 && password.length < 3 && 'Very weak'}
            {password.length >= 3 && password.length < 8 && 'Weak'}
            {password.length >= 8 && password.length < 12 && 'Strong'}
            {password.length >= 12 && 'Very strong'}
          </Typography>
        </Stack>
        <Box>
          <Button size='lg' variant='solid' sx={{ mr: 2 }} onClick={() => {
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
