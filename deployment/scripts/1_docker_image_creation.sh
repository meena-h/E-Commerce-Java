#! /bin/sh

cd D:\\41-java_fast_track\\41_workspace\\0-user-service
mvn clean install
docker build -t javaexpress/user-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\1-product-service
mvn clean install
docker build -t javaexpress/product-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\2-cart-service
mvn clean install
docker build -t javaexpress/cart-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\3-order-service
mvn clean install
docker build -t javaexpress/order-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\4-payment-service
mvn clean install
docker build -t javaexpress/payment-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\5-shipping-service
mvn clean install
docker build -t javaexpress/shipping-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\6-favourite-service
mvn clean install
docker build -t javaexpress/favourite-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\eureka-server
mvn clean install
docker build -t javaexpress/eureka-ms:41.0.monitoring .

cd D:\\41-java_fast_track\\41_workspace\\apigateway-service
mvn clean install
docker build -t javaexpress/apigateway-ms:41.0.monitoring .



