import java.sql.*;

public class DBConnect
{
    Connection con = null; // connection object
    String db = "library";
    String user = "root";
    String password = "";
    String url = "jdbc:mysql://localhost:3307/";
    String driver = "com.mysql.jdbc.Driver";

    public DBConnect(){ 
        try{
            // load the driver
            Class.forName(driver).newInstance();
            // connect to the database       
            con = DriverManager.getConnection(url+db,user,password);      
            // password argument is at the end 
            System.out.println("connection made");
        }catch(Exception e){            
            e.printStackTrace();
        }
    } 

    public void addStaff(){        
        try{
            Statement st = con.createStatement();
            String sql = "INSERT INTO staff (sname,salary) VALUES ('neelam',40)";       
            st.executeUpdate(sql);
            System.out.println("staff added");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void addStaff2(String name, float salary){        
        try{
            Statement st = con.createStatement();
            String sql = "INSERT INTO staff (sname,salary)" 
                +"VALUES ('"+ name + "' , " + salary + ")";
            System.out.println(sql);           
            st.executeUpdate(sql); //executes sql
            System.out.println("staff added");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteStaff(int sid){
        try{
            Statement st = con.createStatement();
            String sql = "DELETE FROM staff " + 
                "WHERE sid = " + sid ;
            System.out.println(sql);           
            st.executeUpdate(sql); //executes sql
            System.out.println("staff deleted");
        }catch(SQLException e){
            e.printStackTrace();
        }   
    }

    public String [][]  getStaffDetails(){
        String [][] staff  = new String [0][0];
        // 2d array with no size. will be changed later 
        // when we find out how many rows there are.

        try{
            Statement st = con.createStatement();
            String sql = "SELECT * FROM staff";
            System.out.println(sql);           
            ResultSet rs = st.executeQuery(sql); //executes sql

            // go to last row. get row number then go back to first row
            // so that a loop can be used to get the data
            int rowcount = 0;
            if (rs.last()) {
                rowcount = rs.getRow(); // get row number
                rs.beforeFirst(); // not rs.first() because the rs.next() below will move on, missing the first element
            }

            // [rows][columns]
            staff = new String [rowcount][3];
            int x = 0;
            while (rs.next()) {  // go next row in result set until the end
                staff[x][0] = rs.getString("sid");
                staff[x][1] = rs.getString("sname");
                staff[x][2] = rs.getString("salary");                
                x++;
            } 

        }catch(SQLException e){
            e.printStackTrace();
        }   

        return staff;
    }

    
    
}