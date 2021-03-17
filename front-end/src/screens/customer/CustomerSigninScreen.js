import { useState, useEffect } from 'react'
import { useSelector, useDispatch } from 'react-redux'
import { Link } from 'react-router-dom'
import Header from '../../components/Header'
import { signin } from '../../actions/customerActions'

const CustomerSigninScreen = (props) => {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')

  const customerSignin = useSelector((store) => store.customerSignin)
  const { loading, error, response } = customerSignin

  const dispatch = useDispatch()
  const onSignin = () => {
    dispatch(signin(username, password))
  }

  useEffect(() => {
    if (response) {
      sessionStorage.setItem('id', response.id)
      sessionStorage.setItem('name', response.name)
      sessionStorage.setItem('token', response.token)
      sessionStorage.setItem('Loggedin', true)
      sessionStorage.setItem('isCustomer', true)
      props.history.push('/home')
    } else if (response && response.status == 'error') {
      alert(response.error)
    } else if (error) {
      alert(error)
    }
  }, [loading, error, response])

  return (
    <div>
      <Header title="Customer Signin" />
      <div className="form">
        <div className="mb-3">
          <label className="form-label">Username</label>
          <input
            onChange={(e) => {
              setUsername(e.target.value)
            }}
            type="text"
            className="form-control"
            placeholder="test@test.com"
          />
        </div>
        <div className="mb-3">
          <label className="form-label">Password</label>
          <input
            onChange={(e) => {
              setPassword(e.target.value)
            }}
            className="form-control"
            placeholder="*****"
            type="password"
          ></input>
        </div>
        <div className="mb-3">
          <button onClick={onSignin} className="btn btn-success">
            Singin
          </button>
          <div className="float-end">
            New User? <Link to="/customersignup">Signup here</Link>
          </div>
        </div>
      </div>
      {loading && <div>waiting for response</div>}
    </div>
  )
}

export default CustomerSigninScreen
