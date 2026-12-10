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
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Editstudent extends JFrame {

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
					Editstudent frame = new Editstudent();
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
	public Editstudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 542, 396);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Updation of Records");
		lblNewLabel.setBounds(161, 11, 196, 27);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(42, 72, 141, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Name");
		lblNewLabel_2.setBounds(42, 107, 141, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Father Name");
		lblNewLabel_3.setBounds(42, 142, 141, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Phone");
		lblNewLabel_4.setBounds(42, 178, 141, 14);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Father Phone");
		lblNewLabel_5.setBounds(40, 212, 143, 14);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Class");
		lblNewLabel_6.setBounds(42, 247, 141, 14);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Rollno");
		lblNewLabel_7.setBounds(42, 282, 141, 14);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Address");
		lblNewLabel_8.setBounds(42, 317, 141, 14);
		contentPane.add(lblNewLabel_8);
		
		txtid = new JTextField();
		txtid.setBounds(202, 69, 152, 17);
		contentPane.add(txtid);
		txtid.setColumns(10);
		
		txtname = new JTextField();
		txtname.setBounds(204, 104, 152, 17);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txtfather = new JTextField();
		txtfather.setBounds(202, 139, 155, 20);
		contentPane.add(txtfather);
		txtfather.setColumns(10);
		
		txtphone = new JTextField();
		txtphone.setBounds(202, 175, 155, 20);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		txtfatherphone = new JTextField();
		txtfatherphone.setBounds(200, 209, 157, 20);
		contentPane.add(txtfatherphone);
		txtfatherphone.setColumns(10);
		
		txtclass = new JTextField();
		txtclass.setBounds(202, 244, 155, 20);
		contentPane.add(txtclass);
		txtclass.setColumns(10);
		
		txtroll = new JTextField();
		txtroll.setBounds(202, 279, 155, 20);
		contentPane.add(txtroll);
		txtroll.setColumns(10);
		
		txtaddress = new JTextField();
		txtaddress.setBounds(202, 314, 155, 20);
		contentPane.add(txtaddress);
		txtaddress.setColumns(10);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id = txtid.getText();
				String name = txtname.getText();
				String fname = txtfather.getText();
				String pnum = txtphone.getText();
				String fnum = txtfatherphone.getText();
				String cla = txtclass.getText();
				String rno = txtroll.getText();
				String address = txtaddress.getText();
				
				try
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("update `studentregistration` SET `name`='"+name+"',`fathername`='"+fname+"',`phone` ='"+pnum+"',`fatherphone`='"+fnum+"',`class`='"+cla+"',`roll`='"+rno+"',`address`='"+address+"'"
							+ "WHERE id ='"+id+"'");
					int i = ps.executeUpdate();
					if(i>0)
					{
						JOptionPane.showMessageDialog(null,  "Record has been updated successfully");
						
					}
				}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(null, e1);
				}
			}
		});
		
			
		btnNewButton.setBounds(394, 337, 98, 22);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("BACK");
		btnNewButton_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				student obj = new student();
				obj.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setBounds(394, 34, 98, 22);
		contentPane.add(btnNewButton_1);

	}
}
