package org.crud.sregion;

import java.io.IOException;
import java.nio.channels.Pipe.SourceChannel;
import java.security.PublicKey;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

/*
 * CRUD:(CREATE READ, UPDATE, DELETE) java 1.8
 */


public class CRUDS_Region {

	static Connection connection = null;
	static String driver = "oracle.jdbc.driver.OracleDriver";
							
	static String URL ="jdbc:oracle:thin:@localhost:1521:orcl";
	
	public static void connectDatabaseOracle() throws IOException,SQLException{
		try {
			Class.forName(driver).newInstance();
			System.out.println("cargo driver correctamente: ojdbc8.jar");
			
		} catch (Exception e) {
			System.out.println("exception " +  e.getMessage());
		}
		try {
			connection = DriverManager.getConnection(URL, "system","juegos6.");
			System.out.println("Realizo la conexion correctamente: Oracle19c");
		} catch (Exception e) {
			System.out.println("exception" + e.getMessage());	
			
		}
	}
	
	public static void agregarS_region (int id, String name) throws IOException, SQLException{
		try {
			//conexion
			connectDatabaseOracle();
			
			//query
			//parametros: ALIAS a, Parametros P, ? :p			1,2
			
			String sql = "INSERT INTO S_REGION (ID,NAME) VALUES (?,?)";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.executeQuery();
			System.out.println("Agrego un registro: " + id + ", " + name );
		} catch (Exception e) {
			System.out.println("exception " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	public static void modificarS_Region(String name, int id)throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			
			//query
			//parametros: ALIAS a, Parametros P, ? :p			1,2
			
			String sql = "UPDATE INTO S_REGION SET NAME = ? WHERE ID = ?";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.executeQuery();
			System.out.println("Modifico el registro: " + id + ", " + name);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception " + e.getMessage());
		} finally {
			connection.close();
		}
		
		
	}
	
	public static void eliminarS_Region (int id) throws IOException, SQLException{
		try {
		connectDatabaseOracle();
		
		//query
		//parametros: ALIAS a, Parametros P, ? :p			1,2
		
		String sql = "DELETE FROM S_REGION WHERE ID = ?";
		
		PreparedStatement ps = connection.prepareStatement(sql);
		ps.setInt(1, id);
		ps.executeQuery();
		System.out.println("elimino el id " + id);
	} catch(Exception e) {
		System.out.println("Exception " + e.getMessage());
	}finally {
		connection.close();
		
	}
	}
	
	
	public static void consultaIndividualS_Region(int id) throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			
			String sql = "SELECT * FROM S_REGION WHERE ID = ?";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				System.out.println(rs.getInt("id")+","+rs.getString("name"));
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	
	public static void consultaGeneralS_Region() throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			
			String sql = "SELECT * FROM S_REGION ";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("id")+","+rs.getString("name"));
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	public static void invocaStoredProcedureProc (int id, String name) throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			
			//parametros													1 2
			CallableStatement cs = connection.prepareCall("CALL proc(?,?)");
			cs.setInt(1, id);
			cs.setString(2, name);
			cs.execute();
			System.out.println("Ejecuto stored procedure: proc");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception: " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	public static void invocaFunctionSalarioBonoEmpleado(double salario, double bono) throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			//query
			
			CallableStatement cs= connection.prepareCall("{ ? = call FUNCION_SALARIO_BONO_EMPLEADO (?,?)}");
			
			cs.registerOutParameter(1, Types.FLOAT); //hace referencia a la variable resultado dentro de la funcion
			cs.setDouble(2, salario);
			cs.setDouble(3, bono);
			cs.execute();
			
			float resultado = cs.getFloat(1);
			System.out.println("Return = " + resultado);
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	public static void main(String[] args) throws IOException, SQLException {
		//connectDatabaseOracle();
		//agregarS_region(11, "TAMAULIPAS");
		//modificarS_Region("Ciudad Victoria", 11);
		//eliminarS_Region(11);
		//consultaIndividualS_Region(2);
		//consultaGeneralS_Region();
		//invocaStoredProcedureProc(12, "Sonora");
		invocaFunctionSalarioBonoEmpleado(8588.200,4900.0 );
	
}
}
