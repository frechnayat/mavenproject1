<!DOCTYPE html>
<html>
<head>
    <title>Registro de Productos</title>
</head>
<body>

<h2>Registrar Producto</h2>

<form action="ProductoServlet" method="post">

    Nombre:
    <input type="text" name="nombre" required>

    <br><br>

    Precio:
    <input type="number" step="0.01" name="precio" required>

    <br><br>

    Stock:
    <input type="number" name="stock" required>

    <br><br>

    <input type="submit" value="Guardar">

</form>

<br>

<a href="ProductoServlet">Ver Productos</a>

</body>
</html>