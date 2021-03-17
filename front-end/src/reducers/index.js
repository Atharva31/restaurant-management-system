import { combineReducers } from 'redux'
import { adminSigninReducer, adminSignupReducer } from './adminReducer'
import {
  customerSigninReducer,
  customerSignupReducer,
} from './customerReducers'

const reducers = combineReducers({
  adminSignup: adminSignupReducer,
  adminSignin: adminSigninReducer,
  customerSignup: customerSignupReducer,
  customerSignin: customerSigninReducer,
})

export default reducers
