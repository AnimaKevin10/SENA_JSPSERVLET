<%-- 
    Document   : index
    Created on : 9/01/2026, 2:57:23 p. m.
    Author     : AnimaKevin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro Ingrediente</title>
    <link rel="stylesheet" 
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>

<div class="container mt-4">
    <h2>Registro de Ingrediente</h2>

    <form action="IngredienteServlet" method="post">

        <div class="form-group">
            <label>Nombre del ingrediente</label>
            <input type="text" name="nombre" class="form-control" required>
        </div>

        <div class="form-group">
            <label>Unidad de medida</label>
            <input type="text" name="unidad" class="form-control">
        </div>

        <div class="form-group">
            <label>Costo</label>
            <input type="number" name="costo" class="form-control" step="0.01">
        </div>

        <button type="submit" class="btn btn-primary">
            Registrar
        </button>

    </form>
</div>

</body>
</html>
