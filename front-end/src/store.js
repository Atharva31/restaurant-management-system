import { createStore, combineReducers, applyMiddleware } from 'redux'
import { adminSignupReducer, adminSigninReducer } from './reducers/adminReducer'
import { customerSignupReducer } from './reducers/customerReducers'
import logger from 'redux-logger'
import thunk from 'redux-thunk'
import { composeWithDevTools } from 'redux-devtools-extension'

// combined reducers
const reducers = combineReducers({
  adminSignup: adminSignupReducer,
  adminSignin: adminSigninReducer,
  customerSignup: customerSignupReducer,
})

const store = createStore(
  reducers,
  composeWithDevTools(applyMiddleware(logger, thunk))
)

export default store
