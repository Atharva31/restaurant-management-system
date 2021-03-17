import {
  ADMIN_SIGNUP_REQUEST,
  ADMIN_SIGNUP_SUCCESS,
  ADMIN_SIGNUP_FAIL,
  ADMIN_SIGNIN_REQUEST,
  ADMIN_SIGNIN_SUCCESS,
  ADMIN_SIGNIN_FAIL,
  ADMIN_SIGNOUT,
  GET_STOCK_REQUEST,
  GET_STOCK_SUCCESS,
  GET_STOCK_FAIL,
} from '../constants/adminConstants'

export const adminSignupReducer = (state = {}, action) => {
  switch (action.type) {
    case ADMIN_SIGNUP_REQUEST:
      return { loading: true }
    case ADMIN_SIGNUP_SUCCESS:
      return { loading: false, response: action.payload }
    case ADMIN_SIGNUP_FAIL:
      return { loading: false, error: action.payload }
    default:
      return state
  }
}

export const adminSigninReducer = (state = {}, action) => {
  switch (action.type) {
    case ADMIN_SIGNIN_REQUEST:
      return { loading: true }
    case ADMIN_SIGNIN_SUCCESS:
      return { loading: false, response: action.payload }
    case ADMIN_SIGNIN_FAIL:
      return { loading: false, error: action.payload }
    case ADMIN_SIGNOUT:
      return {}
    default:
      return state
  }
}

export const admincheckStockReducer = (state = {}, action) => {
  switch (action.type) {
    case GET_STOCK_REQUEST:
      return { loading: true }
    case GET_STOCK_SUCCESS:
      return { loading: false, response: action.payload }
    case GET_STOCK_FAIL:
      return { loading: false, error: action.payload }
    case ADMIN_SIGNOUT:
      return {}
    default:
      return state
  }
}
