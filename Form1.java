import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Stack;

public class Form1 extends JFrame implements ActionListener, KeyListener {

    JTextArea t;
    JButton b1; // UNDO
    JButton b2; // REDO
    Stack<String> undoStack;
    Stack<String> redoStack;

    public Form1() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();

        // เพิ่มค่าเริ่มต้นเข้าไปใน undoStack เพื่อให้การ undo ครั้งแรกไม่ผิดพลาด
        // ตัวอย่าง: ถ้าผู้ใช้เริ่มพิมพ์ทันทีโดยไม่เคยกด Space/Enter เลย
        undoStack.push(""); 

        Container cp = this.getContentPane();
        cp.setLayout(null);

        t = new JTextArea();
        b1 = new JButton("UNDO");
        b2 = new JButton("REDO");

        t.setBounds(10, 10, 160, 80);
        b1.setBounds(10, 110, 70, 40);
        b2.setBounds(100, 110, 70, 40);

        cp.add(t);
        cp.add(b1);
        cp.add(b2);

        t.addKeyListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);

        setSize(200, 200);
        setResizable(false);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) { // เมื่อคลิกปุ่ม UNDO
            // ตรวจสอบว่ามีสถานะย้อนกลับได้มากกว่า 1 สถานะ (ไม่นับสถานะเริ่มต้นว่างเปล่า)
            if (undoStack.size() > 1) { 
                String currentState = t.getText();
                redoStack.push(currentState); // เก็บสถานะปัจจุบันไปที่ redoStack ก่อน
                t.setText(undoStack.pop()); // ดึงสถานะก่อนหน้าจาก undoStack และแสดงผล
            }
        } else if (e.getSource() == b2) { // เมื่อคลิกปุ่ม REDO
            // ตรวจสอบว่ามีสถานะที่สามารถทำซ้ำได้
            if (!redoStack.isEmpty()) { 
                String undoneState = redoStack.pop(); // ดึงสถานะที่ถูก undo กลับมา
                undoStack.push(undoneState); // เพิ่มสถานะนั้นกลับไปที่ undoStack เพื่อให้สามารถ undo การ redo ได้
                t.setText(undoneState); // แสดงผลสถานะนั้น
            }
        }
    }

    public void keyTyped(KeyEvent e) {
        // เก็บสถานะข้อความเมื่อมีการพิมพ์ 'space' หรือ 'newline' (Enter)
        // และล้าง redoStack เพราะการพิมพ์ใหม่ทำให้ redo เก่าใช้ไม่ได้
        if (e.getKeyChar() == ' ' || e.getKeyChar() == '\n') {
            undoStack.push(t.getText());
            redoStack.clear(); 
        }
    }

    
    public void keyPressed(KeyEvent e) { 
        
    }

    
    public void keyReleased(KeyEvent e) {
        
    }
}