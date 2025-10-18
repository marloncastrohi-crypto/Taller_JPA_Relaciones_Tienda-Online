INSERT INTO categorias (id, nombre) VALUES (1, 'Backend');
INSERT INTO categorias (id, nombre) VALUES (2, 'Frontend');

INSERT INTO productos (id, nombre, precio, stock) VALUES (1, 'Spring Boot Course', 100.00, 10);
INSERT INTO productos (id, nombre, precio, stock) VALUES (2, 'React Course', 80.00, 5);

INSERT INTO producto_categoria (producto_id, categoria_id) VALUES (1,1);
INSERT INTO producto_categoria (producto_id, categoria_id) VALUES (2,2);

-- create a sample client to test pedidos
INSERT INTO clientes (id, nombre, email) VALUES (1, 'Cliente Demo', 'cliente@demo.com');
