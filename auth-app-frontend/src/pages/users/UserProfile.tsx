import React, { useEffect, useRef, useState } from "react";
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
import { Avatar, AvatarFallback, AvatarImage } from "@/components/ui/avatar";
import { Badge } from "@/components/ui/badge";
import { motion } from "framer-motion";
import { Mail, ShieldCheck, Pencil, Save, X } from "lucide-react";
import toast from "react-hot-toast";
import useAuth from "@/auth/Store";
import { getCurrentUser } from "@/services/AuthService";
import type  UserT  from "@/models/User";

// User type as provided
export interface User {
  id: string;
  email: string;
  name?: string;
  enabled: boolean;
  image?: string;
  updatedAt?: string;
  createdAt?: string;
  provider: string;
}


export default function UserProfile() {
  const authUser=useAuth((state)=>state.user);
  const[user,setUser]=useState<UserT | null>(null);
  const [editMode, setEditMode] = useState(false);
  const toastShown = useRef(false);
  const [form, setForm] = useState({
    name:"",
    email:"",
  });
 useEffect(() => {
  if (user) {
    setForm({
      name: user.name ?? "",
      email: user.email ?? "",
    });
  }
}, [user]);

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSave = () => {
  if (!user) return;

setUser({
  ...user,
  name: form.name,
  email: form.email,
});

    setEditMode(false);
  };
 useEffect(() => {
  const loadProfile = async () => {
    try {
      const profile = await getCurrentUser(authUser?.email);
      setUser(profile);
    } catch (err: any) {
  if (!toastShown.current) {
    toast.error("User profile not found");
    toastShown.current = true;
  }
}
  };

  if (authUser?.email) {
    loadProfile();
  }
}, [authUser]);

  
   

  return (
    <div className="min-h-screen bg-linear-to-br from-white via-slate-100 to-white dark:from-black dark:via-slate-900 dark:to-black px-4 pt-28 pb-20">
      <motion.div
        initial={{ opacity: 0, y: 30 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6 }}
        className="max-w-3xl mx-auto"
      >
       <form action="">
         <Card className="rounded-3xl bg-white/80 dark:bg-slate-900/70 backdrop-blur border-slate-200 dark:border-slate-800 shadow-xl">
          <CardHeader className="flex flex-col md:flex-row md:items-center md:justify-between gap-6">
            <div className="flex items-center gap-5">
              <Avatar className="h-20 w-20 ring-2 ring-cyan-500">
                <AvatarImage src={user?.image} />
                <AvatarFallback>{user?.name?.[0] || "U"}</AvatarFallback>
              </Avatar>
              <div>
                <CardTitle className="text-2xl">{user?.name || "Unnamed User"}</CardTitle>
                <CardDescription className="flex items-center gap-2">
                  <Mail className="h-4 w-4" /> {user?.email}
                </CardDescription>
                <div className="mt-2 flex gap-2">
                  <Badge variant={user?.enabled ? "default" : "destructive"}>
                    {user?.enabled ? "Active" : "Disabled"}
                  </Badge>
                  <Badge variant="outline">{user?.provider}</Badge>
                </div>
              </div>
            </div>

            {!editMode ? (
              <Button onClick={() => setEditMode(true)} className="rounded-xl gap-2">
                <Pencil className="h-4 w-4" /> Edit Profile
              </Button>
            ) : (
              <div className="flex gap-2">
                <Button onClick={handleSave} className="rounded-xl gap-2">
                  <Save className="h-4 w-4" /> Save
                </Button>
                <Button
                  variant="outline"
                  onClick={() => setEditMode(false)}
                  className="rounded-xl gap-2"
                >
                  <X className="h-4 w-4" /> Cancel
                </Button>
              </div>
            )}
          </CardHeader>

          <CardContent className="space-y-8">
            {/* View Mode */}
            {!editMode && (
              <div className="grid md:grid-cols-2 gap-6">
                <InfoItem label="User ID" value={user?.id || "-" } />
                <InfoItem label="Provider" value={user?.provider || "-"} />
                <InfoItem label="Created At" value={user?.createdAt || "—"} />
                <InfoItem label="Last Updated" value={user?.updatedAt || "—"} />
              </div>
            )}

            {/* Edit Mode */}
            {editMode && (
              <div className="grid md:grid-cols-2 gap-6">
                <div className="space-y-2">
                  <Label>Name</Label>
                  <Input
                    name="name"
                    value={form.name}
                    onChange={handleChange}
                    className="rounded-xl"
                  />
                </div>
                <div className="space-y-2">
                  <Label>Email</Label>
                  <Input
                    name="email"
                    value={form.email}
                    onChange={handleChange}
                    className="rounded-xl"
                  />
                </div>
              </div>
            )}

            {/* Security Section */}
            <div className="border-t border-slate-200 dark:border-slate-800 pt-6">
              <h3 className="font-semibold mb-4 flex items-center gap-2">
                <ShieldCheck className="h-5 w-5 text-cyan-500" /> Security
              </h3>
              <div className="flex flex-col sm:flex-row gap-4">
                <Button variant="outline" className="rounded-xl">
                  Change Password
                </Button>
                <Button variant="outline" className="rounded-xl">
                  Enable 2FA
                </Button>
              </div>
            </div>
          </CardContent>
        </Card>
       </form>
      </motion.div>
    </div>
  );
}

function InfoItem({ label, value }: { label: string; value: string }) {
  return (
    <div>
      <p className="text-sm text-slate-500">{label}</p>
      <p className="font-medium text-slate-900 dark:text-slate-100 break-all">
        {value}
      </p>
    </div>
  );
}
