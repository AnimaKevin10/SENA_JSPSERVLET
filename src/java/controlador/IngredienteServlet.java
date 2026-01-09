package controlador;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AnimaKevin
 */
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/IngredienteServlet")
public class IngredienteServlet extends HttpServlet {
    //get
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("registroIngrediente.jsp");
    }
    //post
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombre= request.getParameter("nombre");
        String unidad =request.getParameter("unidad");
        String costo = request.getParameter("costo");

        //logica sin bd
        request.setAttribute("nombre", nombre);
        request.setAttribute("unidad", unidad);
        request.setAttribute("costo", costo);

        request.getRequestDispatcher("resultado.jsp")
               .forward(request, response);
    }
}
