import './App.css'
import { BrowserRouter as Router, Route, Switch } from 'react-router-dom'
import AboutScreen from './screens/common/AboutScreen'
import CustomerSignupScreen from './screens/customer/CustomerSignupScreen'
import AdminSignupScreen from './screens/common/AdminSignupScreen'
import AdminSigninScreen from './screens/common/AdminSigninScreen'
import UpdateStockScreen from './screens/common/UpdateStockScreen'
import AddMenuScreen from './screens/common/AddMenuScreen'
import MenuScreen from './screens/common/MenuScreen'
import Navbar from './components/Navbar'
import HomeScreen from './screens/common/HomeScreen'
import CustomerSigninScreen from './screens/customer/CustomerSigninScreen'
import CheckStockScreen from './screens/common/CheckStockScreen'
import OwnerAddEmployeeScreen from './screens/owner/OwnerAddEmployeeScreen'

function App() {
  return (
    <div>
      <Router>
        <Navbar />
        <div className="container">
          <Switch>
            <Route path="/" exact component={HomeScreen} />

            <Route path="/adminsignup" component={AdminSignupScreen} />
            <Route path="/adminsignin" component={AdminSigninScreen} />
            <Route path="/customersignin" component={CustomerSigninScreen} />
            <Route path="/customersignup" component={CustomerSignupScreen} />
            <Route
              path="/owneraddemployee"
              component={OwnerAddEmployeeScreen}
            />
            <Route path="/stocks" component={CheckStockScreen} />
            <Route path="/updatestock" component={UpdateStockScreen} />
            <Route path="/menu" component={MenuScreen} />
            <Route path="/addmenu" component={AddMenuScreen} />
          </Switch>
        </div>
      </Router>
    </div>
  )
}

export default App
