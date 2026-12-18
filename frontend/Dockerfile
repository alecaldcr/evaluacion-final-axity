FROM node:24-alpine AS build

WORKDIR /app

COPY package*.json ./

RUN npm ci

COPY . .

RUN npm run build

RUN mkdir -p /output \
    && for dir in dist/*/browser; do \
         if [ -d "$dir" ]; then cp -a "$dir"/. /output/; fi; \
       done \
    && if [ -z "$(ls -A /output)" ]; then \
         for dir in dist/*; do \
           if [ -d "$dir" ]; then cp -a "$dir"/. /output/; fi; \
         done; \
       fi

FROM nginx:alpine

COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /output /usr/share/nginx/html

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
