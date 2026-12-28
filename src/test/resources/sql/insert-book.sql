INSERT INTO categories (id, name, description, is_deleted)
VALUES (9001, 'Test Fantasy', 'Test category', false);

INSERT INTO books (id, title, author, isbn, price, description, cover_image, is_deleted)
VALUES (9001, 'Test Book', 'Test Author', '9789000000001', 19.99, 'Test description', NULL, false);

INSERT INTO books_categories (book_id, category_id)
VALUES (9001, 9001);
