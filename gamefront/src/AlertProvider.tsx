import { Alert, Box } from "@mui/material";
import { useContext, useState, type ReactNode } from "react";
import { createContext } from "react";

type AlertContextType = {
  alertVisible: boolean;
  alertMessage: string;
  alertTime: number;
  severity: string;
  setAlert: (alertMessage: string, alertTime: number, variant: string) => void;
}

const AlertContext = createContext<AlertContextType | undefined>(undefined);

const AlertProvider: React.FC<{ children?: ReactNode }> = ({ children }) => {
  const [alertVisible, setAlertVisible] = useState(false);
  const [alertMessage, setAlertMessage] = useState("");
  const [alertTime, setAlertTime] = useState(0);
  const [severity, setSeverity] = useState("");

  const setAlert = (alertMessage: string, alertTime: number, severity: string) => {
    setAlertVisible(true);
    setAlertMessage(alertMessage);
    setSeverity(severity);
    setTimeout(() => {
      setAlertVisible(false);
      setAlertMessage("")
      setSeverity("");
    }, alertTime);
  }

  const value: AlertContextType = {
    alertVisible,
    alertMessage,
    alertTime,
    severity,
    setAlert,
  };

  return (
    <AlertContext.Provider value={value}>
      <Box
        sx={{ position: 'fixed', top: 5, left: '50%', transform: 'translateX(-50%)', zIndex: 1301 }}>
        {alertVisible && <Alert severity={severity} >{alertMessage}</Alert>}
      </Box>
      {children}
    </AlertContext.Provider>
  );
};

const useAlert = () => {
  const context = useContext(AlertContext);
  if (!context) {
    throw new Error('useAlert must be used within an Alert');
  }
  return context;
}

export { AlertProvider, useAlert };
