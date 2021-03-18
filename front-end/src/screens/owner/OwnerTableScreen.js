import React from 'react'
import { getalltables } from '../../actions/owneraction/ownerAction'
import { useDispatch, useSelector } from 'react-redux'
import { useState, useEffect } from 'react'
const OwnerTableScreen = (props) => {
  const gettables = useSelector((store) => store.ownergetTables)

  const { loading, response, error } = gettables

  const dispatch = useDispatch()

  useEffect(() => {
    dispatch(getalltables())
  }, [])

  let role = sessionStorage['role']
  const addTable = () => {
    props.history.push('/addtable')
  }

  return (
    <div>
      <table className="table table-striped">
        <thead>
          <tr>
            <th>tableNo</th>
            <th>capacity</th>
            <th>status</th>
            <th>waiter_id</th>
            <th>customer_id</th>
          </tr>
        </thead>
        <tbody>
          {response &&
            response.data &&
            response.data.length > 0 &&
            response.data.map((table) => {
              return (
                <tr>
                  <td>{table.tableNo}</td>
                  <td>{table.capacity}</td>
                  <td>{table.status}</td>
                  <td>{table.waiter_id}</td>
                  <td>{table.customer_id}</td>
                </tr>
              )
            })}
        </tbody>
      </table>
       {(role == 'OWNER') &&
        <button
          onClick={() => {
            addTable()
          }}
          className="btn btn-warning">
          AddTable
        </button>
      }
    </div>
  )
}

export default OwnerTableScreen
