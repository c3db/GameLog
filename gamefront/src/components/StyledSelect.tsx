import { Box, MenuItem, Select, Typography, type SelectChangeEvent } from "@mui/material";
import { SortBy, type SortByType } from "../models/SortBy";
import { Colors } from "../Colors";

type Props = {
  sortBy: SortByType,
  handleChange: (e: SelectChangeEvent<SortByType>) => void,
}
export default function StyledSelect({ sortBy, handleChange }: Props) {

  return (
    <Box>
      <Select
        value={sortBy}
        onChange={handleChange}
        sx={{ color: 'white' }}
        renderValue={(selected) => (
          <Box sx={{ width: '100%' }}>
            <Typography sx={{ whiteSpace: 'normal', width: '100%' }}>
              {SortBy[selected]} </Typography>
          </Box>
        )}>
        {(Object.keys(SortBy) as Array<SortByType>).map((statusType) => (
          <MenuItem
            sx={{
              backgroundColor: Colors.background,
              color: 'white',
              '&&.Mui-selected': {
                backgroundColor: Colors.selectedBg,
                color: 'white',
              },
              ':hover': {
                backgroundColor: Colors.selectedBg,
                color: 'white',
              },
            }}
            key={statusType}
            value={statusType}>
            {SortBy[statusType]}
          </MenuItem>
        ))}
      </Select>
    </Box>
  )
}
