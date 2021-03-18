import {
  CUSTOMER_SIGNUP_REQUEST,
  CUSTOMER_SIGNUP_SUCCESS,
  CUSTOMER_SIGNUP_FAIL,
  CUSTOMER_SIGNIN_REQUEST,
  CUSTOMER_SIGNIN_SUCCESS,
  CUSTOMER_SIGNIN_FAIL,
  CUSTOMER_SIGNOUT,
} from '../constants/customerConstants'

import axios from 'axios'

export const customerLogout = () => {
  return (dispatch) => {
    sessionStorage.removeItem('id')
    sessionStorage.removeItem('role')
    sessionStorage.removeItem('name')
    sessionStorage.removeItem('token')
    sessionStorage.removeItem('Loggedin')
    dispatch({ type: CUSTOMER_SIGNOUT })
    document.location.href = '/'
  }
}

export const signup = (
  name,
  username,
  email,
  password,
  contact,
  city,
  state,
  country
) => {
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
      address: {
        city,
        state,
        country,
      },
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

export const signin = (username, password) => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_SIGNIN_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
      },
    }

    const body = {
      username,
      password,
    }

    const url = 'http://localhost:8080/customer/login'

    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_SIGNIN_SUCCESS,
          payload: response.data,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_SIGNIN_FAIL,
          payload: error,
        })
      })
  }
}
