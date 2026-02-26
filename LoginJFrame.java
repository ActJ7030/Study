import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class LoginJFrame extends JFrame implements ActionListener,UserList{
    static {
        usersList.add(new User("ActJ","Arknights0504"));
    }
    JButton enterButton = new JButton("登录");
    JButton registerButton = new JButton("注册");
    JButton yanButton = new JButton(yanZhengMa());
    //添加用户名输入框(可见)
    JTextField userNameTextField = new JTextField();
    //添加密码输入框
    JPasswordField passwordField = new JPasswordField();
    //添加验证码输入框
    JTextField yanZhengMaTextField = new JTextField();
    public LoginJFrame() {
        //初始化界面
        initFrame();

        //初始化下方框体
        initContentPane();
    }

    private void initFrame() {
        this.setSize(488,433);
        //设置界面的标题
        this.setTitle("拼图游戏 登录界面");
        //设置永远在顶部（不会被别的应用挡住）
        this.setAlwaysOnTop(true);
        //设置界面出现时居中
        this.setLocationRelativeTo(null);
        //设置界面关闭模式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//这里直接写3也行，1是无论怎么摁叉都不关闭只有手动停止虚拟机才行，2就是关掉最后一个界面JVM才停止运行，3是只要关闭一个界面JVM就直接停止运行
        //（因为这三个界面其实不会同时出现所以关一个全关了就行）
        //取消掉ContentPane的默认居中
        this.setLayout(null);
        //设置界面显不显示（一般写在最后）
        this.setVisible(true);
    }
    private void initContentPane(){
        JLabel userNameLabel = new JLabel("用户名");
        JLabel passwordLabel = new JLabel("密码");
        JLabel yanZhengMaLabel = new JLabel("验证码");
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

        //添加验证码输入框
        yanZhengMaTextField.setBounds(150,190,100,30);
        this.getContentPane().add(yanZhengMaTextField);

        //设置登录按钮和注册按钮
        enterButton.setBounds(100,250,90,70);
        this.getContentPane().add(enterButton);
        registerButton.setBounds(280,250,90,70);
        this.getContentPane().add(registerButton);

        //做个验证码
        yanButton.setBounds(270,185,100,50);
        this.getContentPane().add(yanButton);
        //将按钮与事件绑定
        yanButton.addActionListener(this);
        enterButton.addActionListener(this);
        registerButton.addActionListener(this);
    }


    public static String yanZhengMa(){
        Random r=new Random();
        char[] arr=new char[52];
        //a~z
        for (int i = 0; i < 26; i++) {
            arr[i]=(char) (i+97);
        }
        //A~Z
        for (int i = 0; i < 26; i++) {
            arr[i+26]=(char)(i+65);
        }
        //数学
        int[] a={0,1,2,3,4,5,6,7,8,9};
        String a1="";
        for (int i = 0; i < 4; i++) {
            int b=r.nextInt(52);
            a1=a1+arr[b];
        }
        int c=r.nextInt(10);
        a1=a1+a[c];
        return a1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o=e.getSource();
        if (o==yanButton){
            yanButton.setText(yanZhengMa());
        }else if (o==enterButton){
            int a=dengLu(usersList);
            if (a==-1){
                window("用户名不存在，请先注册！");
            } else if (a==0) {
                window("用户名或密码有误，请重试！");
            } else if (a==1) {
                this.setVisible(false);
                new GameJFrame();
            } else if (a==2) {
                window("验证码有误，请重试！");
                yanButton.setText(yanZhengMa());
            }
        } else if (o==registerButton) {
            this.setVisible(false);
            new RegisterJFrame();
        }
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

    public int dengLu(ArrayList<User> usersList) {
        //若用户名不存在
        int count = 0;
        for (int i = 0; i < usersList.size(); i++) {
            User u = usersList.get(i);
            if (u.getName().equals(userNameTextField.getText())) {
                count++;
            }
        }
        if (count == 0) {
            return -1;
        }
        for (int i = 0; i < usersList.size(); i++) {
            User u=usersList.get(i);
            if (u.getName().equals(userNameTextField.getText())){
                if (u.getPassword().equals(passwordField.getText())){
                        if (!yanZhengMaTextField.getText().equals(yanButton.getText())){
                            return 2;
                        }
                    return 1;
                }
            }
        }
        return 0;
    }
}
