import { combineReducers } from 'redux'
import {
  adminSigninReducer,
  adminSignupReducer,
  admincheckStockReducer,
} from './adminReducer'
import {
  customerSigninReducer,
  customerSignupReducer,
} from './customerReducers'
import { ownerAddEmployeeReducer } from './ownerreducer/ownerReducer'

const reducers = combineReducers({
  adminSignup: adminSignupReducer,
  adminSignin: adminSigninReducer,
  customerSignup: customerSignupReducer,
  customerSignin: customerSigninReducer,
  stockChecking: admincheckStockReducer,
  ownerAddEmployee: ownerAddEmployeeReducer,
})

export default reducers
