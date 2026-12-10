package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtuser;
	private JPasswordField txtpass;
	private JPasswordField txtcode;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login frame = new login();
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
	public login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 523, 399);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(45, 57, 84, 24);
		contentPane.add(lblNewLabel);
		
		txtuser = new JTextField();
		txtuser.setBounds(192, 59, 135, 22);
		contentPane.add(txtuser);
		txtuser.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(46, 110, 83, 24);
		contentPane.add(lblNewLabel_1);
		
		txtpass = new JPasswordField();
		txtpass.setBounds(192, 112, 135, 24);
		contentPane.add(txtpass);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String un = txtuser.getText();
			String p = txtpass.getText();
			
			try
			{
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
				PreparedStatement ps = con.prepareStatement("select*from t1");
				ResultSet rs = ps.executeQuery();
				while(rs.next())
				{
					String username = rs.getString("username");
					String password = rs.getString("password");
					
					if(un.equals(username)& (p.equals(password)))
					{
						new welcome().setVisible(true);
					}
					else
					{
						JOptionPane.showMessageDialog(btnNewButton, "Username and Password incorrect");
					}
				}
			}
			catch(Exception e1)
			{
				JOptionPane.showMessageDialog(null,e1);
			}
		}
			
		});
		btnNewButton.setBounds(74, 172, 88, 22);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Reset");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtuser.setText("");
				txtpass.setText("");
			}
		});
		btnNewButton_1.setBounds(239, 172, 88, 22);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_2 = new JLabel("Forgot Password");
		lblNewLabel_2.setBounds(45, 218, 135, 24);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Enter Secret Code");
		lblNewLabel_3.setBounds(45, 260, 135, 24);
		contentPane.add(lblNewLabel_3);
		
		txtcode = new JPasswordField();
		txtcode.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		txtcode.setBounds(186, 262, 119, 20);
		contentPane.add(txtcode);
		
		JButton btnNewButton_2 = new JButton("submit");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String secret = txtcode.getText();
				
				if(secret.equals("admin@1234"))
				{
					JOptionPane.showMessageDialog(btnNewButton_2, "the username and password is'admin'");
				}
			}
		});
		btnNewButton_2.setBounds(110, 310, 106, 29);
		contentPane.add(btnNewButton_2);

	}
}
