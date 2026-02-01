
import useAuth from "@/auth/Store";
import { Button } from "./ui/button";
import { NavLink, useNavigate } from "react-router";


function Navbar(){
    const { user, accessToken, logout } = useAuth();

  const isLoggedIn = Boolean(accessToken && user);
  const navigate=useNavigate();

    return(
       <nav className="py-5 md:py-0  dark:border-b border-gray-700 flex md:flex-row flex-col gap-4 md:gap-0 md:h-14 justify-around items-center ">
        {/* brand logo */}
        <div className="font-semibold items-center flex gap-2">
            <span className="inline-block text-center h-6 w-6 rounded-md bg-linear-to-r from-primary to-primary/40">{"A"}</span>
            <span className="text-base tracking-tight">Auth App</span>
        </div>
        <div className="flex gap-4 items-center">
            {
            isLoggedIn ? (<>
            <NavLink to={"/dashboard/profile"}>{user?.name}</NavLink>
            
            <Button onClick={()=>{
                logout()
                navigate("/")
            }} size={"sm"} className="cursor-pointer" variant={"outline"}>Logout</Button>
            
           </>
            ) : (
            <>
            <NavLink to={"/"}>Home</NavLink>
            <NavLink to={"/login"}>
            <Button size={"sm"} className="cursor-pointer" variant={"outline"}>Login</Button>
            </NavLink>
            <NavLink to={"/signup"}>
                    <Button size={"sm"} className="cursor-pointer" variant={"outline"}>SignUp</Button>
            </NavLink>
            </>
            )

            }
            
        </div>
       </nav>
    )
}   

export default Navbar