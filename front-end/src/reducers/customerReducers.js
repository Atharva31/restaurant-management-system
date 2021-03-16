import {
  CUSTOMER_SIGNUP_REQUEST,
  CUSTOMER_SIGNUP_SUCCESS,
  CUSTOMER_SIGNUP_FAIL,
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
