import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import Header from '../../components/Header'
import { signin } from '../../actions/adminActions'
import { useDispatch, useSelector } from 'react-redux'
const AdminSigninScreen = (props) => {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')

  const adminSignin = useSelector((store) => store.adminSignin)
  const { loading, error, response } = adminSignin

  const dispatch = useDispatch()
  const onSignin = () => {
    dispatch(signin(username, password))
  }

  useEffect(() => {
    if (response) {
      sessionStorage.setItem('id', response.id)
      sessionStorage.setItem('role', response.role)
      sessionStorage.setItem('name', response.name)
      sessionStorage.setItem('Loggedin', true)
      sessionStorage.setItem('token', 'Bearer ' + response.token)
      props.history.push('/home')
    } else if (response && response.status == 'error') {
      alert(response.error)
    } else if (error) {
      alert(error)
    }
  }, [loading, error, response])

  return (
    <div>
      <Header title="Signin" />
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
            New User? <Link to="/adminsignup">Signup here</Link>
          </div>
        </div>
      </div>
      {loading && (
        <div className="spinner-border" role="status">
          <span className="visually-hidden">Loading...</span>
        </div>
      )}
    </div>
  )
}

export default AdminSigninScreen
