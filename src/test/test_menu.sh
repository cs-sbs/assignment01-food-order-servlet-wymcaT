#!/bin/bash
echo "Testing Menu List..."
curl -s "http://localhost:8080/menu" | grep "Fried Rice" > /dev/null
if [ $? -eq 0 ]; then
    echo "Menu List PASS"
else
    echo "Menu List FAIL"
fi

echo "Testing Menu Search..."
curl -s "http://localhost:8080/menu?name=Burger" | grep "Burger" > /dev/null
if [ $? -eq 0 ]; then
    echo "Menu Search PASS"
else
    echo "Menu Search FAIL"
fi
