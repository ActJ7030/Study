import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Scanner;

public class RegisterJFrame extends JFrame implements ActionListener,UserList{
    static {
        usersList.add(new User("ActJ","Arknights0504"));
    }
    JButton registerButton = new JButton("注册");
    //添加用户名输入框(可见)
    JTextField userNameTextField = new JTextField();
    //添加密码输入框
    JPasswordField passwordField = new JPasswordField();
    //添加确认密码输入框
    JPasswordField ensurePasswordField = new JPasswordField();
    public RegisterJFrame() {
        init();

        initContentPane();
    }

    private void initContentPane() {
        JLabel userNameLabel = new JLabel("用户名");
        JLabel passwordLabel = new JLabel("密码");
        JLabel yanZhengMaLabel = new JLabel("再次确认密码");
        passwordLabel.setBounds(100,100,100,100);
        userNameLabel.setBounds(100,50,100,100);
        yanZhengMaLabel.setBounds(100,150,100,100);
        this.getContentPane().add(userNameLabel);
        this.getContentPane().add(passwordLabel);
        this.getContentPane().add(yanZhengMaLabel);

        //添加用户名输入框(可见)
        userNameTextField.setBounds(150,90,200,30);
        this.getContentPane().add(userNameTextField);

        //添加密码输入框
        passwordField.setBounds(150,140,200,30);
        this.getContentPane().add(passwordField);

        //添加再次输入密码输入框
        ensurePasswordField.setBounds(200,190,150,30);
        this.getContentPane().add(ensurePasswordField);

        //按钮添加到界面
        registerButton.setBounds(180,240,100,50);
        registerButton.addActionListener(this);
        this.getContentPane().add(registerButton);
    }

    private void init() {
        //设置界面的宽高
        this.setSize(488,433);
        //设置界面的标题
        this.setTitle("拼图游戏 注册界面");
        //设置永远在顶部（不会被别的应用挡住）
        this.setAlwaysOnTop(true);
        //设置界面出现时居中
        this.setLocationRelativeTo(null);
        //设置界面关闭模式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//这里直接写3也行，1是无论怎么摁叉都不关闭只有手动停止虚拟机才行，2就是关掉最后一个界面JVM才停止运行，3是只要关闭一个界面JVM就直接停止运行
        //（因为这三个界面其实不会同时出现所以关一个全关了就行）
        this.setLayout(null);
        //设置界面显不显示（一般写在最后）
        this.setVisible(true);
    }

    public void zhuCe(ArrayList<User> usersList){
        boolean flag1=false;
        boolean flag2=false;
        User u=new User();
        //用户名部分
            String name=userNameTextField.getText();
            //查重
            int a=exist1(usersList,name);
            if (a>=0){
              window("该用户名已存在");
            }else {
                //检验长度以及是否纯数字
                boolean flag=jIanYan(name);
                if (flag){
                    u.setName(name);
                    flag1=true;
                }else {
                    window("用户名不符合要求请重试（长度要在3~15间，不可纯数字）");
                }
            }
        //密码部分
            String password =passwordField.getText();
            String passwordSure = ensurePasswordField.getText();
            if (passwordSure.equals(password)) {
                u.setPassword(password);
                flag2=true;
            } else {
                window("两次密码不一致请重试");
            }
            if (flag1&&flag2){
                usersList.add(u);
                this.setVisible(false);
                new LoginJFrame();
            }
    }
    
    public static int exist1(ArrayList<User> usersList,String name){
        for (int i = 0; i < usersList.size(); i++) {
            User u=usersList.get(i);
            if(u.getName().equals(name)){
                return i;
            }
        }
        return -1;
    }
    
    public static boolean jIanYan(String name){
        //长度3~15
        if (name.length()>15 || name.length()<3){
            return false;
        }
        //如果count==length()说明全是数字就不对
        int count=0;
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i)>='0'&&name.charAt(i)<='9'){
                count++;
            }
        }
        if (count==name.length()){
            return false;
        }
        return true;
    }

    private static void window(String text) {
        JDialog errorDialog=new JDialog();
        JLabel registerLabel=new JLabel(text);
        registerLabel.setBounds(0,0,210,286);
        //将aboutLabel加入弹窗界面
        errorDialog.getContentPane().add(registerLabel);
        //设置弹窗大小
        errorDialog.setSize(300,300);
        //...JLabel aboutLabel忘了new ImageIcon，调用不了下面那两个方法
        //弹窗居中
        errorDialog.setLocationRelativeTo(null);
        //弹窗不关闭无法进行其他操作
        errorDialog.setModal(true);
        //弹窗始终在最上方
        errorDialog.setAlwaysOnTop(true);
        //显示弹窗
        errorDialog.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==registerButton){
            zhuCe(usersList);
        }
    }
}
