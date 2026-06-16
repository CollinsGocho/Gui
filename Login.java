import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class Login extends JFrame implements ActionListener{
    JLabel lblHeading,lblUsername,lblPassword;
    JButton btnLogin,btnCancel,btnExit;
    JTextField txtUserName = new JTextField(20);
    JPasswordField pwfPassword = new JPasswordField(20);

    Login(){
        super("Login form");
        lblHeading =  new JLabel("Login Form");
        lblUsername = new JLabel("UserName");
        txtUserName = new JTextField(20);
        lblPassword = new JLabel("Password");
        pwfPassword = new JPasswordField(20);
        btnLogin = new JButton("Login");
        btnCancel = new JButton("Cancel");
        btnExit = new JButton("Exit");
        JButton btnTest = new JButton("Testme");
        setVisible(true);
        setLayout(new FlowLayout());
        setSize(300, 200);
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //add(lblHeading);
        add(lblUsername);
        add(txtUserName);
        add(lblPassword);
        add(pwfPassword);
        add(btnLogin);
        add(btnTest);
        add(btnCancel);
        add(btnExit);
        btnExit.addActionListener(this);
        btnCancel.addActionListener(new MyListener());
        btnTest.addActionListener(e ->{txtUserName.setText("");});
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String name = txtUserName.getText();
                String password = pwfPassword.getText();
                if(name.equalsIgnoreCase("Alex") && password.equals("A124")){
                    JOptionPane.showMessageDialog(Login.this,"genuine user\n proceed");
                }
                else{
                    JOptionPane.showMessageDialog(Login.this,"Type mismatch\n try again");
                    pwfPassword.setText("");
                }
            };
        });
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        int x = JOptionPane.showConfirmDialog(null, "Are you sure you want to terminate?");
        if (x == 0) {
            System.exit(0);
        }
    }
    public static void main(String[] args){
        //new Login();
    }
    private class MyListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            txtUserName.setText("");
            pwfPassword.setText("");
            JOptionPane.showMessageDialog(null,"Type credentials a fresh");
        }
    }
}
