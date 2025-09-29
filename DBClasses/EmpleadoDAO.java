/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBClasses;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author josue
 */
public class EmpleadoDAO {
    private ConexionDB db;


    public EmpleadoDAO(ConexionDB db) {
        this.db = db;
    }
    
    public boolean insertarEmpleado(Empleado empleado) {
        Connection conn = db.getConnection(); 
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO empleados (name, department) VALUES (?, ?)";
        int filasAfectadas = 0;
        
        try {
            
            pstmt = conn.prepareStatement(sql);
            
            
            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, empleado.getDepartamento());
            
            filasAfectadas = pstmt.executeUpdate();
            
        } catch (SQLException ex) {
            throw new RuntimeException("Error al insertar empleado: " + ex.getMessage(), ex);
        } finally {
          
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) { }
            }
            
        }
        return filasAfectadas > 0;
    } 
    
     public List<Empleado> listarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();
        Connection conn = db.getConnection(); 
        Statement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT id, name, department FROM empleados"; // SELECT simple
        
        try {
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
                
                empleados.add(new Empleado(id, name, department));
            }
            
        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar empleados: " + ex.getMessage(), ex);
        } finally {
            
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {}
        }
        return empleados;
    }
    
    
}
