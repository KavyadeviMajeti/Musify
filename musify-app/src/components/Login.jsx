import {assets} from '../assets/assets.js';
import { useState } from 'react';
import toast, { Toaster } from 'react-hot-toast';

const Login=()=>{

    const [email,setEmail]=useState('');
    const [password,setPassword]=useState('');
    const [error,setError]=useState('');
    const [loading,setLoading]=useState(false);


    const handleSubmit= async(e)=>{
        e.preventDefault();
        
        if(!email || !password){ 
            setError('Please fill in all fields');
            toast.error('Please fill in all fields');
            return;
        }

        if(password.length < 6){
            setError('Password must be at least 6 characters');
            toast.error('Password must be at least 6 characters');
            return;
        }   

        if(email.length < 6){
            setError('Email must be at least 6 characters');
            toast.error('Email must be at least 6 characters');
            return;
        }   

        if(!email.includes('@') ||!email.includes('.') ||email.startsWith('@') || email.startsWith('.') ||email.endsWith('@') || email.endsWith('.') ||email.includes('..')|| email.includes(' ')){
            setError('Please enter a valid email');
            toast.error('Please enter a valid email');
            return;
        }
        
        // if(password.includes(' ')||password.includes('@')||password.includes('#')||password.includes('$')||password.includes('%')||password.includes('^')||password.includes('&')||password.includes('*')||password.includes('(')||password.includes(')')||password.includes('-')||password.includes('+')||password.includes('=')||password.includes('{')||password.includes('}')||password.includes('[')||password.includes(']')||password.includes('|')||password.includes('\\')||password.includes(':')||password.includes(';')||password.includes('"')||password.includes("'")||password.includes('<')||password.includes('>')||password.includes(',')||password.includes('.')||password.includes('?')||password.includes('/') ){
        
        //instead of this repeated checking we can use regex to check for special characters in the password
        const specialCharacters = /[ @#$%^&*()\-+={}\[\]|\\:;"'<>,.?/]/;
        if(specialCharacters.test(password)){
            setError('Password cannot contain spaces or special characters');
            toast.error('Password cannot contain spaces or special characters');
            return;
        }   



        console.log('Email:', email);
        console.log('Password:', password);

    }

   return(
    
     <div className=" bg-gradient-to-br from-[#17132B] to-[#2B1248] min-h-screen  flex justify-center items-center flex-col">
            
                <div className="flex  items-center gap-1  -translate-y-1 ">
                    <div >
                        <img src={assets.logo} alt="logo" className="w-[100px] h-[100px] object-contain "/>
                    </div>
                    <div className="text-white text-4xl font-bold pt-4">
                        Musify
                    </div>
    
                </div>
    
                <h2 className="text-white text-2xl font-semibold m-1">
                    Welcome Back
                </h2>
                <p className="text-gray-300 ">
                    Sign in to continue your listening
                </p>
    
    {/* 
                Login  Form--->  2 divs kabatti it is looking like border color */}
    
                <div className="bg-gradient-to-r from-[#7C3AED] via-[#F02D8B] to-[#6D28D9] rounded-2xl p-[1px] m-2 w-[400px]">
    
                    <div className="bg-gray-900/80 backdrop-blur-lg rounded-2xl p-8">
    
                        <form className="space-y-6" onSubmit={handleSubmit}>
    
                            {/* email Field */}
    
                             <div>
                                <label htmlFor="email" className="block text-sm font-medium text-gray-300">
                                    Email Address
                               </label>
                                <input type="email" name="email" id="email" placeholder="Enter your email" required autoComplete="email" 
                                className="bg-gray-800 text-gray-300 placeholder:text-gray-500 border border-gray-500 focus:ring-2 focus:ring-purple-500 focus:outline-none rounded-md mt-2 p-2 w-full  transition-all duration-200"
                                value={email} onChange={(e)=>setEmail(e.target.value)}/>
    
                            </div>
    
                            {/* password Field */}
    
                            <div>
                                <label htmlFor="password" className="block text-sm font-medium text-gray-300">
                                    Password
                                </label>
                                <input type="password" name="password" id="password" placeholder="Enter your password" autoComplete="password" required 
                                className="bg-gray-800 text-gray-300 placeholder:text-gray-500 border border-gray-500 focus:ring-2 focus:ring-purple-500 focus:outline-none rounded-md mt-2 p-2 w-full"
                                value={password} onChange={(e)=>setPassword(e.target.value)}/>
                            </div>
    
                            
    
                            <button className="w-full text-white font-bold bg-gradient-to-r from-[#7C3AED] to-[#6D28D9] hover:from-[#6D28D9] hover:to-[#7C3AED] py-2 px-4 rounded-md transition-all duration-200">
                                Login
                            </button>
    
                            
                          
    
                        </form>
    
                        {/* Switch to Login */}
                        <div>
                            <p className="text-gray-300 m-2 text-center">Don't have an account? <a href="/register" className="text-purple-500 hover:underline">Register</a></p>
                        </div>
    
    
                        
    
                    </div>
    
                </div>
    
                
            </div>
    
   )
}

export default Login;