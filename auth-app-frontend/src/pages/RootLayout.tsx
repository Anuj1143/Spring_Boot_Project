
import { Outlet } from "react-router";
import Navbar from "../components/navbar";
import {Toaster} from "react-hot-toast";

function RootLayout(){
    return(
        <div>
            <Toaster></Toaster>
            <Navbar></Navbar>
            <Outlet></Outlet>
        </div>
    )
}
export default RootLayout