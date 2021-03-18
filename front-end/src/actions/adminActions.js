import {
  ADMIN_SIGNUP_REQUEST,
  ADMIN_SIGNUP_SUCCESS,
  ADMIN_SIGNUP_FAIL,
  ADMIN_SIGNIN_FAIL,
  ADMIN_SIGNIN_SUCCESS,
  ADMIN_SIGNIN_REQUEST,
  GET_STOCK_REQUEST,
  GET_STOCK_SUCCESS,
  GET_STOCK_FAIL,
  ADMIN_SIGNOUT,
} from '../constants/adminConstants'

import axios from 'axios'

export const adminLogout = () => {
  return (dispatch) => {
    sessionStorage.removeItem('id')
    sessionStorage.removeItem('role')
    sessionStorage.removeItem('name')
    sessionStorage.removeItem('token')
    sessionStorage.removeItem('Loggedin')
    dispatch({ type: ADMIN_SIGNOUT })
    document.location.href = '/'
  }
}

export const signup = (name, username, email, password, role) => {
  return (dispatch) => {
    dispatch({
      type: ADMIN_SIGNUP_REQUEST,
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
          type: ADMIN_SIGNUP_SUCCESS,
          payload: response.data,
        })
      })
      .catch((error) => {
        dispatch({
          type: ADMIN_SIGNUP_FAIL,
          payload: error,
        })
      })
  }
}

export const signin = (username, password) => {
  return (dispatch) => {
    dispatch({
      type: ADMIN_SIGNIN_REQUEST,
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
    const url = 'http://localhost:8080/admin/login'
    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: ADMIN_SIGNIN_SUCCESS,
          payload: response.data,
        })
      })
      .catch((error) => {
        dispatch({
          type: ADMIN_SIGNIN_FAIL,
          payload: error,
        })
      })
  }
}

export const getstock = () => {
  return (dispatch) => {
    dispatch({
      type: GET_STOCK_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
        Authorization: sessionStorage['token'],
      },
    }

    console.log(header.headers['Authorization'])

    const url = 'http://localhost:8080/admin/stocks'
    axios
      .get(url, header)
      .then((response) => {
        dispatch({
          type: GET_STOCK_SUCCESS,
          payload: response,
        })
      })
      .catch((error) => {
        dispatch({
          type: GET_STOCK_FAIL,
          payload: error,
        })
      })
  }
}
