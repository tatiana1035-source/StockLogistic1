/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.inventario.controller;

import com.inventario.model.Producto;
import com.inventario.service.ProductoService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author TATIANA
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {
    
    private ProductoService productoService;
    
    @Override
    public void init(){
        productoService = new ProductoService();
    }
    
    // GET: listar todos ocargar formulario de edicion
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException{
    
        String accion = request.getParameter("accion");
    
    if ("editar".equals(accion)){
        int id = Integer.parseInt(request.getParameter("id"));
        Producto producto = productoService.obtenerPorId(id);
        request.setAttribute("producto", producto);
        request.getRequestDispatcher("/editar.jsp").forward(request,response);
      
    }else if ("eliminar".equals(accion)){
        int id = Integer.parseInt(request.getParameter("id"));
        productoService.eliminarProducto(id);
        response.sendRedirect("productos");
                
    }else {
    List<Producto> lista = productoService.obtenerTodos(); 
    request.setAttribute("productos", lista);
    request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
    
    // POST: agregar o actualizar prodcuto
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        
        String nombre            = request.getParameter("nombre");
        String categoria         = request.getParameter("categoria");
        double precio            = Double.parseDouble(request.getParameter("precio"));
        int cantidad             = Integer.parseInt(request.getParameter("cantidad"));
        int stockMinimo          = Integer.parseInt(request.getParameter("stockMinimo"));
        LocalDate fechaRegistro  = LocalDate.parse(request.getParameter("fechaRegistro"));
        String usuarioResponsable = request.getParameter("usuarioResponsable");

        if ("agregar".equals(accion)) {
            Producto p = new Producto(nombre, categoria, precio, cantidad,
                                      stockMinimo, fechaRegistro, usuarioResponsable);
            productoService.agregarProducto(p);

        } else if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Producto p = new Producto(id, nombre, categoria, precio, cantidad,
                                      stockMinimo, fechaRegistro, usuarioResponsable);
            productoService.actualizarProducto(id, p);
        }

        response.sendRedirect("productos");

     }
        
    }
