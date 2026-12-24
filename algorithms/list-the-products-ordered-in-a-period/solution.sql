# Write your MySQL query statement below
-- select s.product_name,sum(o.unit) as unit
-- from Products as p
-- join Orders as o
-- on p.product_id=o.product_id
-- where month(order_date)=2 and year(order_date)=2020
-- group by p.product_id,
-- having sum(o.unit)>=100;


select p.product_name, sum(o.unit) as unit
from Products as p
join Orders as o
on p.product_id = o.product_id
where month(o.order_date) = 2
and year(o.order_date) = 2020
group by p.product_id, p.product_name
having sum(o.unit) >= 100;