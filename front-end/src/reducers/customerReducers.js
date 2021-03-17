import {
  CUSTOMER_SIGNUP_REQUEST,
  CUSTOMER_SIGNUP_SUCCESS,
  CUSTOMER_SIGNUP_FAIL,
  CUSTOMER_SIGNIN_REQUEST,
  CUSTOMER_SIGNIN_SUCCESS,
  CUSTOMER_SIGNIN_FAIL,
} from '../constants/customerConstants'

export const customerSignupReducer = (state = {}, action) => {
  switch (action.type) {
    case CUSTOMER_SIGNUP_REQUEST:
      return { loading: true }
    case CUSTOMER_SIGNUP_SUCCESS:
      return { loading: false, response: action.payload }
    case CUSTOMER_SIGNUP_FAIL:
      return { loading: false, error: action.payload }
    default:
      return state
  }
}

export const customerSigninReducer = (state = {}, action) => {
  switch (action.type) {
    case CUSTOMER_SIGNIN_REQUEST:
      return { loading: true }
    case CUSTOMER_SIGNIN_SUCCESS:
      return { loading: true, response: action.payload }
    case CUSTOMER_SIGNIN_FAIL:
      return { loading: true, response: action.payload }
    default:
      return state
  }
}
