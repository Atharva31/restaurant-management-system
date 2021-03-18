import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import Header from '../../components/Header'
import { getmenu } from '../../actions/adminActions'
import { useDispatch, useSelector } from 'react-redux'

const MenuScreen = (props) => {
  const menu = useSelector((store) => store.getallmenu)

  const { loading, response, error } = menu

  const dispatch = useDispatch()

  useEffect(() => {
    dispatch(getmenu())
  }, [])

  useEffect(() => {}, [error, response, loading])

  const addMenu = () => {
    props.history.push('/addmenu')
  }

  return (
    <div>
      <table className="table table-striped">
        <thead>
          <tr>
            <th>Id</th>
            <th>Category</th>
            <th>Name</th>
            <th>Price</th>
          </tr>
        </thead>
        <tbody>
          {response &&
            response.data &&
            response.data.length > 0 &&
            response.data.map((menu) => {
              return (
                <tr>
                  <td>{menu.id}</td>
                  <td>{menu.menuName}</td>
                  <td>{menu.price}</td>
                  <td>{menu.category}</td>
                </tr>
              )
            })}
        </tbody>
      </table>
      <button
        onClick={() => {
          addMenu()
        }}
        className="btn btn-warning">
        AddMenu
      </button>
    </div>
  )
}

export default MenuScreen
