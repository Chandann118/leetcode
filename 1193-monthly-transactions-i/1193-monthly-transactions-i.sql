# Write your MySQL query statement below
Select DATE_FORMAT( trans_date , '%Y-%m') AS month,
country,
COUNT(*) as trans_count,
Sum(state = 'approved') as approved_count,
Sum(amount) as trans_total_amount,
SUM(CASE WHEN state ='approved' then amount else 0 END) as approved_total_amount
from Transactions group by month , country ;