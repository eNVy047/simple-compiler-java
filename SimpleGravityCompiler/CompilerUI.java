import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

/**
 * CompilerUI
 * A simple Swing-based GUI for SimpleGravityCompiler.
 */
public class CompilerUI {

    public static void main(String[] args) {
        // Create the main window (JFrame)
        JFrame frame = new JFrame("SimpleGravityCompiler UI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // --- Top Panel: Title and Run Button ---
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("GravityLang Code Editor");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JButton runButton = new JButton("Run Compiler");
        topPanel.add(titleLabel);
        topPanel.add(runButton);
        frame.add(topPanel, BorderLayout.NORTH);

        // --- Center Panel: Input and Output Areas ---
        // Input Area (Left)
        JTextArea inputArea = new JTextArea("int x = 10;\nint y = 20;\nint z = x + y;");
        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("Source Code"));

        // Output Area (Right)
        JTextArea outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Compiler Output"));

        // Split Pane to hold both
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, inputScroll, outputScroll);
        splitPane.setResizeWeight(0.5); // 50/50 split
        frame.add(splitPane, BorderLayout.CENTER);

        // --- Action Logic ---
        runButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sourceCode = inputArea.getText();

                // 1. Capture System.out to show in GUI
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                PrintStream ps = new PrintStream(baos);
                PrintStream oldOut = System.out;
                PrintStream oldErr = System.err;

                System.setOut(ps);
                System.setErr(ps);

                try {
                    System.out.println("--- Compiling... ---");

                    // 2. Run Lexer
                    Lexer lexer = new Lexer(sourceCode);
                    List<Token> tokens = lexer.tokenize();

                    // 3. Run Parser
                    // (Note: Parser prints to System.out, so we capture it here)
                    Parser parser = new Parser(tokens);
                    parser.parse();

                } catch (Exception ex) {
                    System.out.println("ERROR: " + ex.getMessage());
                } finally {
                    // 4. Restore System.out and update text area
                    System.out.flush();
                    System.setOut(oldOut);
                    System.setErr(oldErr);
                    outputArea.setText(baos.toString());
                }
            }
        });

        // Show window
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }
}
