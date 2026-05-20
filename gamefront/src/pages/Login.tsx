import { useState } from "react";
import { Link, useNavigate } from "react-router";
import { TextField, Button, Box, Alert } from '@mui/material';
import Stack from '@mui/system/Stack';
import ApiClient from "../api/ApiClient";
import { useAuth } from "../components/Auth";
import { useAlert } from "../AlertProvider";

interface LoginResponse {
  token: string;
}

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, null);
  const { login } = useAuth();
  const { setAlert } = useAlert();
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
      const response: LoginResponse | null = await apiClient.apiPost<LoginResponse>("/auth/login", JSON.stringify({ username, password }));

      if (!response)
        throw new Error("Unable to login");

      const token = response.token;
      login(username, token);
      navigate('/');

    } catch (error) {
      let errorMessage: string = "";
      if (error instanceof Error) {
        errorMessage = error.message;
      }
      setAlert(errorMessage, 3000, 'error');
    }
  };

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
      <Stack spacing={5}
        sx={{ '--hue': Math.min(password.length * 10, 120) }}>
        <h2>Login</h2>
        <Stack spacing={1}>
          <TextField placeholder='Username' autoComplete="username" sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
            setUsername(e.target.value);
          }} />
          <TextField type="password" placeholder='Password' autoComplete="new-password" sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
            setPassword(e.target.value);
          }} />
        </Stack>
        <Box>
          <Button variant='contained' sx={{ mr: 2 }} onClick={handleLogin}>
            Login
          </Button>
          <Link to="/register" className='link'>
            Don't have and account? Register
          </Link>
        </Box>
      </Stack >
    </Box >
  )
}

export default Login;
