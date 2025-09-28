
CREATE TABLE categoria(
  id_categoria int NOT NULL AUTO_INCREMENT,
  nombre varchar(100) DEFAULT NULL,
  PRIMARY KEY (id_categoria)
);

INSERT INTO categoria(nombre) VALUES ('celular');

CREATE TABLE estado (
  id_estado int NOT NULL AUTO_INCREMENT,
  estado int NOT NULL,
  PRIMARY KEY (id_estado)
);

INSERT INTO estado VALUES (1,1),(2,0);

CREATE TABLE marca (
  id_marca int NOT NULL AUTO_INCREMENT,
  nombre varchar(100) NOT NULL,
  PRIMARY KEY (id_marca)
);

INSERT INTO marca VALUES (1,'asus'),(2,'xiaomi'),(3,'motorola');


CREATE TABLE uso (
  id_uso int NOT NULL AUTO_INCREMENT,
  nombre varchar(100) NOT NULL,
  PRIMARY KEY (id_uso)
);

INSERT INTO uso VALUES (1,'gamer'),(2,'oficina');

CREATE TABLE productos (
  id_producto int NOT NULL AUTO_INCREMENT,
  Nombre_producto varchar(250) NOT NULL,
  id_categoria int NOT NULL,
  id_marca int NOT NULL,
  id_uso int NOT NULL,
  Precio_inicial double NOT NULL,
  Precio_venta double NOT NULL,
  Descuento double NOT NULL,
  rutaImagen text,
  Descripcion text NOT NULL,
  Especificaciones text NOT NULL,
  Stock int NOT NULL,
  id_estado int NOT NULL,
  PRIMARY KEY (id_producto),
  KEY id_categoria (id_categoria),
  KEY id_marca (id_marca),
  KEY id_uso (id_uso),
  KEY id_estado (id_estado),
  CONSTRAINT productos_ibfk_1 FOREIGN KEY (id_categoria) REFERENCES categoria (id_categoria),
  CONSTRAINT productos_ibfk_2 FOREIGN KEY (id_marca) REFERENCES marca (id_marca),
  CONSTRAINT productos_ibfk_3 FOREIGN KEY (id_uso) REFERENCES uso (id_uso),
  CONSTRAINT productos_ibfk_4 FOREIGN KEY (id_estado) REFERENCES estado (id_estado)
);

INSERT INTO productos VALUES (1,'pocox3pro',1,1,1,200,190,5,'images/productos/pocox3pro.png','Se denomina computadora portátil, computador portátil u ordenador portátil, a veces simplemente portátil, a un determinado dispositivo informático que se puede mover o transportar con relativa facilidad. Los ordenadores portátiles son capaces de realizar todas las tareas que realizan las computadoras de escritorio.','La primera computadora portátil fue la Osborne 1 desarrollada en 1981. Demostró sus grandes beneficios para el trabajo de científicos, militares, empresarios, y otros profesionales, que vieron la ventaja de poder llevar con ellos su computadora con toda la información que necesitaban de un lugar a otro.\r\n\r\nLa Osborne 1 salió al mercado comercial en abril de 1981. Tuvo éxito para los comercio mayorista con el formato actual, aunque entonces eran sumamente limitadas, incluso para la tecnología de la época.',20,1),(2,'laptop',1,1,1,1500,1350,10,'images/productos/laptop.png','adasdas','asdasdasdasd',30,1);


CREATE TABLE detalle_venta (
  id_detalleventa int NOT NULL,
  id_producto int NOT NULL,
  cantidad int NOT NULL,
  precio_inicial double NOT NULL,
  precio_final int NOT NULL,
  PRIMARY KEY (id_detalleventa),
  KEY productos (id_producto),
  CONSTRAINT productos FOREIGN KEY (id_producto) REFERENCES productos (id_producto)
);

CREATE TABLE roles (
  id_rol int NOT NULL AUTO_INCREMENT,
  rol varchar(50) NOT NULL,
  PRIMARY KEY (id_rol)
);

INSERT INTO roles VALUES (1,'admin'),(2,'user');


CREATE TABLE usuarios (
  id_usuario int NOT NULL AUTO_INCREMENT,
  nombre varchar(50) NOT NULL,
  apellido varchar(50) NOT NULL,
  dni varchar(20) NOT NULL,
  correo varchar(255) NOT NULL,
  password varchar(512) NOT NULL,
  id_rol int NOT NULL,
  celular varchar(20) DEFAULT NULL,
  PRIMARY KEY (id_usuario),
  KEY id_rol (id_rol),
  CONSTRAINT usuarios_ibfk_1 FOREIGN KEY (id_rol) REFERENCES roles (id_rol)
);


INSERT INTO usuarios VALUES (1,'Jorge','Sanchez','72671825','jascmen@gmail.com','$2a$10$EAsfkuUq3UfXuiEpFBIj6eptQVj4GUKBzttMC.1Jfl5zD5hmqO6ZS',1,'941768950'),(9,'Luis','Montano','12345678','teamga94@gmail.com','$2a$10$bQF5gDz2FDAMdTA1kpMAM.0m9KefIYvph.p67ote9KnTmYZd.269C',2,'123456789');

CREATE TABLE venta (
  id_venta int NOT NULL,
  id_usuario int NOT NULL,
  fecha datetime DEFAULT NULL,
  monto_inicial double DEFAULT NULL,
  monto_final double DEFAULT NULL,
  monto_igv double DEFAULT NULL,
  id_detalleventa int NOT NULL,
  dni_cliente int DEFAULT NULL,
  PRIMARY KEY (id_venta),
  KEY detalle_venta (id_detalleventa),
  KEY documento (id_usuario),
  CONSTRAINT detalle_venta FOREIGN KEY (id_detalleventa) REFERENCES detalle_venta (id_detalleventa),
  CONSTRAINT documento FOREIGN KEY (id_usuario) REFERENCES usuarios (id_usuario)
);