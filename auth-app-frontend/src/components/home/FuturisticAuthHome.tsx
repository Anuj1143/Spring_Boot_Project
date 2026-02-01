
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { ShieldCheck, KeyRound, Lock, Zap, Sun, Moon } from "lucide-react";
import { motion } from "framer-motion";
import { useTheme } from "next-themes";

export default function FuturisticAuthHome() {
  const { theme, setTheme } = useTheme();

  return (
    <div className="min-h-screen bg-linear-to-br from-white via-slate-100 to-white dark:from-black dark:via-slate-900 dark:to-black text-slate-900 dark:text-white transition-colors">
      {/* Theme Toggle */}
      <div className="fixed top-6 right-6 z-50">
        <Button
          variant="outline"
          size="icon"
          className="rounded-full"
          onClick={() => setTheme(theme === "dark" ? "light" : "dark")}
        >
          {theme === "dark" ? <Sun /> : <Moon />}
        </Button>
      </div>

      {/* Hero Section */}
      <section className="relative flex flex-col items-center justify-center text-center px-6 py-32">
        <motion.h1
          initial={{ opacity: 0, y: 40 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.8 }}
          className="text-5xl md:text-7xl font-bold bg-clip-text text-transparent bg-linear-to-r from-cyan-500 to-purple-600"
        >
          Secure Authentication
          <br />
          Reimagined
        </motion.h1>
        <p className="mt-6 max-w-2xl text-lg text-slate-600 dark:text-slate-300">
          A futuristic authentication platform with enterprise-grade security,
          seamless user experience, and modern identity management.
        </p>
        <div className="mt-10 flex gap-4">
          <Button size="lg" className="rounded-2xl">Get Started</Button>
          <Button size="lg" variant="outline" className="rounded-2xl">
            View Docs
          </Button>
        </div>
      </section>

      {/* Features Section */}
      <section className="px-6 py-24 max-w-7xl mx-auto">
        <h2 className="text-4xl font-semibold text-center mb-16">
          Powerful Features
        </h2>
        <div className="grid md:grid-cols-4 gap-8">
          {features.map((feature, i) => (
            <motion.div
              key={i}
              whileHover={{ scale: 1.05 }}
              transition={{ type: "spring" }}
            >
              <Card className="bg-white/70 dark:bg-slate-900/60 border-slate-200 dark:border-slate-800 rounded-2xl backdrop-blur">
                <CardHeader>
                  <feature.icon className="h-10 w-10 text-cyan-500" />
                  <CardTitle className="mt-4">
                    {feature.title}
                  </CardTitle>
                </CardHeader>
                <CardContent className="text-slate-600 dark:text-slate-400">
                  {feature.desc}
                </CardContent>
              </Card>
            </motion.div>
          ))}
        </div>
      </section>

      {/* How It Works */}
      <section className="bg-slate-100 dark:bg-slate-950 px-6 py-24">
        <div className="max-w-5xl mx-auto text-center">
          <h2 className="text-4xl font-semibold mb-12">How It Works</h2>
          <div className="grid md:grid-cols-3 gap-10">
            {steps.map((step, i) => (
              <Card
                key={i}
                className="bg-white/80 dark:bg-slate-900/70 border-slate-200 dark:border-slate-800 rounded-2xl"
              >
                <CardHeader>
                  <CardTitle className="text-cyan-500">Step {i + 1}</CardTitle>
                </CardHeader>
                <CardContent>
                  <h3 className="font-semibold mb-2">{step.title}</h3>
                  <p className="text-slate-600 dark:text-slate-400">{step.desc}</p>
                </CardContent>
              </Card>
            ))}
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="px-6 py-32 text-center">
        <motion.div
          initial={{ opacity: 0, scale: 0.9 }}
          whileInView={{ opacity: 1, scale: 1 }}
          transition={{ duration: 0.6 }}
          className="max-w-4xl mx-auto"
        >
          <h2 className="text-4xl md:text-5xl font-bold">
            Ready to Secure Your App?
          </h2>
          <p className="mt-6 text-lg text-slate-600 dark:text-slate-300">
            Integrate modern authentication in minutes and protect your users
            with cutting-edge security.
          </p>
          <Button size="lg" className="mt-10 rounded-2xl px-10">
            Start Building Now
          </Button>
        </motion.div>
      </section>

      {/* Footer */}
      <footer className="border-t border-slate-200 dark:border-slate-800 px-6 py-10 text-center text-slate-500">
        © {new Date().getFullYear()} AuthX. All rights reserved.
      </footer>
    </div>
  );
}

const features = [
  {
    title: "JWT & OAuth2",
    desc: "Industry standard authentication with secure token handling.",
    icon: KeyRound,
  },
  {
    title: "Multi-Factor Auth",
    desc: "Extra protection using OTP, email, or authenticator apps.",
    icon: ShieldCheck,
  },
  {
    title: "Encrypted Storage",
    desc: "Passwords and secrets secured with strong encryption.",
    icon: Lock,
  },
  {
    title: "High Performance",
    desc: "Optimized for speed and scalability with modern architecture.",
    icon: Zap,
  },
];

const steps = [
  {
    title: "Register & Configure",
    desc: "Create your app and configure authentication providers.",
  },
  {
    title: "Integrate SDK",
    desc: "Plug our SDK into your frontend or backend easily.",
  },
  {
    title: "Authenticate Users",
    desc: "Securely sign up, log in, and manage sessions.",
  },
];
