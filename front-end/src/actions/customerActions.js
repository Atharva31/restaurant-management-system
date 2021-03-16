import {
  CUSTOMER_SIGNUP_REQUEST,
  CUSTOMER_SIGNUP_SUCCESS,
  CUSTOMER_SIGNUP_FAIL,
} from '../constants/customerConstants'

import axios from 'axios'

export const signup = (name, username, email, password, contact, city, state, country) => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_SIGNUP_REQUEST,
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
      contact,
      address:{
        city,
        state,
        country
      }
    }
    const url = 'http://localhost:8080/customer/register'
    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_SIGNUP_SUCCESS,
          payload: response.data,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_SIGNUP_FAIL,
          payload: error,
        })
      })
  }
}
