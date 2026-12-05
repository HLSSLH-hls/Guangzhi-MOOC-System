@echo off
echo 正在启动 MOOC 后端服务...
java -jar mooc-backend.jar --spring.config.location=file:config/application.yml
pause