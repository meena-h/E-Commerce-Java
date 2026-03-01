import logo from './logo.svg';
import './App.css';
import axios from 'axios';
import { useEffect, useState } from 'react';

// axios library

function App() {

  // useState Hook - 
  const [users,setUsers] = useState([]); // list of users from backend app

  useEffect(()=>{
      fetchAllUsers();
  },[]);

  async function fetchAllUsers(){
    try {
      //console.log("fetchAllUsers Method Executed")
        const response  = await axios.get("http://localhost:8050/api/users");
        console.log(response.data);
        setUsers(response.data);
    }catch(error){
      console.log("Error Fetch User Data ",error);
    } 
  }

// JSX
  return (
    <div className='container mt-5'>
      <table className='table table-striped table-bordered'>
        <thead className='table-dark'>
          <tr>
            <th>FirstName</th>
            <th>LastName</th>
            <th>username</th>
            <th>Email</th>
            <th>Phone</th>
          </tr>
        </thead>
        <tbody>
            {
              users.map((user,index)  => (
                <tr>
                  <td>{user.firstName}</td>
                  <td>{user.lastName}</td>
                  <td>{user.credential.username}</td>
                  <td>{user.emailAddress}</td>
                  <td>{user.contact}</td>
                </tr>
              ))
            }

        </tbody>
      </table>
    </div>
  );
}

export default App;
