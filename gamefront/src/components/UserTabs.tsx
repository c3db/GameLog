import { Box, Tab, Tabs } from "@mui/material"
import { TabEnum, type TabType } from "../models/TabsEnum"
import { useNavigate } from "react-router"

type Props = {
  username: string,
  value: TabType,
}
export default function UserTabs({ username, value }: Props) {
  const navigate = useNavigate();
  const handleChange = (event: React.SyntheticEvent, newValue: TabType) => {
    if (newValue == value) {
      return;
    }
    if (newValue == TabEnum.profile) {
      navigate("/user/" + username);
    } else {
      navigate("/user/" + username + "/" + newValue);
    }
  }

  return (
    <Box sx={{ width: 'auto', display: 'flex', justifyContent: 'center' }}>
      <Tabs value={value} onChange={handleChange}>
        <Tab value={TabEnum.profile} label={TabEnum.profile} />
        <Tab value={TabEnum.games} label={TabEnum.games} />
        <Tab value={TabEnum.backlog} label={TabEnum.backlog} />
      </Tabs>
    </Box>
  )
}
