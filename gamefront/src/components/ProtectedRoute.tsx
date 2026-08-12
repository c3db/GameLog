import { Navigate, Outlet } from "react-router";
import { useAuth } from "./Auth"

const ProtectedRoute: React.FC = () => {
  const { isAuthenticated } = useAuth();
  if (!isAuthenticated)
    return <Navigate to="/login" />;

  return <Outlet />
};


export default ProtectedRoute;
