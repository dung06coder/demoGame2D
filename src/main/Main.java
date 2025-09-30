package main;

import javax.swing.JFrame; // JFrame thư viện dùng để tạo cửa sổ đồ hoạ


public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame(); // đối tượng window
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // đóng cửa sổ màn hình 
        window.setResizable(false);// cửa sổ không thể thay đổi kích thước
        window.setTitle("2D Adventure");// tên game 
        
        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        window.pack();
        window.setLocationRelativeTo(null); // vị trí cửa sổ sẽ căn lề giữa màn hình (null)
        window.setVisible(true); // hiển thị cửa sổ lên màn hình
        
        gamePanel.startGameThread();
    }
}