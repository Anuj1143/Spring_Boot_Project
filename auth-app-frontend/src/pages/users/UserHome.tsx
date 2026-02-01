
import React, { useState } from "react";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { motion } from "framer-motion";
import {
  User,
  ShieldCheck,
  Activity,
  LogOut,
  Clock,
} from "lucide-react";

import useAuth from "@/auth/Store";
import { getCurrentUser } from "@/services/AuthService";
import type  UserT  from "@/models/User";
import toast from "react-hot-toast";

export default function UserHome() {
    const user=useAuth((state)=>state.user);
    const[user1,setUser1]=useState<UserT | null>(null);
    const getUserData=async()=>{
        try {
         const user1=await getCurrentUser(user?.email);
         toast.success("you are able to access secure api")
         setUser1(user1);
        } catch (error) {
            console.log(error);
            toast.error("error in getting data");
        }
    }
  return (
    <div className="min-h-screen bg-slate-50 dark:bg-slate-950 px-6 py-10">
      {/* Header */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.4 }}
        className="flex flex-col md:flex-row md:items-center md:justify-between mb-10"
      >
        <div>
          <h1 className="text-3xl font-bold">Welcome back, User 👋</h1>
          <p className="text-slate-500 dark:text-slate-400">
            Here’s a quick overview of your account
          </p>
        </div>
        <Button variant="outline" className="mt-4 md:mt-0 gap-2">
          <LogOut className="h-4 w-4" /> Logout
        </Button>
      </motion.div>

      {/* Stats */}
      <div className="grid gap-6 md:grid-cols-4">
        <StatCard
          title="Account Status"
          value="Active"
          icon={ShieldCheck}
        />
        <StatCard title="Last Login" value="2 hours ago" icon={Clock} />
        <StatCard title="Sessions" value="3 Active" icon={Activity} />
        <StatCard title="Profile" value="Completed" icon={User} />
      </div>

      {/* Activity Section */}
      <div className="grid md:grid-cols-2 gap-6 mt-10">
        <Card className="rounded-2xl">
          <CardHeader>
            <CardTitle>Recent Activity</CardTitle>
          </CardHeader>
          <CardContent className="space-y-3 text-slate-600 dark:text-slate-400">
            <p>• Logged in from Chrome (Windows)</p>
            <p>• Password changed successfully</p>
            <p>• Enabled two-factor authentication</p>
          </CardContent>
        </Card>

        <Card className="rounded-2xl">
          <CardHeader>
            <CardTitle>Security Tips</CardTitle>
          </CardHeader>
          <CardContent className="space-y-3 text-slate-600 dark:text-slate-400">
            <p>✔ Use a strong, unique password</p>
            <p>✔ Enable 2FA for extra protection</p>
            <p>✔ Review active sessions regularly</p>
          </CardContent>
        </Card>
      </div>
       <div className="text-center pt-10">
    <Button onClick={getUserData}  className="rounded-2xl px-8 text-lg">Get Current User</Button>
    <p>{user1?.name}</p>
  </div>
    </div>

  );
}

function StatCard({ title, value, icon: Icon }: { title: string; value: string; icon: React.ComponentType<{ className: string }> }) {
  return (
    <motion.div whileHover={{ scale: 1.03 }}>
      <Card className="rounded-2xl">
        <CardHeader className="flex flex-row items-center justify-between">
          <CardTitle className="text-sm font-medium text-slate-500">
            {title}
          </CardTitle>
          <Icon className="h-5 w-5 text-cyan-500" />
        </CardHeader>
        <CardContent>
          <p className="text-2xl font-bold">{value}</p>
        </CardContent>
      </Card>
    </motion.div>
    
  );

 
}