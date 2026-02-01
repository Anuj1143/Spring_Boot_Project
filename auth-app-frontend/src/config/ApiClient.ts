import useAuth from "@/auth/Store";
import { refreshToken } from "@/services/AuthService";
import axios from "axios";
const apiClient = axios.create({
    baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:8081/api/v1",
    headers: {
        'Content-Type': "application/json",
    },
    withCredentials: true,
    timeout: 10000
});
//every request:before every request
apiClient.interceptors.request.use((config) => {
    const accessToken = useAuth.getState().accessToken;
    if (accessToken) {
        config.headers.Authorization = `Bearer ${accessToken}`;
    }
    return config;
});
let isRefreshing = false;
let pending: any[] = [];

function queueRequest(cb: any) {
    pending.push(cb);
}
function resolveQueue(newToken: string) {
    pending.forEach((cb) => cb(newToken));
    pending = [];

}
//response interseptor
apiClient.interceptors.response.use(
    (response) => response,
    async(error) => {
        console.log(error);
         const original = error.config;
        if (
         original.url?.includes("/profile") &&
         error.response?.status === 404
        ) {
            // profile not found → not auth problem
             return Promise.reject(error);
        }

        const is401 = error.response?.status === 401;
       
        console.log(original);
        console.log("original retry", original._retry);
        if (original.url?.includes("/auth/refresh")) {
                 return Promise.reject(error);
            }
        if (!is401 || original._retry) {
            return Promise.reject(error);
        }
        original._retry=true;
        //we will try to refresh the token;
        if (isRefreshing) {
            console.log("already refreshing.....");
            return new Promise((resolve, reject) => {
                queueRequest((newToken: string) => {
                    if (!newToken) return reject();
                    original.headers.Authorization = `Bearer ${newToken}`;
                    resolve(apiClient(original));
                });
            });
        }
        //start refresh
        isRefreshing = true;
        try {
            console.log("start refreshing.....");
            const LoginResponse = await refreshToken();
            const newToken = LoginResponse.accessToken;
            if (!newToken) throw new Error("no access token recieved");
            useAuth.getState().changeLocalLoginData(LoginResponse.accessToken, LoginResponse.user, true);
            //
            resolveQueue(newToken);
            original.headers.Authorization = `Bearer ${newToken}`;
            return apiClient(original);
        } catch (error) {
            resolveQueue("null");
            useAuth.getState().logout();
            return Promise.reject(error);
        } finally {
            isRefreshing = false;
        }


    }

);
export default apiClient;