import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    //GameJFrame继承JFrame,创建的对象也就还是个界面
    //此类为主界面类（有关于主界面的操作都写在这里）
    //JFrame属于JavaBean类，用于创建界面，页面的对象

    //创建二维数组(加载图片数据时使用且不只是一个方法中需要（下面加载图片也要），所以写出来)
    int[][] temp1=new int[3][3];

    //记录图片0在二维数组中的位置
    int x=0;
    int y=0;

    //记录路径（为了重新开始/更换图片更加方便）
    String path="D:\\tuxingpingtu\\puzzlegame\\image\\me\\";

    //创建一个判断胜利时胜利的数组
    int[][] win={
        {1,2,3},
        {4,5,6},
        {7,8,0}
    };

    //计数器
    int step=0;

    //原本是在初始化菜单中的，但是由于绑定了事件，还有别的方法要用，所以提到了成员变量这里来
    JMenuItem replayGameItem = new JMenuItem("重新开始");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");
    JMenuItem accountItem =new JMenuItem("公众号");
    JMenuItem touXiangMe = new JMenuItem("头像我");
    JMenuItem touXiangLi = new JMenuItem("头像黎");
    JMenuItem ganMa = new JMenuItem("搞么子");

//将主界面的大小，和显不显示写在构造方法中，构造方法就是用来对对象进行默认化的
    public GameJFrame() {
        //初始化界面
        init();

        //初始化菜单
        menuInit();

        //初始化数据
        initData();

        //初始化图片
        initImage();

        //设置界面显不显示（一般写在最后）
        this.setVisible(true);
    }


    private void initData() {
        int[] temp={0,1,2,3,4,5,6,7,8};
        //导入随机数
        Random r=new Random();
        //将一维数组里面的数据打乱
        for (int i = 0; i < temp.length; i++) {
            int t=temp[i];
            int a=r.nextInt(9);
            temp[i]=temp[a];
            temp[a]=t;
        }
        //计算器思想加载temp的数据进入二维数组
        int number=0;
        for (int i = 0; i < temp1.length; i++) {
            for (int j = 0; j < temp1[i].length; j++) {
                if (temp[number]==0) {
                    x = i;
                    y = j;
                }
                temp1[i][j]=temp[number];
                number++;
            }
        }
    }

    private void initImage() {
        //将前面的加载过的图片清空（因为后加载的图片在后面不清空前面的图片的话，移动后的图片显示无法被看见）
        this.getContentPane().removeAll();

        //在加载图片之前，我们要判断是否胜利了胜利了就直接加载出胜利图标
        if (win()){
            JLabel winLabel=new JLabel(new ImageIcon("D:\\tuxingpingtu\\puzzlegame\\image\\win.png"));
            winLabel.setBounds(105+134,105+100,120,61);
            this.getContentPane().add(winLabel);
        }

        //步数属于中心框体里的文字，文字也归JLabel管
        JLabel stepLabel=new JLabel("步数:"+step);
        stepLabel.setBounds(50,30,100,20);
        this.getContentPane().add(stepLabel);

        //外循环是加载一行
        for (int i = 0; i < 3; i++) {
            //内循环是加载一行的三张图片
            for (int j = 0; j < 3; j++) {
                int num=temp1[i][j];
                //创建JLabel对象（容器）再容器中放置切割好的图片
                //创建图片对象（将图片文件夹导入同一个模块，复制图片的绝对路径，写文件名称），将图片对象放入label容器中
                JLabel label=new JLabel(new ImageIcon(path+num+".png"));
                //关于路径的一些解释：绝对路径右键复制路径就能看到，从盘符开始找的，相对路径就是在本模块下的filename从模块名开始写就可以了

                //从菜单下面开始划分x轴和y轴，图片左上角就是图片所在的坐标
                //因为分为三组加载而且每张图片的大小都一样，所以坐标有规律，例如：第一张（0，0）二（0，105）以此类推所以才需要
                //+134,+83是为了整体移动这个框体到中心
                label.setBounds(j*105+134,i*105+83,105,105);
                //给图片加个边框
                //BevelBorder是斜面边框，1是凸起来，0是凹下去
                label.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.getContentPane().add(label);
                //ContentPane是界面除上面两个条目之外的那个大筐体

                //细节：先加载的图片在上方后再加载的在下方
                //添加背景图片（现在没有到时候你自己找一下）
                //new ImageIcon()括号里面写你找到的背景图片的路径
                JLabel backGround=new JLabel(new ImageIcon());
                backGround.setBounds(40,40,508,560);//这设置到时候要是有什么不妥你自己调一下
                //添加图片到框体中
                this.getContentPane().add(backGround);

                //刷新界面
                this.getContentPane().repaint();
            }
        }
    }

    private void menuInit() {
        //1.上方的长条JMenuBar（只有一个） 2.长条上的功能（JMenu）（两个） 3.各功能底下的条目（更换图片一会再写，所以一共有四个）
        //请注意：JMenu是可以再嵌套JMenu的，所以需要双重嵌套的“更换图片”，用JMenu来实现。而其他类型的图片则属于MenuItem。
        JMenuBar jMenuBar=new JMenuBar();

        JMenu functionMenu=new JMenu("功能");
        JMenu aboutMenu=new JMenu("关于我们");
        JMenu changeMenu=new JMenu("更换图片");


        //将条目与事件绑定起来
        replayGameItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);
        touXiangMe.addActionListener(this);
        touXiangLi.addActionListener(this);
        ganMa.addActionListener(this);


        //将对应的条目加到功能中
        functionMenu.add(replayGameItem);
        functionMenu.add(reLoginItem);
        functionMenu.add(closeItem);
        aboutMenu.add(accountItem);
        //将changeMenu添加到functionMenu中
        functionMenu.add(changeMenu);
        //将相关的JMenuItem条目添加进去
        changeMenu.add(touXiangMe);
        changeMenu.add(touXiangLi);
        changeMenu.add(ganMa);

        //将对应的功能加到长条中
        jMenuBar.add(functionMenu);
        jMenuBar.add(aboutMenu);

        //将长条加到界面里
        this.setJMenuBar(jMenuBar);
    }

    private void init() {
        //设置界面大小
        this.setSize(603,630);
        //设置界面的标题
        this.setTitle("拼图游戏 v1.0");
        //设置永远在顶部（不会被别的应用挡住）
        this.setAlwaysOnTop(true);
        //设置界面出现时居中
        this.setLocationRelativeTo(null);
        //设置界面关闭模式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//这里直接写3也行，1是无论怎么摁叉都不关闭只有手动停止虚拟机才行，2就是关掉最后一个界面JVM才停止运行，3是只要关闭一个界面JVM就直接停止运行
        //（因为这三个界面其实不会同时出现所以关一个全关了就行）
        //关闭下方ContentPane中图片居中的默认
        this.setLayout(null);
        //将整个界面加入键盘监听
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code=e.getKeyCode();
        if (code==65){
            this.getContentPane().removeAll();
            //如果摁住a则出现完整的图片
            JLabel label=new JLabel(new ImageIcon(path+"all.png"));
            label.setBounds(134,83,315,315);
            label.setBorder(new BevelBorder(BevelBorder.LOWERED));
            this.getContentPane().add(label);
            //添加背景图片（现在没有到时候你自己找一下）
            //new ImageIcon()括号里面写你找到的背景图片的路径
            JLabel backGround=new JLabel(new ImageIcon());
            backGround.setBounds(40,40,508,560);//这设置到时候要是有什么不妥你自己调一下
            //添加图片到框体中
            this.getContentPane().add(backGround);
            //刷新界面
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        //在移动图片前看是否胜利了胜利了就不可以再移动了
        if (win()){
            return;
        }
        int code=e.getKeyCode();
        //左：37  上：38  右：39  下：40
        if (code==37){
            //向左移动就是将图片0(在二维数组里面的坐标为x,y)右方的图片(在二维数组里面的坐标为x,y+1)，与图片0进行换位
            temp1[x][y]=temp1[x][y+1];
            temp1[x][y+1]=0;
            y++;//因为x,y实际上是记录图片0所在的位置的，因为现在图片0换位了，我们现在要将记录修改一下
            //步数+1；
            step++;
            //重新加载一下变动过的图片
            initImage();
        }else if (code==38){
            //向上移动就是将图片0(在二维数组里面的坐标为x,y)下方的图片(在二维数组里面的坐标为x+1,y)，与图片0进行换位
            temp1[x][y]=temp1[x+1][y];
            temp1[x+1][y]=0;
            x++;//因为x,y实际上是记录图片0所在的位置的，因为现在图片0换位了，我们现在要将记录修改一下
            //步数+1；
            step++;
            //重新加载一下变动过的图片
            initImage();
        }else if (code==39){
            //向右移动就是将图片0(在二维数组里面的坐标为x,y)左方的图片(在二维数组里面的坐标为x,y-1)，与图片0进行换位
            temp1[x][y]=temp1[x][y-1];
            temp1[x][y-1]=0;
            y--;//因为x,y实际上是记录图片0所在的位置的，因为现在图片0换位了，我们现在要将记录修改一下
            //步数+1；
            step++;
            //重新加载一下变动过的图片
            initImage();
        }else if (code==40){
            //向下移动就是将图片0(在二维数组里面的坐标为x,y)上方的图片(在二维数组里面的坐标为x-1,y)，与图片0进行换位
            temp1[x][y]=temp1[x-1][y];
            temp1[x-1][y]=0;
            x--;//因为x,y实际上是记录图片0所在的位置的，因为现在图片0换位了，我们现在要将记录修改一下
            //步数+1；
            step++;
            //重新加载一下变动过的图片
            initImage();
        }else if (code==65){
            //松开a之后要恢复原来的样子，也就是再一次加载initImage();
            initImage();
        }else if (code==87){
            //摁w直接还原（作弊码）
            temp1 =new int[][]{
                    {1,2,3},
                    {4,5,6},
                    {7,8,0}
            };
            initImage();
        }

    }
    private boolean win(){
        for (int i = 0; i < temp1.length; i++) {
            for (int i1 = 0; i1 < temp1[i].length; i1++) {
                if (temp1[i][i1]!=win[i][i1]){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o=e.getSource();
        if (o==replayGameItem){
            //条目中的重新开始绑定事件：图片重新打乱顺序，重新加载，步数清零
            //先将计数器清零，因为initImage();不包括清零，要先清零再显示
            step=0;
            initData();
            initImage();
        }else if (o==reLoginItem){
            //先隐藏掉现在的界面，再出现登录界面
            this.setVisible(false);
            new LoginJFrame();
        }else if (o==closeItem){
            //直接关闭虚拟机
            System.exit(0);
        } else if (o==accountItem) {
            //创建弹窗对象
            JDialog aboutDialog=new JDialog();
            //创建JLabel aboutLabel对象
            JLabel aboutLabel=new JLabel(new ImageIcon("D:\\tuxingpingtu\\puzzlegame\\image\\about.png"));
            //都加到弹窗里面去了当然是弹窗的x,y轴。0，0就行了
            aboutLabel.setBounds(0,0,210,286);
            //将aboutLabel加入弹窗界面
            aboutDialog.getContentPane().add(aboutLabel);
            //设置弹窗大小
            aboutDialog.setSize(400,400);
            //...JLabel aboutLabel忘了new ImageIcon，调用不了下面那两个方法
            //弹窗居中
            aboutDialog.setLocationRelativeTo(null);
            //弹窗不关闭无法进行其他操作
            aboutDialog.setModal(true);
            //弹窗始终在最上方
            aboutDialog.setAlwaysOnTop(true);
            //显示弹窗
            aboutDialog.setVisible(true);
        } else if (o==touXiangMe) {
            path="D:\\tuxingpingtu\\puzzlegame\\image\\me\\";
            step=0;
            //初始化数据
            initData();

            //初始化图片
            initImage();

            //设置界面显不显示（一般写在最后）
            this.setVisible(true);
        } else if (o==touXiangLi) {
            path="D:\\tuxingpingtu\\puzzlegame\\image\\li\\";
            step=0;
            //初始化数据
            initData();

            //初始化图片
            initImage();

            //设置界面显不显示（一般写在最后）
            this.setVisible(true);
        } else if (o==ganMa) {
            path="D:\\tuxingpingtu\\puzzlegame\\image\\gaomezi\\";
            //初始化数据
            initData();

            //初始化图片
            initImage();

            //设置界面显不显示（一般写在最后）
            this.setVisible(true);
        }
    }
}
