import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * NoteApp - シンプルなメモ帳アプリケーション
 * NetBeans で JFrame を使用した日本語対応メモ帳
 */
public class NoteApp extends JFrame {

    // ========== フィールド ==========
    private JTabbedPane tabbedPane;
    private JLabel statusLabel;
    private int tabCounter = 1;

    // ========== コンストラクタ ==========
    public NoteApp() {
        initComponents();
        setupWindowEvents();
        newTab(); // 起動時に空のタブを1つ開く
    }

    // ========== UI 初期化 ==========
    private void initComponents() {
        setTitle("メモ帳");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        // --- メニューバー ---
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("ファイル");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        // 全て保存
        JMenuItem saveAllItem = new JMenuItem("全て保存");
        saveAllItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
                InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        saveAllItem.addActionListener(e -> saveAll());

        // 開く
        JMenuItem openItem = new JMenuItem("開く");
        openItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        openItem.addActionListener(e -> openFile());

        // 名前を付けて保存
        JMenuItem saveAsItem = new JMenuItem("名前を付けて保存");
        saveAsItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
                InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
        saveAsItem.addActionListener(e -> saveAs());

        // 新しいタブ（おまけ機能）
        JMenuItem newTabItem = new JMenuItem("新しいタブ");
        newTabItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        newTabItem.addActionListener(e -> newTab());

        // 終了
        JMenuItem exitItem = new JMenuItem("終了");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> exitApp());

        fileMenu.add(newTabItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveAllItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // --- タブパネル ---
        tabbedPane = new JTabbedPane();
        tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        add(tabbedPane, BorderLayout.CENTER);

        // --- ステータスバー ---
        statusLabel = new JLabel(" 準備完了");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);
    }

    // ========== ウィンドウ終了イベント ==========
    private void setupWindowEvents() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitApp();
            }
        });
    }

    // ========== 新しいタブ ==========
    private void newTab() {
        newTab("新しいメモ " + tabCounter++, "", null);
    }

    private void newTab(String title, String content, File file) {
        // テキストエリア
        JTextArea textArea = new JTextArea(content);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(textArea);

        // タブパネル（タブ＋×ボタン）
        int index = tabbedPane.getTabCount();
        tabbedPane.addTab(title, scrollPane);
        tabbedPane.setSelectedIndex(index);

        // タブコンポーネント（ラベル＋閉じるボタン）
        JPanel tabComponent = createTabComponent(title, textArea);
        tabbedPane.setTabComponentAt(index, tabComponent);

        // ファイル情報をスクロールペインに紐付け
        scrollPane.putClientProperty("file", file);
        scrollPane.putClientProperty("modified", false);
        scrollPane.putClientProperty("savedContent", content);

        // 変更検知
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            private void markModified() {
                Boolean mod = (Boolean) scrollPane.getClientProperty("modified");
                if (Boolean.FALSE.equals(mod)) {
                    scrollPane.putClientProperty("modified", true);
                    updateTabTitle(scrollPane, true);
                }
                updateStatus(textArea);
            }
            @Override public void insertUpdate(DocumentEvent e) { markModified(); }
            @Override public void removeUpdate(DocumentEvent e) { markModified(); }
            @Override public void changedUpdate(DocumentEvent e) { markModified(); }
        });

        textArea.addCaretListener(e -> updateStatus(textArea));
        updateStatus(textArea);
    }

    // ========== タブコンポーネント（ラベル＋×ボタン） ==========
    private JPanel createTabComponent(String title, JTextArea textArea) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panel.setOpaque(false);

        JLabel label = new JLabel(title);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 5));

        JButton closeBtn = new JButton("✕");
        closeBtn.setFont(new Font("SansSerif", Font.PLAIN, 10));
        closeBtn.setMargin(new Insets(0, 2, 0, 2));
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> closeTab(textArea));

        panel.add(label);
        panel.add(closeBtn);
        return panel;
    }

    // ========== タブを閉じる ==========
    private void closeTab(JTextArea textArea) {
        int index = getTabIndex(textArea);
        if (index < 0) return;

        JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(index);
        Boolean modified = (Boolean) sp.getClientProperty("modified");

        if (Boolean.TRUE.equals(modified)) {
            String tabTitle = tabbedPane.getTitleAt(index);
            int choice = JOptionPane.showConfirmDialog(this,
                    "「" + tabTitle + "」は変更されています。保存しますか？",
                    "確認", JOptionPane.YES_NO_CANCEL_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                tabbedPane.setSelectedIndex(index);
                if (!saveCurrentTab()) return; // 保存キャンセル
            } else if (choice == JOptionPane.CANCEL_OPTION) {
                return;
            }
        }

        tabbedPane.removeTabAt(index);
        if (tabbedPane.getTabCount() == 0) newTab();
    }

    // ========== ファイルを開く ==========
    private void openFile() {
        JFileChooser chooser = createFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            String content = sb.toString();
            newTab(file.getName(), content, file);

            // savedContent を更新して「未変更」にする
            JScrollPane sp = (JScrollPane) tabbedPane.getSelectedComponent();
            sp.putClientProperty("savedContent", content);
            sp.putClientProperty("modified", false);
            updateTabTitle(sp, false);

            setStatus("開きました: " + file.getAbsolutePath());
        } catch (IOException ex) {
            showError("ファイルを開けませんでした:\n" + ex.getMessage());
        }
    }

    // ========== 全て保存 ==========
    private void saveAll() {
        int total = tabbedPane.getTabCount();
        int saved = 0;
        for (int i = 0; i < total; i++) {
            JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(i);
            Boolean modified = (Boolean) sp.getClientProperty("modified");
            if (Boolean.TRUE.equals(modified)) {
                tabbedPane.setSelectedIndex(i);
                if (saveTab(sp)) saved++;
            }
        }
        setStatus(saved > 0 ? saved + " 個のファイルを保存しました。" : "保存するものはありません。");
    }

    // ========== 名前を付けて保存 ==========
    private void saveAs() {
        int index = tabbedPane.getSelectedIndex();
        if (index < 0) return;
        JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(index);
        saveTabAs(sp);
    }

    // ========== 現在のタブを保存（内部） ==========
    private boolean saveCurrentTab() {
        int index = tabbedPane.getSelectedIndex();
        if (index < 0) return false;
        JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(index);
        return saveTab(sp);
    }

    private boolean saveTab(JScrollPane sp) {
        File file = (File) sp.getClientProperty("file");
        if (file == null) {
            return saveTabAs(sp);
        }
        return writeFile(sp, file);
    }

    private boolean saveTabAs(JScrollPane sp) {
        JFileChooser chooser = createFileChooser();
        File currentFile = (File) sp.getClientProperty("file");
        if (currentFile != null) chooser.setSelectedFile(currentFile);

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return false;

        File file = chooser.getSelectedFile();
        if (!file.getName().contains(".")) {
            file = new File(file.getAbsolutePath() + ".txt");
        }

        // 上書き確認
        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(this,
                    file.getName() + " は既に存在します。上書きしますか？",
                    "確認", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) return false;
        }

        sp.putClientProperty("file", file);
        return writeFile(sp, file);
    }

    private boolean writeFile(JScrollPane sp, File file) {
        JTextArea ta = (JTextArea) ((JViewport) sp.getComponent(0)).getView();
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(ta.getText());
            sp.putClientProperty("modified", false);
            sp.putClientProperty("savedContent", ta.getText());
            updateTabTitle(sp, false);

            // タイトルをファイル名に更新
            int index = getTabIndex(ta);
            if (index >= 0) {
                JPanel tabComp = (JPanel) tabbedPane.getTabComponentAt(index);
                if (tabComp != null) {
                    ((JLabel) tabComp.getComponent(0)).setText(file.getName());
                }
            }
            setStatus("保存しました: " + file.getAbsolutePath());
            return true;
        } catch (IOException ex) {
            showError("保存に失敗しました:\n" + ex.getMessage());
            return false;
        }
    }

    // ========== ユーティリティ ==========
    private JFileChooser createFileChooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("テキストファイル (*.txt)", "txt"));
        chooser.addChoosableFileFilter(new FileNameExtensionFilter("すべてのファイル", "*"));
        return chooser;
    }

    private int getTabIndex(JTextArea ta) {
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(i);
            JTextArea area = (JTextArea) ((JViewport) sp.getComponent(0)).getView();
            if (area == ta) return i;
        }
        return -1;
    }

    private void updateTabTitle(JScrollPane sp, boolean modified) {
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            if (tabbedPane.getComponentAt(i) == sp) {
                JPanel tabComp = (JPanel) tabbedPane.getTabComponentAt(i);
                if (tabComp != null) {
                    JLabel label = (JLabel) tabComp.getComponent(0);
                    String text = label.getText();
                    if (modified && !text.startsWith("* ")) {
                        label.setText("* " + text);
                    } else if (!modified && text.startsWith("* ")) {
                        label.setText(text.substring(2));
                    }
                }
                break;
            }
        }
    }

    private void updateStatus(JTextArea ta) {
        int caretPos = ta.getCaretPosition();
        try {
            int line = ta.getLineOfOffset(caretPos) + 1;
            int col = caretPos - ta.getLineStartOffset(line - 1) + 1;
            int total = ta.getText().length();
            setStatus(String.format(" 行: %d  列: %d  |  文字数: %d", line, col, total));
        } catch (Exception ignored) {}
    }

    private void setStatus(String msg) {
        statusLabel.setText(" " + msg);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "エラー", JOptionPane.ERROR_MESSAGE);
    }

    // ========== アプリ終了 ==========
    private void exitApp() {
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            JScrollPane sp = (JScrollPane) tabbedPane.getComponentAt(i);
            Boolean modified = (Boolean) sp.getClientProperty("modified");
            if (Boolean.TRUE.equals(modified)) {
                tabbedPane.setSelectedIndex(i);
                String tabTitle = tabbedPane.getTitleAt(i);
                int choice = JOptionPane.showConfirmDialog(this,
                        "「" + tabTitle + "」は変更されています。保存しますか？",
                        "終了確認", JOptionPane.YES_NO_CANCEL_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    if (!saveTab(sp)) return;
                } else if (choice == JOptionPane.CANCEL_OPTION) {
                    return;
                }
            }
        }
        dispose();
        System.exit(0);
    }

    // ========== メインメソッド ==========
    public static void main(String[] args) {
        // システムのルック＆フィールを使用
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new NoteApp().setVisible(true));
    }
}
