FROM node:20-alpine AS build
WORKDIR /app
COPY package.json vite.config.js ./
RUN npm i
COPY src ./src
COPY index.html ./
RUN npm run build
FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
EXPOSE 80
