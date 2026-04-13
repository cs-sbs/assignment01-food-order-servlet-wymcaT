#!/bin/bash
echo "Testing Order Detail..."
curl -s "http://localhost:8080/order/1001" | grep "Alice" > /dev/null
if [ $? -eq 0 ]; then
    echo "Order Detail PASS"
else
    echo "Order Detail FAIL"
fi
