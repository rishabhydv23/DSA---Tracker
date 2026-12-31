SELECT customer_id
FROM Customer
GROUP BY customer_id
HAVING COUNT(DISTINCT product_key) = (
    SELECT COUNT(*)
    FROM Product
)
-- Ab dono counts compare honge.
-- Left side = Customer ne kitne unique products purchase kiye.
-- Right side = Company ke paas total kitne products hain.