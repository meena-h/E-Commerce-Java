#! /bin/sh

cd F:\\40\\git_test\\40_real_time_project\\deployment\\deployment-2

kubectl apply -f 3_user_mysql.yaml

kubectl apply -f 5_product_mysql.yaml

kubectl apply -f 6_2_cart_mysql.yaml

kubectl apply -f 7_order_mysql.yaml

kubectl apply -f 9_0_payment_mysql.yaml

kubectl apply -f 9_2_favourite_mysql.yaml

kubectl apply -f 9_4_shipping_mysql.yaml
