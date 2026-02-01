
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { CheckCircle2Icon } from "lucide-react";
import { motion } from "framer-motion";
import { useState, type FormEvent } from "react";
import type LoginData from "@/models/LoginData";
import toast from "react-hot-toast";

import { useNavigate } from "react-router";
import { Alert, AlertTitle } from "@/components/ui/alert";
import { Spinner } from "@/components/ui/spinner";
import useAuth from "@/auth/Store";
import OAuth2Buttons from "@/components/OAuth2Buttons";

export default function Login() {
 const [loginData, setLoginData]= useState<LoginData>({
    email:"",
    password:"",
  });
  const[loading,setLoading]=useState<boolean>(false);
  const[error, setError]=useState<any>(null);
  const navigate=useNavigate();
  const login = useAuth((state)=>state.login);

  const handleInputChanges=(event:React.ChangeEvent<HTMLInputElement>)=>{
    setLoginData({
      ...loginData,
      [event.target.name]:event.target.value

    });

  };
  const handleFormSubmit=async(event:FormEvent)=>{
    event.preventDefault();
   
    //validation
    if(loginData.email.trim()===""){
      toast.error("Input Required!!");
      return;

    }
    if(loginData.password.trim()===""){
      toast.error("Input Required!!");
      return;
    }
    //server call for login
    //  console.log(event.target);
    // console.log(loginData);
    try {

      setLoading(true);      
     //const userInfo= await loginUser(loginData);
     //login function: use auth

    await login(loginData);

     toast.success("Login Success");
     //console.log(userInfo);
     navigate("/dashboard");
     //save the current user logged in informations
     //localStorage

    } catch (error:any) {
      console.log(error);
      
      toast.error("Error!")
      if(error?.status==400){
          setError(error);
      }
      else{
        setError(error);
      }

    }finally{
      setLoading(false);
    }

  }
  return (
    <div className="min-h-screen flex items-center justify-center bg-linear-to-br from-white via-slate-100 to-white dark:from-black dark:via-slate-900 dark:to-black transition-colors px-4 pt-10 pb-10">
      <motion.div
        initial={{ opacity: 0, y: 40 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6 }}
        className="w-full max-w-md"
      >
        <Card className="rounded-3xl border-slate-200 dark:border-slate-800 bg-white/80 dark:bg-slate-900/70 backdrop-blur shadow-xl">
          <CardHeader className="text-center space-y-2">
            <CardTitle className="text-3xl font-bold bg-clip-text text-transparent bg-linear-to-r from-cyan-500 to-purple-600">
              Welcome Back
            </CardTitle>
            <CardDescription className="text-slate-600 dark:text-slate-400">
              Sign in to continue to your secure dashboard
            </CardDescription>
            {/* alert */}
            {
              error && (
                 <div className="mt-6">
              <Alert variant={"destructive"}>
                <CheckCircle2Icon />
                <AlertTitle>{
                    error?.response? error?.response?.data?.message: error?.message
                  }</AlertTitle>
              </Alert>
            </div>
              )
            }
          </CardHeader>

          <CardContent >
            {/* Email */}
            <form action="" className="space-y-6" onSubmit={handleFormSubmit}>
            <div className="space-y-2">
              <Label htmlFor="email">Email</Label>
              <Input
                id="email"
                type="email"
                placeholder="you@example.com"
                className="rounded-xl"
                name="email"
                value={loginData.email}
                onChange={handleInputChanges}
              />
            </div>

            {/* Password */}
            <div className="space-y-2">
              <Label htmlFor="password">Password</Label>
              <Input
                id="password"
                type="password"
                placeholder="••••••••"
                className="rounded-xl"
                name="password"
                value={loginData.password}
                onChange={handleInputChanges}
              />
            </div>

            {/* Login Button */}
            <Button disabled={loading} className="w-full cursor-pointer rounded-xl">
              {loading ?   <><Spinner />Please wait..</> : ("Login")}
              </Button>

            {/* Divider */}
            <div className="relative flex items-center">
              <div className="grow border-t border-slate-300 dark:border-slate-700" />
              <span className="mx-4 text-xs text-slate-500">OR</span>
              <div className="grow border-t border-slate-300 dark:border-slate-700" />
            </div>

            {/* Social Login */}
           
              <OAuth2Buttons />
            {/* Footer Links */}
            <p className="text-center text-sm text-slate-500">
              Don’t have an account?{" "}
              <span className="text-cyan-500 hover:underline cursor-pointer">
                Sign up
              </span>
            </p>
            </form>
          </CardContent>
        </Card>
      </motion.div>
    </div>
  );
}
