import './App.css'
import { BrowserRouter as Router, Route, Switch } from 'react-router-dom'
import AboutScreen from './screens/common/AboutScreen'
import CustomerSignupScreen from './screens/customer/CustomerSignupScreen'
import AdminSignupScreen from './screens/common/AdminSignupScreen'
import AdminSigninScreen from './screens/common/AdminSigninScreen'
import HomeScreen from './screens/common/HomeScreen'
import Navigation from './components/Navigation'

function App() {
  return (
    <div>
      <Router>
        <Navigation />
        <div className="container">
          <Switch>
            <Route path="/home" component={HomeScreen} />

            <Route path="/adminsignup" component={AdminSignupScreen} />
            <Route path="/adminsignin" component={AdminSigninScreen} />

            <Route path="/customersignup" component={CustomerSignupScreen} />
          </Switch>
        </div>
      </Router>
    </div>
  )
}

export default App
