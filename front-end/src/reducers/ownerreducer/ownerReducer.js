import {
  OWNER_ADDEMPLOYEE_REQUEST,
  OWNER_ADDEMPLOYEE_SUCCESS,
  OWNER_ADDEMPLOYEE_FAIL,
  RESET_ADDEMPLOYEE_STATE,
} from '../../constants/ownerconstants/ownerConstants'

export const ownerAddEmployeeReducer = (state = {}, action) => {
  switch (action.type) {
    case OWNER_ADDEMPLOYEE_REQUEST:
      return { loading: true }
    case OWNER_ADDEMPLOYEE_SUCCESS:
      return { loading: false, response: action.payload }
    case OWNER_ADDEMPLOYEE_FAIL:
      return { loading: false, error: action.payload }
    case RESET_ADDEMPLOYEE_STATE:
      return (state = '')
    default:
      return state
  }
}
