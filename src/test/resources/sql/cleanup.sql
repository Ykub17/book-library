DELETE FROM books_categories
WHERE category_id = 9001 OR book_id = 9001;

DELETE FROM books
WHERE id = 9001
   OR isbn IN (
               '9789000000002',
               '9789000000003',
               '9789000000004'
    );

DELETE FROM categories
WHERE id IN (9001, 9002);

