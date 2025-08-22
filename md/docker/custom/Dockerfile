# # 第一阶段：构建阶段
# FROM node:20.19.2 AS build
# WORKDIR /app

# # 1. 复制包管理文件
# COPY package*.json ./
# COPY package-lock.json ./

# # 2. 安装依赖（跳过postinstall脚本）
# RUN npm install --omit=dev --ignore-scripts --registry https://registry.npmmirror.com/

# # 3. 复制项目文件并构建
# COPY . .
# RUN npm run build:h5-netlify:only

# # 第二阶段：运行阶段
# FROM nginx:stable
# RUN rm -rf /usr/share/nginx/html/*
# COPY --from=build /app/dist /usr/share/nginx/html
# COPY docker/custom/nginx.conf /etc/nginx/conf.d/default.conf
# EXPOSE 80
# CMD ["nginx", "-g", "daemon off;"]


# 直接使用 Nginx 作为基础镜像
FROM nginx:stable

# 删除默认页面
RUN rm -rf /usr/share/nginx/html/*

# 从宿主机复制已构建的 dist 目录
COPY dist /usr/share/nginx/html

# 复制自定义 Nginx 配置
COPY docker/custom/nginx.conf /etc/nginx/conf.d/default.conf

# 暴露端口
EXPOSE 80

# 启动 Nginx
CMD ["nginx", "-g", "daemon off;"]