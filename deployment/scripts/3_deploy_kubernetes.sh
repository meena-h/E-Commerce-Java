#! /bin/sh

cd D:\\41-java_fast_track\\41_workspace\\deployment\\microservices_deployments

echo "Waiting for Zipkin to be fully deployed..."
kubectl apply -f 1_zipkin.yml

sleep 60
echo "Waiting for Eureka Server to be fully deployed..."
kubectl apply -f 2_eurekaserver.yml

sleep 60

echo "Remaning started all deployments"
kubectl apply -f 4_user_deployment.yaml

kubectl apply -f 6_1_product_deployment.yaml

kubectl apply -f 6_3_cart_deployment.yaml

kubectl apply -f 8_order_deployment.yaml

kubectl apply -f 9_1_payment_deployment.yaml

kubectl apply -f 9_3_favourite_deployment.yaml

kubectl apply -f 9_5_shipping_deployment.yaml

kubectl apply -f 9_8_apigateway_deployment.yaml

cd D:\\41-java_fast_track\\41_workspace\\deployment\\monitoring


kubectl apply -f 1_prometheus_configmap.yml

kubectl apply -f 2_prometheus-deployment.yml

kubectl apply -f 3_grafana-deployment.yml

