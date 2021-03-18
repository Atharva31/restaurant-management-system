import { combineReducers } from 'redux'
import {
  adminSigninReducer,
  adminSignupReducer,
  admincheckStockReducer,
  adminsupplierReducer,
  adminupdateReducer,
  adminmenuReducer,
  admingetallingredientsReducer,
  adminAddMenu,
} from './adminReducer'
import {
  customerSigninReducer,
  customerSignupReducer,
  customerCartReducer,
  updateCartcustomerCartReducer,
  customerPlaceOrderReducer,
  customerAddToCartReducer,
} from './customerReducers'
import { ownerAddEmployeeReducer } from './ownerreducer/ownerReducer'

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
  addmenu: adminAddMenu,
  customerCart: customerCartReducer,
  updateCart: updateCartcustomerCartReducer,
  customerPlaceOrder: customerPlaceOrderReducer,
  customerAddToCart: customerAddToCartReducer,
})

export default reducers
