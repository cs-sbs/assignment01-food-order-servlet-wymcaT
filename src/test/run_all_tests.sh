#!/bin/bash
echo "Running all tests..."

bash src/test/test_menu.sh
bash src/test/test_order_create.sh
bash src/test/test_order_detail.sh

echo "All tests finished."
