# Database Module

## Query 1: Basic JOIN - Show All Content with Categories 
> Write a query that displays: content_id, title, and category_name for all shows

```
SELECT cont.content_id, cont.title, cat.category_name 
FROM CONTENT AS cont
INNER JOIN CATEGORY AS cat
ON cat.category_id = cont.category_id
ORDER BY content_id ASC;
```

![Image Not Found](screenshots/Query_1.png)

## Query 2: Top Performers - Sorted by Popularity
> Write a query that shows all content (title, rating, views) sorted by views in descending order (most viewed first).

> Business Context: This helps StreamFlix identify trending content for homepage recommendations.

```
SELECT C.title, C.rating, C.views_in_millions
FROM CONTENT C 
ORDER BY C.views_in_millions DESC;
```

![Image Not Found](screenshots/Query_2.png)

## Query 3: Category Analytics - Average Rating per Category
> Write a query that calculates the average rating for each category, showing category_name and average_rating.

> Business Context: This helps executives understand which content types perform best with audiences.

```
SELECT cat.category_name, AVG(cont.rating) AS average_rating
FROM content AS cont
JOIN category AS cat 
ON cont.category_id = cat.category_id
GROUP BY cat.category_name
ORDER BY average_rating DESC;
```

![Image Not Found](screenshots/Query_3.png)

## Query 4: High-Rated Content with Filters

> Find all content with a rating above 8.5 AND views greater than 100 million. Display title, rating, views, and category_name.

```
SELECT cont.title, cat.category_name, cont.rating, cont.views_in_millions
FROM content AS cont
JOIN category AS cat
ON cont.category_id = cat.category_id
WHERE cont.rating > 8.5 AND cont.views_in_millions > 100; 
```

![Image Not Found](screenshots/Query_4.png)

## Query 5: Index Demonstration

### 1. Run EXPLAIN ANALYZE on your Query 1 to see query execution time

```
EXPLAIN ANALYZE 
SELECT cont.content_id, cont.title, cat.category_name 
FROM CONTENT AS cont
INNER JOIN CATEGORY AS cat
ON cat.category_id = cont.category_id
ORDER BY content_id ASC;
```

#### Upon running, I observed that the runtime (in the bottom of the screenshot in the box) was **0.126s**. 

![Image Not Found](screenshots/Query_5.png)

### 2. Create an index: CREATE INDEX idx_category_id ON content(category_id);

```
CREATE INDEX idx_category_id ON content(category_id);
```

![Image Not Found](screenshots/Query_6.png)


### 3. Run EXPLAIN ANALYZE again and compare the execution time

```
EXPLAIN ANALYZE 
SELECT cont.content_id, cont.title, cat.category_name 
FROM CONTENT AS cont
INNER JOIN CATEGORY AS cat
ON cat.category_id = cont.category_id
ORDER BY content_id ASC;
```

#### Upon running, I observed that the runtime (in the bottom of the screenshot in the box) was **0.111s**. 

![Image Not Found](screenshots/Query_7.png)

### Write 2-3 sentences explaining: Why did the index improve (or not improve) performance?

#### The index slightly improved performance by allowing faster access to rows using category_id instead of scanning the entire content table. Because the dataset is relatively small, the improvement is minor, but the query planner was still able to reduce lookup cost during the join. Indexes provide greater performance gains as the table grows larger and filtering becomes more selective.

---

### Why #1: Why do we use Foreign Keys?

#### Foreign keys make sure that data integrity is maintained by preventing invalid relationships in the database. If a record with category_id = 999 is created, and if that category doesn't exist, then the database will reject this. 

### Why #2: Why is ACID important for this database?

#### ACID properties make sure that data remains correct under heavy usage. If 1000 users started to watch the "Stranger Adventures" at the same time, then ACID makes sure that every view is counted. It doesn't lose any data due to race conditions from consistent usage. 
#### Atomicity - Makes a transaction all of nothing
#### Consistency - Makes sure that two transactions can execute correctly at the same time
#### Isolation - Makes sure that users cannot overwrite other user's data
#### Durability - Once a transaction is complete, it's changes persist even if the system has issues

### Why #3: Why would we create an index on category_id?

#### Indexes are used to allow the database to find data quickly without looking at all the records. When searching data based on certain values, instead of perusing the whole database and every record, indexing allows the database to search FOR that specific value, which reduces query time and improves performance
