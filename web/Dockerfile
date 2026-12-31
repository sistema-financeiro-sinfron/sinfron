# Monta no processador de quem constrói. O resultado é igual em qualquer processador.
FROM --platform=$BUILDPLATFORM node:24-alpine AS montagem
WORKDIR /app
COPY package.json package-lock.json ./
RUN npm ci --ignore-scripts
COPY . .
RUN npm run build

# Este nginx roda com um usuário comum, sem poderes de administrador.
FROM nginxinc/nginx-unprivileged:stable-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=montagem /app/dist/web/browser /usr/share/nginx/html
EXPOSE 8080
