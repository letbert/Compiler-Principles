package GUI;

import interpreter.PlotWindow;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {

    private JTextArea codeArea;
    private JTextArea lineNumberArea;
    private JLabel statusLabel;

    public MainWindow() {

        setTitle("FPL Studio - 函数绘图解释器");
        setSize(1000, 720);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(241, 245, 249));
        setLayout(new BorderLayout(0, 0));

        // 顶部标题区域
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("FPL Studio");
        title.setFont(new Font("Microsoft YaHei", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("函数绘图语言解释器  |  Function Plotting Language");
        subtitle.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        subtitle.setForeground(new Color(203, 213, 225));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // 代码编辑区域
        codeArea = new JTextArea();
        codeArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        codeArea.setBackground(new Color(17, 24, 39));
        codeArea.setForeground(new Color(226, 232, 240));
        codeArea.setCaretColor(Color.WHITE);
        codeArea.setSelectionColor(new Color(51, 65, 85));
        codeArea.setMargin(new Insets(15, 15, 15, 15));
        codeArea.setTabSize(4);
        codeArea.setLineWrap(false);


        // 行号区域
        lineNumberArea = new JTextArea("1");
        lineNumberArea.setEditable(false);
        lineNumberArea.setBackground(new Color(30, 41, 59));
        lineNumberArea.setForeground(new Color(148, 163, 184));
        lineNumberArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        lineNumberArea.setMargin(new Insets(15, 10, 15, 10));

        JScrollPane scrollPane = new JScrollPane(codeArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(51, 65, 85)
        ));
        scrollPane.setRowHeaderView(lineNumberArea);

        // 监听代码变化，自动更新行号
        codeArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateLineNumbers();
            }

            public void removeUpdate(DocumentEvent e) {
                updateLineNumbers();
            }

            public void changedUpdate(DocumentEvent e) {
                updateLineNumbers();
            }
        });

        // 中间编辑区域
        JPanel editorPanel = new JPanel(new BorderLayout(0, 10));
        editorPanel.setBackground(new Color(241, 245, 249));
        editorPanel.setBorder(new EmptyBorder(20, 25, 15, 25));

        JLabel editorTitle = new JLabel("源代码编辑器");
        editorTitle.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));
        editorTitle.setForeground(new Color(30, 41, 59));

        editorPanel.add(editorTitle, BorderLayout.NORTH);
        editorPanel.add(scrollPane, BorderLayout.CENTER);

        add(editorPanel, BorderLayout.CENTER);

        // 底部按钮区域
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(241, 245, 249));
        bottomPanel.setBorder(new EmptyBorder(5, 25, 20, 25));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
        buttonPanel.setOpaque(false);

        JButton runButton = createButton("▶ 运行程序",
                new Color(37, 99, 235), Color.WHITE);

        JButton clearButton = createButton("清空",
                Color.WHITE, new Color(51, 65, 85));

        JButton resetButton = createButton("重置",
                Color.WHITE, new Color(51, 65, 85));

        runButton.addActionListener(e -> runProgram());

        clearButton.addActionListener(e -> codeArea.setText(""));

        resetButton.addActionListener(e -> setDefaultCode());

        buttonPanel.add(runButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(resetButton);

        statusLabel = new JLabel("● 就绪");
        statusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(22, 163, 74));
        setDefaultCode();
        statusLabel.setText("● 就绪");

        bottomPanel.add(buttonPanel, BorderLayout.WEST);
        bottomPanel.add(statusLabel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // 创建统一风格的按钮
    private JButton createButton(String text, Color background, Color foreground) {

        JButton button = new JButton(text);
        button.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // 更新行号
    private void updateLineNumbers() {

        int lines = codeArea.getLineCount();

        StringBuilder numbers = new StringBuilder();

        for (int i = 1; i <= lines; i++) {
            numbers.append(i).append("\n");
        }

        lineNumberArea.setText(numbers.toString());
    }

    // 默认代码
    private void setDefaultCode() {

        codeArea.setText(
                "ORIGIN IS (400,300);\n" +
                        "SCALE IS (80,80);\n" +
                        "ROT IS 0;\n" +
                        "FOR T FROM -6.28 TO 6.28 STEP 0.01\n" +
                        "DRAW (T,SIN(T));"
        );

        updateLineNumbers();
        statusLabel.setText("● 已恢复默认示例");
    }

    // 执行程序
    private void runProgram() {

        try {

            String source = codeArea.getText();

            parser.Parser parser = new parser.Parser(source);
            parser.ProgramNode program = parser.program();

            interpreter.Interpreter interpreter =
                    new interpreter.Interpreter();

            java.util.List<java.util.List<interpreter.Point>> curves =
                    interpreter.execute(program);

            PlotWindow.show(curves);

            statusLabel.setForeground(new Color(22, 163, 74));
            statusLabel.setText("● 运行成功");

        } catch (Exception ex) {

            statusLabel.setForeground(new Color(220, 38, 38));
            statusLabel.setText("● 运行失败");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "程序运行错误",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}