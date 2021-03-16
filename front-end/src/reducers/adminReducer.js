import {
  ADMIN_SIGNUP_REQUEST,
  ADMIN_SIGNUP_SUCCESS,
  ADMIN_SIGNUP_FAIL,
  ADMIN_SIGNIN_REQUEST,
  ADMIN_SIGNIN_SUCCESS,
  ADMIN_SIGNIN_FAIL,
  ADMIN_SIGNOUT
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
