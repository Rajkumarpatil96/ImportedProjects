import React from 'react'
import { useSelector } from 'react-redux';
import Login from './components/Login';
import { selectUser } from './features/Userslice';
import Logout from './components/Logout';

const App = () => {
  const user = useSelector(selectUser);

  return (
    <div>{user ? <Logout/> : <Login/>}</div>
  )
};

export default App;



