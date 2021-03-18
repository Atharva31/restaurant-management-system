import { useState, useEffect } from 'react'
import { getmenu } from '../../actions/adminActions'
import { useDispatch, useSelector } from 'react-redux'
import * as AiIcons from 'react-icons/ai'
import { cusAddtoCart } from '../../actions/customerActions'

const CustomerMenuScreen = () => {
  const menu = useSelector((store) => store.getallmenu)

  const { loading, response, error } = menu
  const dispatch = useDispatch()
  useEffect(() => {
    dispatch(getmenu())
  }, [])

  const addToCart = (menuId) => {
    dispatch(cusAddtoCart(menuId, 1))
  }
  const DeleteFromCart = (menuId) => {
    dispatch(cusAddtoCart(menuId, -1))
  }

  useEffect(() => {}, [error, response, loading])
  return (
    <div>
      <table className="table table-striped">
        <thead>
          <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Price</th>
            <th>Category</th>
          </tr>
        </thead>
        <tbody>
          {response &&
            response.data &&
            response.data.length > 0 &&
            response.data.map((menu) => {
              return (
                <tr>
                  <td>{menu.menuName}</td>
                  <td>{menu.price}</td>
                  <td>{menu.category}</td>
                  <td>
                    <button
                      onClick={() => {
                        addToCart(menu.id)
                      }}
                      className="btn btn-success"
                    >
                      Add Item
                    </button>
                    <button
                      onClick={() => {
                        DeleteFromCart(menu.id)
                      }}
                      className="btn btn-danger"
                    >
                      Remove Item
                    </button>
                  </td>
                </tr>
              )
            })}
        </tbody>
      </table>
    </div>
  )
}

export default CustomerMenuScreen
