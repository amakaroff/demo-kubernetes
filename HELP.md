# Getting Started

1. Кубер лучше запускать поверх движка докера через `minikub start --driver=docker`
2. Для упрощения взаимодействия с образами их можно напрямую грузить в кубер 
без поднятия хаба для образов `minikub image load <your-application:latest>`
3. Снаружи можно пробить доступ до вашего приложения в кубере через `minikube service <service-name> `

Зависимости нужно подключать через dependencies в helm. Сейчас там есть postgresql и kafka, но для них нужно
пробросить образа внутрь миникуба  
`minikube image load postgres:17.4`  
`minikube image load bitnamilegacy/kafka:4.0.0-debian-12-r10`
Образ для вашего приложения грузится аналогично  
Перед запуском нужно так-же загрузить чарты для постегреса и кафки через `helm dependency update`  
Приложение запустится не с первого раза, так как постгресу и кафки нужно время чтобы подняться



