import {assets} from '../assets/assets.js';
import toast, { Toaster } from 'react-hot-toast';
import { useState } from 'react';

import { userAuth } from '../context/AuthContext'


const Register=()=>{

    const [email,setEmail]=useState('');
    const [password,setPassword]=useState('');
    const [confirmPassword,setConfirmPassword]=useState('');
    const [error,setError]=useState('');
    const [loading,setLoading]=useState(false);



    //why func() is asynchrous?
    //Submiting the form ,collecting the data,and sending it to the backend is a time taking process so we need to make it asynchrous so that it does not block the UI and user can continue to use the app while the request is being processed in the background.
    //await without async will give error because await can only be used inside an async function.

    const handleSubmit= async(e)=>{
        e.preventDefault();

        if(!email || !password || !confirmPassword){
            setError('Please fill in all fields');
            // toast.error(error); ela rayacchu but since it is async function and error is set after this line it will not show the error message so we can directly pass the string to toast.error
            toast.error('Please fill in all fields');
            return;
        }

        if(password !== confirmPassword){
            setError('Passwords do not match');
            toast.error('Passwords do not match');  
            return;
        }


        console.log('Email:', email);
        console.log('Password:', password);
        console.log('Confirm Password:', confirmPassword);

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
                Join Musify
            </h2>
            <p className="text-gray-300 ">
                Create an account to start you music journey with us
            </p>

{/* 
            Registration Form--->  2 divs kabatti it is looking like border color */}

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
                            value={email} onChange={(e) => setEmail(e.target.value)} />

                        </div>

                        {/* password Field */}

                        <div>
                            <label htmlFor="password" className="block text-sm font-medium text-gray-300">
                                Password
                            </label>
                            <input type="password" name="password" id="password" placeholder="Enter your password" autoComplete="password" required 
                            className="bg-gray-800 text-gray-300 placeholder:text-gray-500 border border-gray-500 focus:ring-2 focus:ring-purple-500 focus:outline-none rounded-md mt-2 p-2 w-full"
                            value={password} onChange={(e) => setPassword(e.target.value)} />
                        </div>

                          {/*  Confirm password Field */}

                        <div>
                            <label htmlFor="confirmPassword" className="block text-sm font-medium text-gray-300">
                                Confirm Password
                            </label>
                            <input type="password" name="confirmPassword" id="confirmPassword" placeholder="Confirm your password" autoComplete="password" required 
                            className="bg-gray-800 text-gray-300 placeholder:text-gray-500 border border-gray-500 focus:ring-2 focus:ring-purple-500 focus:outline-none rounded-md mt-2 p-2 w-full"
                            value={confirmPassword} onChange={(e) => setConfirmPassword(e.target.value)} />
                        </div>


                        <button className="w-full text-white font-bold bg-gradient-to-r from-[#7C3AED] to-[#6D28D9] hover:from-[#6D28D9] hover:to-[#7C3AED] py-2 px-4 rounded-md transition-all duration-200">
                            Register
                        </button>

                        
                      

                    </form>

                    {/* Switch to Login */}
                    <div>
                        <p className="text-gray-300 m-2 text-center">Already have an account? <a href="/login" className="text-purple-500 hover:underline">Login</a></p>
                    </div>


                    {/* Terms and Conditions */}
                    <div>
                        <p className="text-gray-500 text-sm m-2 text-center">By creating an account, you agree to our <a href="/terms" className="text-purple-500 hover:underline">Terms and Conditions</a> and <a href="/privacy" className="text-purple-500 hover:underline">Privacy Policy</a></p>
                    </div>

                </div>

            </div>

            
        </div>

    )
}

export default Register;