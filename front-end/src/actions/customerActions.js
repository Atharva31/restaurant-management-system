import {
  CUSTOMER_SIGNUP_REQUEST,
  CUSTOMER_SIGNUP_SUCCESS,
  CUSTOMER_SIGNUP_FAIL,
  CUSTOMER_SIGNIN_REQUEST,
  CUSTOMER_SIGNIN_SUCCESS,
  CUSTOMER_SIGNIN_FAIL,
  CUSTOMER_SIGNOUT,
  CUSTOMER_GETCART_REQUEST,
  CUSTOMER_GETCART_SUCCESS,
  CUSTOMER_GETCART_FAIL,
  CUSTOMER_CARTUPDATE_REQUEST,
  CUSTOMER_CARTUPDATE_SUCCESS,
  CUSTOMER_CARTUPDATE_FAIL,
  CUSTOMER_PLACEORDER_REQUEST,
  CUSTOMER_PLACEORDER_SUCCESS,
  CUSTOMER_PLACEORDER_FAIL,
  CUSTOMER_ADDTOCART_REQUEST,
  CUSTOMER_ADDTOCART_SUCCESS,
  CUSTOMER_ADDTOCART_FAIL,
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

export const getCart = () => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_GETCART_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
        Authorization: sessionStorage['token'],
      },
    }
    const custId = sessionStorage['id']
    const url = `http://localhost:8080/cart/getcart/${custId}`

    axios
      .get(url, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_GETCART_SUCCESS,
          payload: response,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_GETCART_FAIL,
          payload: error,
        })
      })
  }
}

export const updateCartQty = (menuId, qty) => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_CARTUPDATE_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
        Authorization: sessionStorage['token'],
      },
    }

    console.log('token ')
    console.log(sessionStorage['token'])

    const custId = sessionStorage['id']
    const url = `http://localhost:8080/cart/update/${custId}/${menuId}/${qty}`

    axios
      .post(url, {}, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_CARTUPDATE_SUCCESS,
          payload: response,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_CARTUPDATE_FAIL,
          payload: error,
        })
      })
  }
}

export const cusPlaceOrder = (placeOrders) => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_PLACEORDER_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
        Authorization: sessionStorage['token'],
      },
    }
    const url = 'http://localhost:8080/manager/add'

    console.log('In action ')
    console.log(placeOrders)

    const body = {
      placeOrders,
    }

    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_PLACEORDER_SUCCESS,
          payload: response,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_PLACEORDER_FAIL,
          payload: error,
        })
      })
  }
}

export const cusAddtoCart = (menuId, qty) => {
  return (dispatch) => {
    dispatch({
      type: CUSTOMER_ADDTOCART_REQUEST,
    })

    const header = {
      headers: {
        'Content-Type': 'application/json',
        Authorization: sessionStorage['token'],
      },
    }
    const url = 'http://localhost:8080/cart/add'

    const custId = sessionStorage['id']

    const body = {
      custId,
      menuId,
      qty,
    }

    axios
      .post(url, body, header)
      .then((response) => {
        dispatch({
          type: CUSTOMER_ADDTOCART_SUCCESS,
          payload: response,
        })
      })
      .catch((error) => {
        dispatch({
          type: CUSTOMER_ADDTOCART_FAIL,
          payload: error,
        })
      })
  }
}
