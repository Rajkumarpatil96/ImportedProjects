import React, { useState } from 'react';
import { useDispatch } from 'react-redux';
import "./Login.css";
import { login } from '../features/Userslice';

const Login = () => {
    const[name,setName]=useState("");
    const[number,setNumber]=useState("");
    const[email,setEmail]=useState("");
    const[password,setPassword]=useState("");
    
    const dispatch = useDispatch();
    
    const handleSubmit = (e) => {
      e.preventDefault();
      
      dispatch(login({
        name:name,
        email:email,
        password:password,
        loggedIn: true,
        
      }));
    }
      

  return (
    <div className='login'>
        <form className='login__form' onSubmit={(e) => handleSubmit(e)}>
            <h1>Login Here</h1><br></br>
            <input
             type={"name"}
             placeholder="Name"
            value={name}
            onChange={(e)=>setName(e.target.value)}
            /><br></br>
             <input
             type={"number"}
             placeholder="Number"
            value={number}
            onChange={(e)=>setNumber(e.target.value)}
            /><br></br>

            <input 
            type={"email"}
             placeholder="Email" 
             value={email}
             onChange={(e)=>setEmail(e.target.value)}
             /><br></br>

            <input 
            type={"password"}
             placeholder="Password"
              value={password}
              onChange={(e)=>setPassword(e.target.value)}
              /><br></br>
            
    <button type='submit'>submit</button>
        </form>
      
    </div>
  )
}

export default Login;
