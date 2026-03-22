<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.inventario.model.Producto" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>StockLogistic - Productos</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background: #f4f4f4; }
        h1   { color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background: #4CAF50; color: white; }
        tr:nth-child(even) { background: #f9f9f9; }
        .btn { padding: 6px 12px; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; }
        .btn-edit   { background: #2196F3; color: white; }
        .btn-delete { background: #f44336; color: white; }
        .btn-add    { background: #4CAF50; color: white; margin-bottom: 15px; display: inline-block; }
    </style>
</head>
<body>

<h1>📦 Gestión de Productos - StockLogistic</h1>

<a href="formulario.jsp" class="btn btn-add">+ Agregar Producto</a>

<table>
    <thead>
        <tr>
            <th>ID</th><th>Nombre</th><th>Categoría</th><th>Precio</th>
            <th>Cantidad</th><th>Stock Mín.</th><th>Fecha Registro</th>
            <th>Responsable</th><th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
            if (productos != null) {
                for (Producto p : productos) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNombre() %></td>
            <td><%= p.getCategoria() %></td>
            <td>$<%= p.getPrecio() %></td>
            <td><%= p.getCantidad() %></td>
            <td><%= p.getStockMinimo() %></td>
            <td><%= p.getFechaRegistro() %></td>
            <td><%= p.getUsuarioResponsable() %></td>
            <td>
                <a href="productos?accion=editar&id=<%= p.getId() %>" class="btn btn-edit">✏ Editar</a>
                <a href="productos?accion=eliminar&id=<%= p.getId() %>"
                   class="btn btn-delete"
                   onclick="return confirm('¿Eliminar este producto?')">🗑 Eliminar</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </tbody>
</table>

</body>
</html>