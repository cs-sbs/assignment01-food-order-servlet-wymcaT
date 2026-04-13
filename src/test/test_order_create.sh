#!/bin/bash
echo "Testing Order Create..."
curl -s -X POST -d "customer=Alice" -d "food=Fried Rice" -d "quantity=2" http://localhost:8080/order | grep "Order Created: 1001" > /dev/null
if [ $? -eq 0 ]; then
    echo "Order Create PASS"
else
    echo "Order Create FAIL"
fi
