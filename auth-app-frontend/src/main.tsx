
import { createRoot } from 'react-dom/client'
import {BrowserRouter, Routes, Route} from "react-router"

import './index.css'
import App from './App.tsx'
import Login from './pages/Login.tsx'
import Signup from './pages/Signup.tsx'
import About from './pages/About.tsx'
import Services from './pages/Services.tsx'
import RootLayout from './pages/RootLayout.tsx'
import UserLayout from './pages/users/UserLayout.tsx'
import UserHome from './pages/users/UserHome.tsx'
import UserProfile from './pages/users/UserProfile.tsx'
import OAuthSuccess from './pages/OAuthSuccess.tsx'
import OAuthFailure from './pages/OAuthFailure.tsx'

createRoot(document.getElementById('root')!).render(
  <BrowserRouter>
  <Routes>
      <Route path="/" element={<RootLayout />}>
      <Route index element={<App />}></Route>
      <Route path="/login"element={<Login />}></Route>
      <Route path="/signup"element={<Signup />}></Route>
      <Route path="/about"element={<About />}></Route>
      <Route path="/services"element={<Services />}></Route>
      <Route path="/dashboard" element={<UserLayout />}>
        <Route index element={<UserHome />}></Route>
        <Route path="profile" element={<UserProfile />}></Route>
      </Route>
      <Route path="oauth/success" element={<OAuthSuccess />}></Route>
      <Route path="oauth/failure" element={<OAuthFailure />}></Route>
      </Route>
  </Routes>
  </BrowserRouter>
  ,
)
