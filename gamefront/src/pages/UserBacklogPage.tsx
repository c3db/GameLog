import { useParams } from "react-router";
import { useAlert } from "../AlertProvider";
import UserPageTab from "../components/UserPageTab";
import { TabEnum } from "../models/TabsEnum";

const UserBackLogPage = () => {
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
    <UserPageTab handleError={handleError} name={name} tab={TabEnum.backlog} url={"/backlog"} backlog={true} />
  )
}

export default UserBackLogPage;
