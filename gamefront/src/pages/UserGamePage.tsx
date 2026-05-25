import { useParams } from "react-router";
import { TabEnum } from "../models/TabsEnum";
import { useAlert } from "../AlertProvider";
import UserPageTab from "../components/UserPageTab";

const UserGamePage = () => {
  const name = useParams().username;
  const { setAlert } = useAlert();

  function handleError(error: any) {
    let errorMessage: string = "";
    if (error instanceof Error) {
      errorMessage = error.message;
    }
    setAlert(errorMessage, 3000, 'error');
  }

  return (
    <UserPageTab handleError={handleError} name={name} tab={TabEnum.games} url={"/recentlyPlayed"} backlog={false} />
  )
}

export default UserGamePage;
