#! /bin/sh

cd F:\\40\\git_test\\40_real_time_project\\0-user-service
mvn clean install
docker build -t javaexpress/user-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\1-product-service
mvn clean install
docker build -t javaexpress/product-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\2-cart-service
mvn clean install
docker build -t javaexpress/cart-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\3-order-service
mvn clean install
docker build -t javaexpress/order-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\4-payment-service
mvn clean install
docker build -t javaexpress/payment-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\5-shipping-service
mvn clean install
docker build -t javaexpress/shipping-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\6-favourite-service
mvn clean install
docker build -t javaexpress/favourite-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\7-eureka-server
mvn clean install
docker build -t javaexpress/eureka-ms:2.0.0 .

cd F:\\40\\git_test\\40_real_time_project\\8-apigateway-service
mvn clean install
docker build -t javaexpress/apigateway-ms:2.0.0 .



