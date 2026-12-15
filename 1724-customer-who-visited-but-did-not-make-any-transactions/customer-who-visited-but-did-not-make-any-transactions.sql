# Write your MySQL query statement below
with Visit as(
    select v.customer_id , t.transaction_id
    from Visits as v
    left join Transactions  t
    on v.visit_id=t.visit_id
),
countr as( 
    select
        customer_id,
        sum( case when transaction_id  is null then 1 else 0 end) as count_no_trans
        from Visit
        group by customer_id
)
select * from countr
WHERE count_no_trans > 0
ORDER BY count_no_trans DESC;;