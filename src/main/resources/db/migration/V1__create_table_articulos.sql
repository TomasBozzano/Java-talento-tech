create table categorias (
    id serial primary key,
    nombre varchar(255) not null
);

create table articulos (
    id serial primary key,
    nombre varchar(255) not null,
    descripcion text,
    precio decimal(10, 2) not null,
    stock int not null,
    categoria_id int references categorias(id)
);