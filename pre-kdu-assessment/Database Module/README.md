# Database Module [Assessment]

## Category DB

![Image Not Found](screenshots/image1.png)

## Content DB

![Image Not Found](screenshots/image2.png)

## Request 1

```
SELECT c.title, cat.category_name
FROM content AS c
INNER JOIN category AS cat
ON c.category_id = cat.category_id
WHERE c.category_id = 3 AND c.rating >= 8.0;
```

![Image Not Found](screenshots/image3.png)

## Request 2

```
SELECT title, (rating + views_in_millions) AS success_score
FROM content
WHERE (rating + views_in_millions) > 100;
```


![Image Not Found](screenshots/image4.png)