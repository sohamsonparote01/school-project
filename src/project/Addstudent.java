package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Addstudent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtid;
	private JTextField txtname;
	private JTextField txtfather;
	private JTextField txtphone;
	private JTextField txtfatherphone;
	private JTextField txtclass;
	private JTextField txtroll;
	private JTextField txtaddress;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Addstudent frame = new Addstudent();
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
	public Addstudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 523, 397);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Student Registration");
		lblNewLabel.setBounds(162, 10, 185, 25);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(35, 74, 75, 19);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Name");
		lblNewLabel_2.setBounds(35, 106, 75, 19);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Father Name");
		lblNewLabel_3.setBounds(35, 136, 94, 19);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Phone");
		lblNewLabel_4.setBounds(35, 166, 75, 19);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Father Phone");
		lblNewLabel_5.setBounds(35, 196, 94, 19);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Class");
		lblNewLabel_6.setBounds(33, 233, 77, 19);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Rollno");
		lblNewLabel_7.setBounds(33, 273, 77, 19);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Address");
		lblNewLabel_8.setBounds(35, 314, 94, 19);
		contentPane.add(lblNewLabel_8);
		
		txtid = new JTextField();
		txtid.setBounds(152, 73, 172, 19);
		contentPane.add(txtid);
		txtid.setColumns(10);
		
		txtname = new JTextField();
		txtname.setBounds(152, 105, 172, 19);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txtfather = new JTextField();
		txtfather.setBounds(152, 135, 172, 20);
		contentPane.add(txtfather);
		txtfather.setColumns(10);
		
		txtphone = new JTextField();
		txtphone.setBounds(152, 165, 172, 20);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		txtfatherphone = new JTextField();
		txtfatherphone.setBounds(152, 195, 172, 19);
		contentPane.add(txtfatherphone);
		txtfatherphone.setColumns(10);
		
		txtclass = new JTextField();
		txtclass.setBounds(152, 232, 172, 20);
		contentPane.add(txtclass);
		txtclass.setColumns(10);
		
		txtroll = new JTextField();
		txtroll.setBounds(152, 272, 172, 20);
		contentPane.add(txtroll);
		txtroll.setColumns(10);
		
		txtaddress = new JTextField();
		txtaddress.setBounds(152, 313, 172, 20);
		contentPane.add(txtaddress);
		txtaddress.setColumns(10);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("insert into studentregistration values(?,?,?,?,?,?,?,?)");
					
					ps.setString(1, txtid.getText());
					ps.setString(2, txtname.getText());
					ps.setString(3, txtfather.getText());
					ps.setString(4, txtphone.getText());
					ps.setString(5, txtfatherphone.getText());
					ps.setString(6, txtclass.getText());
					ps.setString(7, txtroll.getText());
					ps.setString(8, txtaddress.getText());
					
					int i = ps.executeUpdate();
					if(i>0)
					{
						JOptionPane.showMessageDialog(null, "Data inserted Successfully");
						con.close();
					}
					else
					{
						JOptionPane.showMessageDialog(null, "not inserted");
					}
				}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(null, e1);
					
				}
			}
		});
		btnNewButton.setBounds(370, 338, 88, 22);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				student obj = new student();
				obj.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_1.setBounds(370, 37, 88, 22);
		contentPane.add(btnNewButton_1);

	}
}
