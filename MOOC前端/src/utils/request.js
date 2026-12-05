// request.js
import axios from 'axios';

// 创建 axios 实例
const service = axios.create({
    baseURL: "http://localhost:8081/api", // API 基础地址
    timeout: 500000, // 请求超时时间
});

// 请求拦截器
service.interceptors.request.use(
    config => {
        // 在这里可以添加一些请求前的处理逻辑，例如添加 Token 到请求头
        // config.headers['Authorization'] = 'Bearer ' + getToken();
        const user = localStorage.getItem("user");
        if(user){
            config.headers['token'] = JSON.parse(user).token;
        }

        return config;
    },
    error => {
        // 请求错误的处理逻辑
        //console.error('Request Error:', error);
        return Promise.reject(error);
    }
);

service.interceptors.response.use(
    response => {
        // 如果是 blob（文件下载），直接返回原始 response，不要处理
        if (response.config.responseType === 'blob') {
            return response;
        }

        // 否则按原逻辑处理
        let res = response.data;
        if (typeof res === 'string') {
            try {
                res = res ? JSON.parse(res) : res;
            } catch (e) {
                // 字符串不是 JSON 格式就跳过解析
            }
        }
        return res;
    },
    error => {
        console.error('Response Error:', error);
        return Promise.reject(error);
    }
);

export default service;
