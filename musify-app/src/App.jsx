import Login from "./components/Login"
import Register from "./components/Register"
import { Toaster } from 'react-hot-toast';

const App=()=>{
  return(
    <div>
       <Toaster position="top-right" />
      <Login/>
      {/* <Register/> */}
    </div>
  )
}
export default App 