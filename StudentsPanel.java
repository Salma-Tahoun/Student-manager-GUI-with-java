import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;
    private int ID =1;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };

        
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{ID, "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{ID, "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{ID, "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{ID, "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{ID, "Abdallah", "23", "asdad@gmail.com", "12456789"});

        /*
        addNewButton
        deleteButton
        editButton
        */
        
        addNewButton.addActionListener(e->{
            String name = JOptionPane.showInputDialog("Enter name");
            String age = JOptionPane.showInputDialog("Enter age");
            String email = JOptionPane.showInputDialog("Enter email");
            String phone = JOptionPane.showInputDialog("Enter phone");
            ID=ID+1;
            model.addRow(new Object[]{ID , name , age , email , phone});

        });


        deleteButton.addActionListener(e->{
            int seletedRow =studentTable.getSelectedRow();
            if (seletedRow==-1){
                JOptionPane.showMessageDialog(mainPanel,"choose row first");
            }
            else {
                int choise = JOptionPane.showConfirmDialog(mainPanel,"Are you sure you want to delete this student","CONFIRM DELETE",JOptionPane.OK_CANCEL_OPTION);
                if (choise == JOptionPane.OK_OPTION){
                    model.removeRow(seletedRow);
                }

            }
        });


        editButton.addActionListener(e->{
            int seletedRow =studentTable.getSelectedRow();
            if (seletedRow==-1){
                JOptionPane.showMessageDialog(mainPanel,"choose row first");
            }
            else {
                String colName = JOptionPane.showInputDialog("Enter column name");
                if (colName==null){
                    return;
                }
                int col = -1;
                for (int i = 0; i < columnNames.length; i++) {
                    if (columnNames[i].equals(colName)) {
                        col = i;
                        break;
                    }
                }
                if (col == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Please enter valid name");
                } else if (col == 0) {
                    JOptionPane.showMessageDialog(mainPanel, "You can not update ID");
                } else {

                    String newVal = JOptionPane.showInputDialog("enter new value ");
                    if (newVal==null){
                        return;
                    }
                    if (newVal.isEmpty()) {
                       JOptionPane.showMessageDialog(mainPanel,"please enter new value");
                    }
                    else{
                        model.setValueAt(newVal, seletedRow, col);
                    }

                }
            }

        });




        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
