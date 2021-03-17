import {
  OWNER_ADDEMPLOYEE_REQUEST,
  OWNER_ADDEMPLOYEE_SUCCESS,
  OWNER_ADDEMPLOYEE_FAIL,
} from '../../constants/ownerconstants/ownerConstants'

import axios from 'axios'

export const addEmployee = (name, username, email, password, role) => {
  return (dispatch) => {
    dispatch({
      type: OWNER_ADDEMPLOYEE_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
      },
    }

    const body = {
      name,
      username,
      email,
      password,
      role,
    }
    const url = 'http://localhost:8080/admin/register'
    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: OWNER_ADDEMPLOYEE_SUCCESS,
          payload: response.data,
        })
      })
      .catch((error) => {
        dispatch({
          type: OWNER_ADDEMPLOYEE_FAIL,
          payload: error,
        })
      })
  }
}
