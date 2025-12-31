import java.util.Scanner;
import javax.swing.*; // import needed for WindowAdapter

class frame extends JFrame {
    frame() {
        setSize(400, 400);
        JButton b1, b2;
        JTextArea t1;
        t1=new JTextArea();
        t1.setBounds(100,100,100,100);
        add(t1);
        b1 = new JButton("click me");
        b1.setBounds(200, 350, 80, 30);
        add(b1);
        setVisible(true);
        setLayout(null);

        // ✅ Exit handler added here
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        frame n = new frame();
    }
}
