package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class searchstudent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField txtdelete;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					searchstudent frame = new searchstudent();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public searchstudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 546, 396);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Search & Delete Student");
		lblNewLabel.setBounds(142, 21, 185, 22);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("BACK");
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				student ob = new student();
				ob.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(395, 58, 88, 22);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Search");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try 
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("select * from studentregistration");
					ResultSet rs = ps.executeQuery();
					
					DefaultTableModel tm = (DefaultTableModel)table.getModel();
					tm.setNumRows(0);
					while(rs.next())
		{
						Object o[] = {rs.getInt("id"),rs.getString("name"),rs.getString("fathername"),rs.getString("phone"),rs.getString("fatherphone"),rs.getString("class"),rs.getInt("roll"),rs.getString("address")};
						tm.addRow(o);
		}
				}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(null, e1);
				}
			}
		});
		btnNewButton_1.setBounds(198, 68, 88, 22);
		contentPane.add(btnNewButton_1);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Name", "Father Name", "Phone", "Father Phone", "Class", "Roll no", "Address"
			}
		));
		table.setBounds(33, 120, 499, 134);
		contentPane.add(table);
		
		JLabel lblNewLabel_1 = new JLabel("To Delete,Inserted ID");
		lblNewLabel_1.setBounds(33, 265, 185, 22);
		contentPane.add(lblNewLabel_1);
		
		JButton btnNewButton_2 = new JButton("Delete");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sd = txtdelete.getText();
				try
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("delete from studentregistration where id="+sd);
					int i = ps.executeUpdate();
					if(i>0)
					{
						JOptionPane.showMessageDialog(btnNewButton_2,"Data has been Deleted");
						con.close();
						txtdelete.setText("");
					}
					else
					{
						JOptionPane.showMessageDialog(btnNewButton_2,"Not Deleted");
						
					}
				}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(null,e1);
					
				}
			}
		});
		btnNewButton_2.setBounds(216, 308, 88, 22);
		contentPane.add(btnNewButton_2);
		
		txtdelete = new JTextField();
		txtdelete.setBounds(56, 309, 96, 20);
		contentPane.add(txtdelete);
		txtdelete.setColumns(10);

	}
}
