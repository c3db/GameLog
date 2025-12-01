import { useEffect, useState } from "react";
import { useNavigate } from "react-router";

const Home = () => {
  const [token, setToken] = useState<string>("");
  const [expirationDate, setExpirationDate] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const storedToken = localStorage.getItem("authKey");

    if (!storedToken) {
      navigate("/login");
      localStorage.clear();
      return;
    }

    setToken(storedToken);

  }, [])

  return (
    <>
    </>
  )
}

export default Home;
