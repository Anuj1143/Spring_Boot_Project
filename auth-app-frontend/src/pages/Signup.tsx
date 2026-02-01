import {
  Card,
  CardContent,
  CardHeader,
  CardTitle,
  CardDescription,
} from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { CheckCircle2Icon,  Mail, User } from "lucide-react";
import { motion } from "framer-motion";
import { useState,  } from "react";
import toast from "react-hot-toast";
import type RegisterData from "@/models/RegisterData";
import { registerUser } from "@/services/AuthService";
import { useNavigate } from "react-router";
import { Alert, AlertTitle } from "@/components/ui/alert";
import { Spinner } from "@/components/ui/spinner";
import OAuth2Buttons from "@/components/OAuth2Buttons";
export default function Signup() {
    const [data, setData]=useState<RegisterData>({
        name:"",
        email:"",
        password:"",

    });

    const[loading, setLoading]=useState<boolean>(false);
    const[error, setError]=useState<any>(null);
    const navigate=useNavigate();
    //handle form change
    const handleInputChange=(event:React.ChangeEvent<HTMLInputElement>)=>{
        // console.log(event.target.name);
        // console.log(event.target.value);
        setData((value)=>({
            ...value,
            [event.target.name]:event.target.value,
        }));

  
    };
          //handling form submit
    const handleFormSubmit=async(event:React.FormEvent)=>{
            event.preventDefault();
            console.log(data);
            //validation
            if(data.name.trim()===""){
                toast.error("Name is required !");
                return;
            }
            if(data.email.trim()===""){
                toast.error("Email is required !");
                return;
            }
            if(data.password.trim()===""){
                toast.error("Password is required !");
                return;
            }

            //form registeration for submit
            try {
            setLoading(true);    
            const result= await registerUser(data);
            console.log(result);
            toast.success("User register Successfully...")
            setData({
              name:"",
              email:"",
              password:"",
            });
            //navigate login page
            navigate("/login");
            } catch (error:any) {   
                console.log(error);
                toast.error("Error in register the user");
                if(error?.status==400){
                  setError(error);
                }else{
                  setError(error);
                }

            }finally{
              setLoading(false);
            }

        };

  return (
    <div className="min-h-screen flex items-start justify-center bg-linear-to-br from-white via-slate-100 to-white dark:from-black dark:via-slate-900 dark:to-black transition-colors px-4 pt-15 pb-20">
      <motion.div
        initial={{ opacity: 0, y: 40 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6 }}
        className="w-full max-w-md my-auto"
      >
        <Card className="rounded-3xl border-slate-200 dark:border-slate-800 bg-white/80 dark:bg-slate-900/70 backdrop-blur shadow-xl">
          <CardHeader className="text-center space-y-2">
            <CardTitle className="text-3xl font-bold bg-clip-text text-transparent bg-linear-to-r from-cyan-500 to-purple-600">
              Create Your Account
            </CardTitle>
            <CardDescription className="text-slate-600 dark:text-slate-400">
              Join the future of secure authentication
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
           
          <CardContent>
             <form onSubmit={handleFormSubmit} className="space-y-6">
            {/* Name */}
            <div className="space-y-2">
              <Label htmlFor="name">Full Name</Label>
              <div className="relative">
                <User className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-slate-400" />
                <Input
                  id="name"
                  type="text"
                  placeholder="John Doe"
                  className="pl-10 rounded-xl"
                  name="name"
                  value={data.name}
                  onChange={handleInputChange}
                />
              </div>
            </div>

            {/* Email */}
            <div className="space-y-2">
              <Label htmlFor="email">Email</Label>
              <div className="relative">
                <Mail className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-slate-400" />
                <Input
                  id="email"
                  type="email"
                  placeholder="you@example.com"
                  className="pl-10 rounded-xl"
                  name="email"
                  value={data.email}
                  onChange={handleInputChange}
                />
              </div>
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
                value={data.password}
                onChange={handleInputChange}
              />
            </div>

            {/* Sign Up Button */}
            <Button className="w-full rounded-xl">{loading? <><Spinner /> Please wait...</>: ("Create Account")} </Button>

            {/* Divider */}
            <div className="relative flex items-center">
              <div className="grow border-t border-slate-300 dark:border-slate-700" />
              <span className="mx-4 text-xs text-slate-500">OR</span>
              <div className="grow border-t border-slate-300 dark:border-slate-700" />
            </div>

            {/* Social Signup */}
            <OAuth2Buttons />
            {/* Footer Link */}
            <p className="text-center text-sm text-slate-500">
              Already have an account?{" "}
              <span className="text-cyan-500 hover:underline cursor-pointer">
                Sign in
              </span>
            </p>
            </form>
          </CardContent>
          
        </Card>
      </motion.div>
    </div>
  );
}
