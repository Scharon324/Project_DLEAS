import java.sql.*;
import javax.swing.*;
import java.util.*;

public class Queries
{
    private final String URL="jdbc:mysql://localhost:3307/class_exercises";
    private final String DRIVER="com.mysql.cj.jdbc.Driver";
    private final String USERNAME="root";
    private final String PASSWORD="";
    
    private Connection conn=null;
    private Statement st=null;
    private String query;
    
    public void connectToDatabase()
    {
        try
        {
            Class.forName(DRIVER).newInstance();
            conn=DriverManager.getConnection(URL,USERNAME,PASSWORD);
            st=conn.createStatement();
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
            System.exit(1);
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "Error",JOptionPane.INFORMATION_MESSAGE);
            System.exit(1);
        } 
    }
    
    public void disconnectFromDatabase()
    {
        try
        {
            if(conn!=null)
                conn.close();
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }        
    }
    
    public ArrayList<Test> getAllTestsByID()
    {
        ArrayList<Test> list=new ArrayList<Test>();
        query="select * from test order by tno";
        ResultSet rs;
        try
        {
            rs=st.executeQuery(query);
            while(rs.next())
            {
                list.add(new Test(rs.getInt("tno"),rs.getString("descript"),
                    rs.getString("test_date")));
            }
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }
        return list;
    }
    
    public ArrayList<Test> getAllTestsByDate()
    {
        ArrayList<Test> list=new ArrayList<Test>();
        query="select * from test order by test_date";
        ResultSet rs;
        try
        {
            rs=st.executeQuery(query);
            while(rs.next())
            {
                list.add(new Test(rs.getInt("tno"),rs.getString("descript"),
                    rs.getString("test_date")));
            }
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }
        return list;
    }    
    
    public int insertOneTest(String de,String td)
    {
        query="insert into test (descript,test_date) values('"+de+
            "','"+td+"')";
        int inserted=0;
        try
        {
           inserted=st.executeUpdate(query);
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }
        return inserted;
    }

    public int updateOneTest(String de,String td,int tn)
    {
        query="update test set descript='"+de+"',test_date='"+td+
            "' where tno="+tn;
        int updated=0;
        try
        {
           updated=st.executeUpdate(query);
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }
        return updated;
    }    
    
    public int deleteOneTest(int tn)
    {
        query="delete from test where tno="+tn;
        int deleted=0;
        try
        {
           deleted=st.executeUpdate(query);
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage(),
                "SQL Error",JOptionPane.INFORMATION_MESSAGE);
        }
        return deleted;
    }        
    
    public static void main(String[] args)
    {
        Queries q=new Queries();
        q.connectToDatabase();
        //int inserted=q.insertOneTest("xxx","2016/11/21");
        //int updated=q.updateOneTest("XXX","2016/11/21",7);
        int deleted=q.deleteOneTest(7);
        ArrayList<Test> list=q.getAllTestsByID();
        q.disconnectFromDatabase();
        int listSize=list.size();
        
        //System.out.println(inserted);
        //System.out.println(updated);
        System.out.println(deleted);
        for(int i=0;i<listSize;i++)
        {
            Test oneTest=list.get(i);
            System.out.println(oneTest.tno+", "+oneTest.descript+", "+
                oneTest.test_date);
        }
    }
}
