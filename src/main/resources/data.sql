INSERT INTO publishers (name, address, contact_details, created_date, edited_date)
VALUES ('Jan Publishman', 'Kerkstraat 12, Affligem ','jan.publishman@example.com',
        now(), now());

INSERT INTO genres (name, description, created_date, edited_date)
VALUES ('Death metal', 'Relaxing music(not)', now(), now());

INSERT INTO albums (title, release_year, publisher_id, genre_id, created_date, edited_date  )
VALUES ('The way of all flesh', 2008, 1, 1, now(), now());

INSERT INTO artists (name, biography, created_date, edited_date)
VALUES ('Gojira', 'French death metal group.',  now(), now());

INSERT INTO stock (condition, price, album_id, created_date, edited_date)
VALUES ('In stock', 12.45, 1,  now(), now());

INSERT INTO artist_albums (artist_id, album_id)
VALUES (1, 1);
