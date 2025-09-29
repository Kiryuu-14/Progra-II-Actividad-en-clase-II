/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import DBClasses.ConexionDB;
import DBClasses.Empleado;
import DBClasses.EmpleadoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.sql.*;
import java.util.List;
/**
 *
 * @author josue
 */
@WebServlet(urlPatterns = {"/EmpleadosServlet"})
public class EmpleadosServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        
        try (PrintWriter out = response.getWriter()) {
            
            try {
            ConexionDB db = null;
            db = new ConexionDB();
            EmpleadoDAO dao = new EmpleadoDAO(db);  
            
            dao.insertarEmpleado(new Empleado("Anakin Skywalker", "Soporte"));
            dao.insertarEmpleado(new Empleado("Josue Mora", "IT"));
            dao.insertarEmpleado(new Empleado("Ana Retana", "RRHH"));
            
            List<Empleado> listaEmpleados = dao.listarEmpleados();
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet EmpleadosServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<table border='1'>");
            out.println(" <tr>");
            out.println("  <th>ID</th>");
            out.println("  <th>Nombre</th>");
            out.println("  <th>Departamento</th>");
            out.println(" </tr>");
            
            for (Empleado emp : listaEmpleados) {
                out.println(" <tr>");
                out.println("  <td>"+emp.getId()+"</td>");
                out.println("  <td>"+emp.getNombre()+"</td>");
                out.println("  <td>"+emp.getDepartamento()+"</td>");
                out.println(" </tr>");
            } 
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
            } catch (RuntimeException ex) {
                // CAPTURA EL ERROR DE CONEXIÓN E IMPRIME UNA PÁGINA DE ERROR CLARO
                out.println("<!DOCTYPE html>");
                out.println("<html><head><title>ERROR DE CONEXIÓN</title></head><body>");
                out.println("<h1>ERROR: La aplicación falló al conectar o al ejecutar la consulta</h1>");
                out.println("<p>Verifique que MySQL esté corriendo, que las credenciales sean correctas, y que el driver .jar esté en WEB-INF/lib.</p>");
                out.println("<b>Detalle del Error:</b> " + ex.getMessage());
                out.println("</body></html>");
            }
            
            
    }}

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }}


