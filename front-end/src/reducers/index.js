import { combineReducers } from 'redux'
import {
  adminSigninReducer,
  adminSignupReducer,
  admincheckStockReducer,
  adminsupplierReducer,
  adminupdateReducer,
  adminmenuReducer,
  admingetallingredientsReducer,
  adminAddMenuReducer,
  admingetFeedbackReducer,
  admingetprofileReducer,
  adminupdateProfileReducer,
} from './adminReducer'
import {
  customerSigninReducer,
  customerSignupReducer,
} from './customerReducers'
import {
  ownerAddEmployeeReducer,
  ownergetalltablesReducer,
  owneraddtableReducer,
} from './ownerreducer/ownerReducer'

const reducers = combineReducers({
  adminSignup: adminSignupReducer,
  adminSignin: adminSigninReducer,
  customerSignup: customerSignupReducer,
  customerSignin: customerSigninReducer,
  stockChecking: admincheckStockReducer,
  ownerAddEmployee: ownerAddEmployeeReducer,
  supplierChecking: adminsupplierReducer,
  updateStock: adminupdateReducer,
  getallmenu: adminmenuReducer,
  getAllIngredients: admingetallingredientsReducer,
  addmenu: adminAddMenuReducer,
  getfeedback: admingetFeedbackReducer,
  getadminProfile: admingetprofileReducer,
  adminupdateProfile: adminupdateProfileReducer,
  ownergetTables: ownergetalltablesReducer,
  owneraddtable: owneraddtableReducer,
})

export default reducers
