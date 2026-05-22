FROM node:25-alpine3.22

WORKDIR /front

COPY mymovies-front/dist ./dist

EXPOSE 3000

ENTRYPOINT ["npx", "serve", "-s", "dist", "-l", "3000"]