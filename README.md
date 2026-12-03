#Ferretería El Apreton 

## Requisitos
- JDK 25 y NetBeans
- MySQL 8 (usuario `root`, contraseña `mysql`; si usas otros, cámbialos en `src/apretonv1/DAOs/ConexionBDD.java`)

## 1. Crear la base de datos - Linux
El archivo `database/elapreton_db.sql` trae las tablas y los datos de ejemplo.

Desde la terminal, en la carpeta del proyecto:

```bash
mysql -u root -p < database/elapreton_db.sql
```

## Crear la base de datos - Windows

```C:\Users\
cd C:\Users\TuUsuario\Documents\ApretonV1
mysql -u root -p < database\elapreton_db.sql
'''

O en MySQL Workbench: **Server → Data Import → Import from Self-Contained File** y elige `database/elapreton_db.sql`.

## 2. Imágenes de los productos
Las fotos están en la carpeta `imagenes/`

## 3. Ejecutar
Abre el proyecto en NetBeans y presiona Run.
