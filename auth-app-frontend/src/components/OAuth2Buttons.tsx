
import { NavLink } from "react-router";
import { Button } from "./ui/button";
import { Github, Mail } from "lucide-react";

function OAuth2Buttons(){
    return(
         <div className="space-y-3">
             <NavLink to={`${import.meta.env.VITE_BASE_URL || "http://localhost:8081"}/oauth2/authorization/google`} className={'block'}>
                 <Button type="button" variant="outline" className="w-full cursor-pointer rounded-xl gap-2">
                <Mail className="h-4 w-4" />
                Continue with Google
              </Button>
             </NavLink>
              <NavLink to={`${import.meta.env.VITE_BASE_URL || "http://localhost:8081"}/oauth2/authorization/github`} className={'block'}>
                <Button  type="button" variant="outline" className="w-full   cursor-pointer rounded-xl gap-2">
                <Github className="h-4 w-4" />
                Continue with GitHub
              </Button>
              </NavLink>
            </div>
    )
}
export default OAuth2Buttons;