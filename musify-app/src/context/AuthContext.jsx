import {createContext} from "react";
import {useState, useContext } from "react";
import axios from 'axios';



export const AuthContext =createContext();


//custom hook for authentication 
export const userAuth=()=>{
    const context=useContext(AuthContext);
    if(!context){
        throw new Error("useAuth must be used within an AuthProvider");
    }
    return context;
}


export const AuthProvider=({children})=>{

    const API_BASED_URL="http://localhost:8080";


    const [user,setUser]=useState(null);///intial value is null becux user is Object type (contains email password ie >1 field)
    const [loading,setLoading]=useState(false);
    const [token ,setToken]=useState(localStorage.getItem("userToken"));


    const register=async(email,password)=>{
        try{
             const response=await axios.post(`${API_BASED_URL}/api/auth/register`,{email,password});
            //  console.log(response);
             if(response.status==200){

                return {
                    success:true,
                    message:'Registration Successful'
                }
             }
             else{
                return {
                    success:false,
                    message:response.data.message
                }
             }
        }
        catch(error){
            return {
                success:false,
                message:error.response?.data?.message || 'Registration Failed'
            }
        }
    }

    const contextValue={
            register
    }





    return(
       <AuthContext.Provider value={contextValue}>
        {children}
        </AuthContext.Provider>
       
    )
}