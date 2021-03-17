import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import Header from '../../components/Header'
import { signin, getstock } from '../../actions/adminActions'
import { useDispatch, useSelector } from 'react-redux'

const CheckStockScreen = (props) => {
  const stockChecking = useSelector((store) => store.stockChecking)

  const { loading, response, error } = stockChecking

  const dispatch = useDispatch()
  useEffect(() => {
    dispatch(getstock())
  }, [])

  useEffect(() => {}, [error, response, loading])
  // let data = Array.prototype(stockChecking.response)

  return (
    <div>
      <table className="table table-striped">
        <thead>
          <tr>
            <th>Id</th>
            <th>Ingredient</th>
            <th>Qty</th>
            <th>Action</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {response &&
            response.data &&
            response.data.length > 0 &&
            response.data.map((ing) => {
              return (
                <tr>
                  <td>{ing.id}</td>
                  <td>{ing.ingredient}</td>
                  <td>{ing.qty}</td>
                  <td>
                    <Link to="/updatestock">Update</Link>
                  </td>
                  <td>
                    <Link to="/">Delete</Link>
                  </td>
                </tr>
              )
            })}
        </tbody>
      </table>
    </div>
  )
}

export default CheckStockScreen
