import {
  OWNER_ADDEMPLOYEE_REQUEST,
  OWNER_ADDEMPLOYEE_SUCCESS,
  OWNER_ADDEMPLOYEE_FAIL,
  RESET_ADDEMPLOYEE_STATE,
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
        console.log('in action')
        console.log(response)
        dispatch({
          type: OWNER_ADDEMPLOYEE_SUCCESS,
          payload: response,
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

export const resetAddEmployee = () => {
  return {
    type: RESET_ADDEMPLOYEE_STATE,
  }
}
