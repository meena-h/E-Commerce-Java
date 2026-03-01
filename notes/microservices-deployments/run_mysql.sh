#! /bin/sh

cd F:\\39\\flow_ecommerce\\deployments\\configfiles

kubectl apply -f 3_user_mysql.yaml

kubectl apply -f 5_product_mysql.yaml

kubectl apply -f 6_2_cart_mysql.yaml

kubectl apply -f 7_order_mysql.yaml

kubectl apply -f 9_0_payment_mysql.yaml

kubectl apply -f 9_2_favourite_mysql.yaml

kubectl apply -f 9_4_shipping_mysql.yaml
