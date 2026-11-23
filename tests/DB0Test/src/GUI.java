import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

public class GUI extends JFrame implements ActionListener
{
    JTextField nameTF = new JTextField(10);
    JTextField salaryTF = new JTextField(10);
    JButton submit = new JButton("submit");

    DefaultListModel listModel = new DefaultListModel();    
    JList staffList;

    JTextField sidTF = new JTextField(10);
    JButton delete = new JButton("delete");
    JButton delete2 = new JButton("delete row");

    JTable staffTable;
    String [] columnNames = {"ID", "Name", "Salary" };
    DefaultTableModel model;

    DBConnect database = new DBConnect();
    public GUI(){
        setSize(500,500);        
        setLayout(new FlowLayout());
        add(nameTF);
        add(salaryTF);
        submit.addActionListener(this);
        add(submit);

        add(sidTF);
        delete.addActionListener(this);
        add(delete);       

        String [][] staffDetails = database.getStaffDetails();
        int x = 0;
        while(x < staffDetails.length){
            listModel.addElement(staffDetails[x][0] + " " + staffDetails[x][1] + " " + staffDetails[x][2]);
            x++;
        }
        staffList = new JList(listModel);

        add(staffList);

        model = new DefaultTableModel(database.getStaffDetails(), columnNames);
        staffTable = new JTable(model);        
        add(new JScrollPane(staffTable));

        delete2.addActionListener(this);
        add(delete2);

        setVisible(true);
    }

    public static void main(String [] args){
        new GUI();
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == submit){
            String name = nameTF.getText();
            Float salary = Float.parseFloat(salaryTF.getText());
            database.addStaff2(name,salary);
            nameTF.setText("");
            System.out.println("done"); 

            DefaultTableModel tempModel = (DefaultTableModel) staffTable.getModel();            
            String arr [][] = database.getStaffDetails();
            // get last row and fisrt column for id
            String sid = arr[arr.length-1][0];
            tempModel.addRow(new Object[]{sid, name, salary});
        }

        if(e.getSource() == delete){
            System.out.println();
            String selectedValue = staffList.getSelectedValue().toString();

            String arr[] = selectedValue.split(" ", 2);
            String firstWord = arr[0];   //first word            
            int sid = Integer.parseInt(firstWord);
            database.deleteStaff(sid);            
            listModel.remove(staffList.getSelectedIndex());
            // remove form list

        }

        if(e.getSource() == delete2){
            System.out.println();
            int rowNo = staffTable.getSelectedRow();
            System.out.println(rowNo);

            int sid = Integer.parseInt(staffTable.getModel().getValueAt(rowNo, 0).toString());          

            database.deleteStaff(sid);            
            // remove form table
            ((DefaultTableModel)staffTable.getModel()).removeRow(rowNo);

        }
    }
}