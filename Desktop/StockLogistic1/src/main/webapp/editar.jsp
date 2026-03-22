<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.inventario.model.Producto" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Producto</title>
    <style>
        body  { font-family: Arial, sans-serif; margin: 30px; background: #f4f4f4; }
        h1    { color: #333; }
        .form-container { background: white; padding: 25px; border-radius: 8px; max-width: 500px; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input { width: 100%; padding: 8px; margin-top: 4px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        .btn-submit { background: #2196F3; color: white; padding: 10px 20px; border: none; border-radius: 4px; margin-top: 15px; cursor: pointer; }
        .btn-back   { color: #2196F3; display: inline-block; margin-top: 10px; }
    </style>
</head>
<body>

<h1>✏ Editar Producto</h1>

<%
    Producto p = (Producto) request.getAttribute("producto");
%>

<div class="form-container">
    <form action="productos" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="id"     value="<%= p.getId() %>">

        <label>Nombre:</label>
        <input type="text" name="nombre" value="<%= p.getNombre() %>" required>

        <label>Categoría:</label>
        <input type="text" name="categoria" value="<%= p.getCategoria() %>" required>

        <label>Precio:</label>
        <input type="number" name="precio" step="0.01" value="<%= p.getPrecio() %>" required>

        <label>Cantidad:</label>
        <input type="number" name="cantidad" value="<%= p.getCantidad() %>" required>

        <label>Stock Mínimo:</label>
        <input type="number" name="stockMinimo" value="<%= p.getStockMinimo() %>" required>

        <label>Fecha de Registro:</label>
        <input type="date" name="fechaRegistro" value="<%= p.getFechaRegistro() %>" required>

        <label>Usuario Responsable:</label>
        <input type="text" name="usuarioResponsable" value="<%= p.getUsuarioResponsable() %>" required>

        <button type="submit" class="btn-submit">Actualizar Producto</button>
    </form>
    <a href="productos" class="btn-back">← Volver a la lista</a>
</div>

</body>
</html>