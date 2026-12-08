import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

class JAVADisplay extends JPanel {
	private String text = "0";
	
	public void setText(String s) {
		text = s;
		repaint();
	}
	
	public String getTextValue() {
        return text;
    }

	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int W = getWidth();
        int H = getHeight();

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setRenderingHint(
            RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        );

        Color topColor = new Color(90, 100, 90);    // 윗부분 어두운 회색-녹색 느낌
        Color bottomColor = new Color(170, 180, 170); // 아랫부분 더 밝은 회색

        GradientPaint gp = new GradientPaint(0, 0, topColor, 0, H, bottomColor);
        g2.setPaint(gp);
        g2.fillRect(0, 0, W, H);
        
        GradientPaint borderGP = new GradientPaint(
    	    0, 0, Color.GRAY,
    	    0, H, Color.DARK_GRAY
    	);
        
        int border = (int)(H*0.15);
        g2.setPaint(borderGP);
        g2.fillRect(0, 0, W, border);
        g2.fillRect(0, 0, W, border);
        g2.fillRect(0, 0, border, H);
        g2.fillRect(W-border, 0, border, H);
        g2.fillRect(0, H-border, W, border);
        
        GradientPaint borderGP2 = new GradientPaint(
            0, 0, Color.WHITE,
            0, H, Color.lightGray
        );
        
        int border2 = (int)(H*0.02);
        g2.setPaint(borderGP2);
        g2.fillRect(0, 0, W, border2);
        g2.fillRect(0, 0, W, border2);
        g2.fillRect(0, 0, border2, H);
        g2.fillRect(W-border2, 0, border2, H);
        g2.fillRect(0, H-border2, W, border2);
        
        g.setColor(Color.BLACK);
        
        int fontSize = Math.max(1, (int)(H * 0.50));
        Font font = new Font("Arial", Font.PLAIN, fontSize);

        while (g2.getFontMetrics(font).stringWidth(text) > W * 0.8
                && fontSize > 1) {
            fontSize--;
            font = new Font("Arial", Font.PLAIN, fontSize);
        }

        g2.setFont(font);


        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int x = W - textWidth - (int)(H * 0.2);
        int y = (H + fm.getAscent()) / 2 - (int)(H * 0.05);
        
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y + 1);

        g2.setColor(Color.darkGray);
        g2.drawString(text, x, y);
    }
}

public class App extends JFrame implements ActionListener {
	private final int BASE_W = 400;
    private final int BASE_H = 560;

    private JPanel ui;  // 실제 UI 컴포넌트들이 들어가는 패널
    private JAVADisplay display = new JAVADisplay();
    private JButton[] buttons = new JButton[16];

    private int storedValue = 0;
    private String operator = "";
    private boolean startNew = true;
	
	App() {
		setTitle("JAVA Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(400, 560);
		// setMinimumSize(new Dimension(320, 420));

		ui = new JPanel(null);
		getContentPane().setLayout(null);
		getContentPane().setBackground(Color.BLACK);
        add(ui);

        display.setBounds(0, 0, 400, 200);
        ui.add(display);

        String[] btnNames = {
	        "7","8","9","C",
	        "4","5","6","+",
	        "1","2","3","-",
	        "0","","","="
        };

        int idx = 0;
        int y = 120;

        for (int row = 0; row < 4; row++) {
            int x = 0;
            for (int col = 0; col < 4; col++) {
            	JButton b = new JButton(btnNames[idx]) {
            	    @Override
            	    protected void paintComponent(Graphics g) {
            	    	super.paintComponent(g);
            	    	
            	    	if (getText().equals("") || getText().isBlank()) {
            	            return; 
            	        }

            	 	    Graphics2D g2 = (Graphics2D) g.create();

                        g2.setRenderingHint(
                            RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON
                        );

                        g2.setRenderingHint(
                            RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON
                        );
                        
            	        int W = getWidth();
            	        int H = getHeight();
            	        int border = (int)(W*0.1);

                        Color topColor, bottomColor;

                        topColor = new Color(245, 240, 225);
                        bottomColor = new Color(220, 210, 190);

            	 	    GradientPaint gp = new GradientPaint(
            	 	        0, 0, topColor,
            	 	        0, H, bottomColor
            	 	    );
            	 	    g2.setPaint(gp);

            	 	    g2.fillRoundRect(border, border, W - border * 2, H - border * 2, 20, 20);

            	 	    g2.setFont(getFont());
            	 	    FontMetrics fm = g2.getFontMetrics();
            	 	    int xCenter = (W - fm.stringWidth(getText())) / 2;
            	 	    int yCenter = (H + fm.getAscent()) / 2 - 3;
                        
            	 	    g2.setColor(Color.white);
           	 	        g2.drawString(getText(), xCenter, yCenter+2);
           	 	        
	           	 	    if (getText().equals("C"))
	        	 	        g2.setColor(Color.RED);
	        	 	    else
	        	 	        g2.setColor(new Color(90, 90, 90));
            	 	    g2.drawString(getText(), xCenter, yCenter);
            	 	    

            	 	    g2.dispose();
            	 	}
            	};
            	b.setFont(new Font("Arial", Font.BOLD, 26));
                b.setEnabled(!btnNames[idx].isEmpty());

            	b.addActionListener(this);

            	b.setBounds(x, y, 100, 95);
            	ui.add(b);
            	buttons[idx] = b;

            	x += 100;
            	idx++;
            }
            y += 95;
        }

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateScaledLayout();
            }
        });

        setVisible(true);
    }
	
	private void updateScaledLayout() {

        int W = getContentPane().getWidth();
        int H = getContentPane().getHeight();

        double scale = Math.min((double) W / BASE_W, (double) H / BASE_H);

        int calcW = (int) (BASE_W * scale);
        int calcH = (int) (BASE_H * scale);

        int offsetX = (W - calcW) / 2;
        int offsetY = (H - calcH) / 2;

        // UI 패널 이동 + 크기 설정
        ui.setBounds(offsetX, offsetY, calcW, calcH);

        display.setBounds(0, 0, calcW, (int)(180 * scale));

        int idx = 0;
        int y = (int)(180 * scale);

        for (int r = 0; r < 4; r++) {
            int x = 0;
            for (int c = 0; c < 4; c++) {
                JButton b = buttons[idx];

                b.setFont(b.getFont().deriveFont((float)(60 * scale)));

                b.setBounds(x, y, (int)(100 * scale), (int)(95 * scale));

                x += (int)(100 * scale);
                idx++;
            }
            y += (int)(96 * scale);
        }

        ui.repaint();
    }
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String cmd = e.getActionCommand();
		
		if (cmd.equals("C")) {
            display.setText("0");
            storedValue=0; operator=""; startNew=true; return;
        }

        if (cmd.length() == 1 && "0123456789".contains(cmd)) {
            // 처음 문자 입력되는 경우
            if (startNew || display.getTextValue().equals("0")) {
                display.setText(cmd);
            }
            // 숫자 추가되는 경우
            else {
                display.setText(display.getTextValue() + cmd);
            }
            startNew = false; return;
        }
		
		if (cmd.equals("=")) {
			if (startNew) return;
			
            if (!operator.equals("")) {
                runCalc(Integer.parseInt(display.getTextValue()));
                operator = "";
            }
            startNew = true; return;
        }
		
		
        if (cmd.equals("+") || cmd.equals("-")) {
        	if (startNew) { operator=cmd; return; }
        	
            if (!operator.equals("")) {
                runCalc(Integer.parseInt(display.getTextValue()));
            } else {
                storedValue = Integer.parseInt(display.getTextValue());
            }
            operator = cmd;
            startNew = true;
        }
	}
	
	private void runCalc(int second) {
        if (operator.equals("+")) {
            storedValue += second;
        } else if (operator.equals("-")) {
            storedValue -= second;
        }
        display.setText(String.valueOf(storedValue));
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new App();
	}
}
