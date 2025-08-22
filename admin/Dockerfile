# 使用官方Node镜像构建
FROM node:20.19.3 AS build

# 定义构建参数
ARG VITE_APP_MD_PROJECT_URL

# # 设置环境变量
ENV VITE_APP_MD_PROJECT_URL=${VITE_APP_MD_PROJECT_URL}


WORKDIR /app

# 复制package.json和package-lock.json
COPY package*.json ./

# 安装依赖
RUN  npm install --registry https://registry.npmmirror.com/


# 复制源代码
COPY . .

# 构建静态文件
RUN npm run build:prod

# 使用nginx镜像运行静态文件
FROM nginx:stable

# 复制构建的静态文件到nginx目录
COPY --from=build /app/dist /usr/share/nginx/html

# 复制nginx配置文件
COPY nginx.conf /etc/nginx/conf.d/default.conf

RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
    && echo 'Asia/Shanghai' > /etc/timezone
    
# 暴露端口
EXPOSE 80

# 启动nginx
CMD ["nginx", "-g", "daemon off;"]