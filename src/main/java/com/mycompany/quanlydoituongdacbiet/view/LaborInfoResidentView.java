/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.view;

import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoResident;
import com.raven.chart.Chart;
import com.raven.chart.ModelChart;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

public class LaborInfoResidentView extends javax.swing.JFrame {

    // ---- Palette: same "flat" language as MainView / ResidentView ----
    private static final Color COLOR_BG        = new Color(0xF4, 0xF6, 0xFA);
    private static final Color COLOR_SIDEBAR   = new Color(0xFF, 0xFF, 0xFF);
    private static final Color COLOR_NAVY      = new Color(0x0B, 0x2A, 0x66);
    private static final Color COLOR_BLUE      = new Color(0x1E, 0x6F, 0xE0);
    private static final Color COLOR_AMBER     = new Color(0xF5, 0xA6, 0x23);
    private static final Color COLOR_RED       = new Color(0xE5, 0x39, 0x35);
    private static final Color COLOR_GRAY      = new Color(0x6B, 0x72, 0x80);
    private static final Color COLOR_TEXT_DARK = new Color(0x2B, 0x2B, 0x2B);
    private static final String ASSET_PATH = "src/main/java/com/mycompany/quanlydoituongdacbiet/view/";

    private String[] columnNames = new String[]{
            "ID", "Tuổi", "Nhóm tuổi lao động", "Tình trạng lao động", "Mã hộ gia đình", "Khu/Tổ dân cư", "Ghi chú"
    };
    private static final String[] LABOR_AGE_GROUPS = new String[]{
            "Tất cả", "Dưới độ tuổi lao động", "Trong độ tuổi lao động", "Quá độ tuổi lao động"
    };
    private String[] columnNames2 = new String[]{"<none>", "Số lượng"};

    public LaborInfoResidentView() {
        applyFlatLaf();
        initComponents();
        FieldId.setEditable(false);
        FieldId.setToolTipText("ID tự sinh khi thêm mới");
        btnAdd.setEnabled(true);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnCancelSearch.setEnabled(false);

        tableLaborInfoResident.setDefaultRenderer(Object.class, new MyRenderer());
        tableStatistic.setDefaultRenderer(Object.class, new MyRenderer2());
        chart1.addLegend("Số lượng", new Color(0, 178, 238));

        // Auto-calculate Labor Age Group
        FieldLaborAgeGroup.setEditable(false);
        FieldAge.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
            public void removeUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
            public void changedUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
        });
    }

    private void applyFlatLaf() {
        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            javax.swing.UIManager.put("Button.arc", 16);
            javax.swing.UIManager.put("Component.arc", 12);
            javax.swing.UIManager.put("TextComponent.arc", 10);
            javax.swing.UIManager.put("ScrollBar.thumbArc", 999);
            javax.swing.UIManager.put("ScrollBar.width", 12);
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf: " + ex.getMessage());
        }
    }

    /** Loads an icon from the view package folder; falls back to a blank
     *  icon of the same size if the asset isn't present so layout never breaks. */
    private ImageIcon icon(String fileName, int width, int height) {
        java.io.File file = new java.io.File(ASSET_PATH + fileName);
        if (!file.exists()) {
            return new ImageIcon(new java.awt.image.BufferedImage(width, height, java.awt.image.BufferedImage.TYPE_INT_ARGB));
        }
        Image scaled = new ImageIcon(file.getPath()).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    /** Flat, rounded, colored "pill" button shared by every action across the screen. */
    private void stylePillButton(JButton button, Color bg) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(bg);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setIconTextGap(8);
        button.setMargin(new Insets(8, 18, 8, 18));
        button.putClientProperty("FlatLaf.style", "arc: 999; borderWidth: 0");
    }

    private void updateLaborAgeGroup() {
        String ageText = FieldAge.getText().trim();
        if (ageText.isEmpty() || !ageText.matches("\\d+")) {
            FieldLaborAgeGroup.setText("");
            return;
        }
        int age = Integer.parseInt(ageText);
        String group;
        if (age < 15) {
            group = "Dưới độ tuổi lao động";
        } else if (age <= 60) {
            group = "Trong độ tuổi lao động";
        } else {
            group = "Quá độ tuổi lao động";
        }
        FieldLaborAgeGroup.setText(group);
    }

    public class RoundedBorder implements Border {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }
        public Insets getBorderInsets(Component c) { return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius); }
        public boolean isBorderOpaque() { return true; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

    public class MyRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
            TableColumnModel columnModel = table.getColumnModel();
            columnModel.getColumn(0).setPreferredWidth(10);
            columnModel.getColumn(1).setPreferredWidth(30);
            JTableHeader header = table.getTableHeader();
            header.setBackground(COLOR_NAVY);
            header.setForeground(Color.WHITE);
            header.setFont(new Font("Segoe UI", Font.BOLD, 15));
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? new Color(0xF6, 0xF9, 0xFF) : Color.WHITE);
            } else {
                c.setBackground(new Color(0xDC, 0xF2, 0xE3));
            }
            return c;
        }
    }

    public class MyRenderer2 extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
            JTableHeader header = table.getTableHeader();
            header.setBackground(COLOR_NAVY);
            header.setForeground(Color.WHITE);
            header.setFont(new Font("Segoe UI", Font.BOLD, 15));
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? new Color(0xF6, 0xF9, 0xFF) : Color.WHITE);
            } else {
                c.setBackground(new Color(0xDC, 0xF2, 0xE3));
            }
            return c;
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        SearchDialog = new javax.swing.JDialog();
        jPanelSearch = new javax.swing.JPanel();
        jLabelSearchTitle = new javax.swing.JLabel();
        jLabelSearchCriteria = new javax.swing.JLabel();
        CheckBoxSearchIDFamily = new javax.swing.JCheckBox();
        jLabelSearchIcon = new javax.swing.JLabel();
        CheckBoxSearchStatus = new javax.swing.JCheckBox();
        CheckBoxSearchLaborAgeGroup = new javax.swing.JCheckBox();
        jLabelSearchContent = new javax.swing.JLabel();
        FieldSearch = new javax.swing.JTextField();
        btnCancelDialog = new javax.swing.JButton();
        btnSearchDialog = new javax.swing.JButton();
        jLabelSearchBg = new javax.swing.JLabel();
        btnGroupSearch = new javax.swing.ButtonGroup();
        StatisticView = new javax.swing.JFrame();
        panelChart = new javax.swing.JPanel();
        ScrollPaneStatistic = new javax.swing.JScrollPane();
        tableStatistic = new javax.swing.JTable();
        lblTable = new javax.swing.JLabel();
        chart1 = new com.raven.chart.Chart();
        lblChart = new javax.swing.JLabel();
        jPanelStatisticSidebar = new javax.swing.JPanel();
        btnStatisticStatus = new javax.swing.JButton();
        btnStatisticUnder = new javax.swing.JButton();
        btnStatisticLaborAgeGroup = new javax.swing.JButton();
        btnStatisticZone = new javax.swing.JButton();
        
        jPanelMain = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnCancelSearch = new javax.swing.JButton();
        btnLaborInfoResidentUndo = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnSortByIDFamily = new javax.swing.JButton();
        btnSortByAge = new javax.swing.JButton();
        btnStatistic = new javax.swing.JButton();
        btnStatisticView = new javax.swing.JButton();
        btnSortByID = new javax.swing.JButton();
        radioSortID = new javax.swing.JRadioButton("ID");
        radioSortAge = new javax.swing.JRadioButton("Tuổi");
        radioSortIDFamily = new javax.swing.JRadioButton("Mã hộ gia đình");
        sortGroup = new javax.swing.ButtonGroup();
        FieldSum = new javax.swing.JTextField();
        FieldId = new javax.swing.JTextField();
        FieldAge = new javax.swing.JTextField();
        FieldLaborAgeGroup = new javax.swing.JTextField();
        FieldStatus = new javax.swing.JTextField();
        FieldIDFamily = new javax.swing.JTextField();
        FieldZone = new javax.swing.JTextField();
        FieldNote = new javax.swing.JTextArea();
        cbFilterLaborAgeGroup = new javax.swing.JComboBox<>(LABOR_AGE_GROUPS);
        tableLaborInfoResident = new javax.swing.JTable();

        // Search Dialog setup
        SearchDialog.setResizable(false);
        SearchDialog.setSize(new java.awt.Dimension(450, 370));
        jPanelSearch.setBackground(Color.WHITE);
        jPanelSearch.setLayout(null);
        jLabelSearchTitle.setFont(new java.awt.Font("Segoe UI", 1, 22));
        jLabelSearchTitle.setText("Tìm kiếm");
        jPanelSearch.add(jLabelSearchTitle);
        jLabelSearchTitle.setBounds(170, 40, 110, 29);
        jLabelSearchCriteria.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabelSearchCriteria.setText("Chọn tiêu chí tìm kiếm:");
        jPanelSearch.add(jLabelSearchCriteria);
        jLabelSearchCriteria.setBounds(40, 190, 290, 29);
        btnGroupSearch.add(CheckBoxSearchIDFamily);
        CheckBoxSearchIDFamily.setText("Mã HGĐ");
        jPanelSearch.add(CheckBoxSearchIDFamily);
        CheckBoxSearchIDFamily.setBounds(20, 230, 100, 20);
        btnGroupSearch.add(CheckBoxSearchStatus);
        CheckBoxSearchStatus.setText("Tình trạng LĐ");
        jPanelSearch.add(CheckBoxSearchStatus);
        CheckBoxSearchStatus.setBounds(130, 230, 130, 20);
        btnGroupSearch.add(CheckBoxSearchLaborAgeGroup);
        CheckBoxSearchLaborAgeGroup.setText("Nhóm tuổi LĐ");
        jPanelSearch.add(CheckBoxSearchLaborAgeGroup);
        CheckBoxSearchLaborAgeGroup.setBounds(270, 230, 150, 25);
        jLabelSearchContent.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabelSearchContent.setText("Nhập nội dung tìm kiếm:");
        jPanelSearch.add(jLabelSearchContent);
        jLabelSearchContent.setBounds(40, 90, 290, 29);
        FieldSearch.setFont(new java.awt.Font("Segoe UI", 0, 16));
        FieldSearch.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, COLOR_NAVY));
        jPanelSearch.add(FieldSearch);
        FieldSearch.setBounds(60, 130, 340, 40);
        stylePillButton(btnCancelDialog, COLOR_GRAY);
        btnCancelDialog.setText("Hủy");
        jPanelSearch.add(btnCancelDialog);
        btnCancelDialog.setBounds(240, 270, 140, 50);
        stylePillButton(btnSearchDialog, COLOR_BLUE);
        btnSearchDialog.setText("Tìm kiếm");
        jPanelSearch.add(btnSearchDialog);
        btnSearchDialog.setBounds(50, 270, 140, 50);
        SearchDialog.getContentPane().add(jPanelSearch);

        // Statistic View setup
        StatisticView.setTitle("Thống kê thông tin lao động - Cư dân");
        StatisticView.setSize(1250, 600);
        StatisticView.setLocationRelativeTo(null);

        panelChart.setLayout(null);
        panelChart.setBackground(new Color(240, 245, 255));

        jPanelStatisticSidebar.setLayout(null);
        jPanelStatisticSidebar.setBackground(new Color(0, 102, 255));

        btnStatisticStatus.setBackground(new Color(0, 0, 102));
        btnStatisticStatus.setForeground(Color.WHITE);
        btnStatisticStatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticStatus.setText("Tình trạng lao động");
        btnStatisticStatus.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticStatus.setBorder(new RoundedBorder(15));
        jPanelStatisticSidebar.add(btnStatisticStatus);
        btnStatisticStatus.setBounds(20, 40, 160, 44);

        btnStatisticLaborAgeGroup.setBackground(new Color(0, 0, 102));
        btnStatisticLaborAgeGroup.setForeground(Color.WHITE);
        btnStatisticLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticLaborAgeGroup.setText("Nhóm tuổi lao động");
        btnStatisticLaborAgeGroup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticLaborAgeGroup.setBorder(new RoundedBorder(15));
        jPanelStatisticSidebar.add(btnStatisticLaborAgeGroup);
        btnStatisticLaborAgeGroup.setBounds(20, 100, 160, 44);

        btnStatisticZone.setBackground(new Color(0, 0, 102));
        btnStatisticZone.setForeground(Color.WHITE);
        btnStatisticZone.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticZone.setText("Khu/Tổ dân cư");
        btnStatisticZone.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticZone.setBorder(new RoundedBorder(15));
        jPanelStatisticSidebar.add(btnStatisticZone);
        btnStatisticZone.setBounds(20, 160, 160, 44);

        btnStatisticUnder.setBackground(new Color(0, 0, 102));
        btnStatisticUnder.setForeground(Color.WHITE);
        btnStatisticUnder.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticUnder.setText("Quay lại");
        btnStatisticUnder.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticUnder.setBorder(new RoundedBorder(15));
        jPanelStatisticSidebar.add(btnStatisticUnder);
        btnStatisticUnder.setBounds(20, 480, 160, 44);

        panelChart.add(jPanelStatisticSidebar);
        jPanelStatisticSidebar.setBounds(0, 0, 200, 600);

        lblTable.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lblTable.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTable.setText("Thống kê số lượng");
        panelChart.add(lblTable);
        lblTable.setBounds(220, 15, 430, 30);

        tableStatistic.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        tableStatistic.setModel(new DefaultTableModel(
            new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, columnNames2));
        tableStatistic.setRowHeight(30);
        ScrollPaneStatistic.setViewportView(tableStatistic);
        panelChart.add(ScrollPaneStatistic);
        ScrollPaneStatistic.setBounds(220, 55, 430, 490);

        lblChart.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lblChart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblChart.setText("Biểu đồ");
        panelChart.add(lblChart);
        lblChart.setBounds(670, 15, 550, 30);

        chart1.setFont(new Font("sansserif", Font.PLAIN, 16));
        panelChart.add(chart1);
        chart1.setBounds(670, 55, 550, 490);

        StatisticView.getContentPane().add(panelChart);
        panelChart.setBounds(0, 0, 1250, 600);

        // Main Layout
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý thông tin lao động theo hộ gia đình");
        setMinimumSize(new java.awt.Dimension(1200, 750));
        
        jPanelMain.setBackground(COLOR_BG);
        jPanelMain.setLayout(new java.awt.BorderLayout(0, 10));
        setContentPane(jPanelMain);

        // --- Header ---
        JPanel header = new JPanel(new java.awt.BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel logo = new JLabel(icon("logo.png", 60, 60));
        header.add(logo, java.awt.BorderLayout.WEST);
        
        JLabel title = new JLabel("Quản lý thông tin lao động theo hộ gia đình", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(COLOR_GRAY);
        header.add(title, java.awt.BorderLayout.CENTER);
        
        jPanelMain.add(header, java.awt.BorderLayout.NORTH);

        // --- Content Panel ---
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new java.awt.BorderLayout(0, 15));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        // Form Card
        JPanel formCard = new JPanel(new java.awt.GridBagLayout());
        formCard.setBackground(Color.WHITE);
        formCard.putClientProperty("FlatLaf.style", "arc: 12");
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(15, 25, 15, 25)));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(8, 10, 8, 10);
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.anchor = java.awt.GridBagConstraints.WEST;

        // Row 1: ID, Tuổi, Nhóm tuổi lao động
        gbc.gridy = 0;
        gbc.gridx = 0; gbc.weightx = 0; formCard.add(createLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.1; 
        FieldId.setPreferredSize(new Dimension(80, 35));
        styleTextField(FieldId);
        formCard.add(FieldId, gbc);

        gbc.gridx = 2; gbc.weightx = 0; formCard.add(createLabel("Tuổi:"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.1;
        FieldAge.setPreferredSize(new Dimension(80, 35));
        styleTextField(FieldAge);
        formCard.add(FieldAge, gbc);

        gbc.gridx = 4; gbc.weightx = 0; formCard.add(createLabel("Nhóm tuổi lao động:"), gbc);
        gbc.gridx = 5; gbc.weightx = 0.8;
        FieldLaborAgeGroup.setPreferredSize(new Dimension(200, 35));
        styleTextField(FieldLaborAgeGroup);
        formCard.add(FieldLaborAgeGroup, gbc);

        // Row 2: Tình trạng lao động, Mã hộ gia đình
        gbc.gridy = 1;
        gbc.gridx = 0; gbc.weightx = 0; formCard.add(createLabel("Tình trạng lao động:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 0.4;
        FieldStatus.setPreferredSize(new Dimension(300, 35));
        styleTextField(FieldStatus);
        formCard.add(FieldStatus, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 4; gbc.weightx = 0; formCard.add(createLabel("Mã hộ gia đình:"), gbc);
        gbc.gridx = 5; gbc.weightx = 0.6;
        FieldIDFamily.setPreferredSize(new Dimension(150, 35));
        styleTextField(FieldIDFamily);
        formCard.add(FieldIDFamily, gbc);

        // Row 3: Khu/Tổ dân cư
        gbc.gridy = 2;
        gbc.gridx = 0; gbc.weightx = 0; formCard.add(createLabel("Khu/Tổ dân cư:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 1; gbc.weightx = 0.3;
        FieldZone.setPreferredSize(new Dimension(150, 35));
        styleTextField(FieldZone);
        formCard.add(FieldZone, gbc);

        // Row 4: Ghi chú
        gbc.gridy = 3;
        gbc.gridx = 0; gbc.weightx = 0; formCard.add(createLabel("Ghi chú:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 5; gbc.weightx = 1.0;
        JScrollPane scrollNote = new JScrollPane(FieldNote);
        scrollNote.setPreferredSize(new Dimension(0, 40));
        FieldNote.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        formCard.add(scrollNote, gbc);
        gbc.gridwidth = 1;

        contentPanel.add(formCard, java.awt.BorderLayout.NORTH);

        // --- Toolbar ---
        JPanel toolbarWrapper = new JPanel(new java.awt.BorderLayout(0, 5));
        toolbarWrapper.setOpaque(false);

        JPanel toolbar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        toolbar.setOpaque(false);

        btnAdd.setText("THÊM");
        btnAdd.setIcon(icon("add.png", 18, 18));
        stylePillButton(btnAdd, COLOR_BLUE);
        toolbar.add(btnAdd);

        btnEdit.setText("SỬA");
        btnEdit.setIcon(icon("Edit.png", 18, 18));
        stylePillButton(btnEdit, COLOR_AMBER);
        toolbar.add(btnEdit);

        btnDelete.setText("XÓA");
        btnDelete.setIcon(icon("delete.png", 18, 18));
        stylePillButton(btnDelete, COLOR_RED);
        toolbar.add(btnDelete);

        btnClear.setText("LÀM MỚI");
        btnClear.setIcon(icon("trash.png", 18, 18));
        stylePillButton(btnClear, COLOR_GRAY);
        toolbar.add(btnClear);

        btnSearch.setText("TÌM KIẾM");
        btnSearch.setIcon(icon("search.png", 18, 18));
        stylePillButton(btnSearch, COLOR_BLUE);
        toolbar.add(btnSearch);

        JLabel filterLabel = new JLabel("Lọc theo nhóm tuổi");
        filterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        toolbar.add(filterLabel);
        
        cbFilterLaborAgeGroup.setPreferredSize(new Dimension(200, 35));
        toolbar.add(cbFilterLaborAgeGroup);

        btnLaborInfoResidentUndo.setText("THOÁT");
        stylePillButton(btnLaborInfoResidentUndo, COLOR_RED);
        
        JPanel rightToolbar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        rightToolbar.setOpaque(false);
        rightToolbar.add(btnLaborInfoResidentUndo);

        JPanel fullToolbar = new JPanel(new java.awt.BorderLayout());
        fullToolbar.setOpaque(false);
        fullToolbar.add(toolbar, java.awt.BorderLayout.WEST);
        fullToolbar.add(rightToolbar, java.awt.BorderLayout.EAST);

        toolbarWrapper.add(fullToolbar, java.awt.BorderLayout.NORTH);

        // --- Table ---
        tableLaborInfoResident.setModel(new DefaultTableModel(new Object[][]{}, columnNames));
        tableLaborInfoResident.setRowHeight(30);
        tableLaborInfoResident.setShowGrid(false);
        tableLaborInfoResident.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tableLaborInfoResident.setSelectionBackground(new Color(0xDC, 0xF2, 0xE3));
        
        JScrollPane scrollTable = new JScrollPane(tableLaborInfoResident);
        scrollTable.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        toolbarWrapper.add(scrollTable, java.awt.BorderLayout.CENTER);

        contentPanel.add(toolbarWrapper, java.awt.BorderLayout.CENTER);

        // --- Bottom Sorting ---
        JPanel bottomPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 15, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));
        
        JLabel sortLabel = new JLabel("Sắp xếp theo");
        sortLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        bottomPanel.add(sortLabel);

        sortGroup.add(radioSortID);
        sortGroup.add(radioSortAge);
        sortGroup.add(radioSortIDFamily);
        
        styleRadioButton(radioSortID);
        bottomPanel.add(radioSortID);
        styleRadioButton(radioSortAge);
        bottomPanel.add(radioSortAge);
        styleRadioButton(radioSortIDFamily);
        bottomPanel.add(radioSortIDFamily);

        btnStatistic.setText("Sắp xếp ↕");
        stylePillButton(btnStatistic, new Color(0x4D, 0xC3, 0xC3)); // Tealish color from image
        btnStatistic.setPreferredSize(new Dimension(100, 30));
        btnStatistic.setFont(new Font("Segoe UI", Font.BOLD, 12));
        bottomPanel.add(btnStatistic);

        btnStatisticView.setText("Thống Kê");
        stylePillButton(btnStatisticView, COLOR_BLUE);
        btnStatisticView.setPreferredSize(new Dimension(100, 30));
        btnStatisticView.setFont(new Font("Segoe UI", Font.BOLD, 12));
        bottomPanel.add(btnStatisticView);

        contentPanel.add(bottomPanel, java.awt.BorderLayout.SOUTH);

        jPanelMain.add(contentPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 18));
        return l;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
    }

    private void styleRadioButton(JRadioButton radio) {
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        radio.setOpaque(false);
        radio.setCursor(new Cursor(Cursor.HAND_CURSOR));
        radio.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        radio.setBorderPainted(true);
    }

    private void styleSortButton(JButton btn, String text) {
        btn.setText(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setContentAreaFilled(false);
        btn.setBorder(null);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ================== CÁC HÀM XỬ LÝ (TƯƠNG TỰ BẢN CŨ CỦA BẠN) ==================
    public void showListLaborInfoResident(List<LaborInfoResident> list) {
        Object[][] data = new Object[list.size()][7];
        for (int i = 0; i < list.size(); i++) {
            data[i][0] = list.get(i).getId();
            data[i][1] = list.get(i).getAge();
            data[i][2] = list.get(i).getLaborAgeGroup();
            data[i][3] = list.get(i).getStatus();
            data[i][4] = list.get(i).getIDFamily();
            data[i][5] = list.get(i).getZone();
            data[i][6] = list.get(i).getNote();
        }
        tableLaborInfoResident.setModel(new DefaultTableModel(data, columnNames));
        tableLaborInfoResident.setDefaultRenderer(Object.class, new MyRenderer());
    }

    public void showCountListLaborInfoResident(List<LaborInfoResident> list) {
        FieldSum.setText(String.valueOf(list.size()));
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public LaborInfoResident getLaborInfoResidentInfo() {
        try {
            LaborInfoResident item = new LaborInfoResident();
            if (FieldId.getText() != null && !FieldId.getText().isEmpty()) {
                item.setId(Integer.parseInt(FieldId.getText()));
            }
            item.setAge(Integer.parseInt(FieldAge.getText()));
            item.setLaborAgeGroup(FieldLaborAgeGroup.getText());
            item.setStatus(FieldStatus.getText());
            item.setIDFamily(FieldIDFamily.getText());
            item.setZone(FieldZone.getText());
            item.setNote(FieldNote.getText());
            return item;
        } catch (Exception e) {
            showMessage("Lỗi dữ liệu đầu vào!");
        }
        return null;
    }

    public void clearLaborInfoResidentInfo() {
        FieldId.setText("");
        FieldAge.setText("");
        FieldLaborAgeGroup.setText("");
        FieldStatus.setText("");
        FieldIDFamily.setText("");
        FieldZone.setText("");
        FieldNote.setText("");

        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnAdd.setEnabled(true);
    }

    public void fillLaborInfoResidentFromSelectedRow(List<LaborInfoResident> list) {
        int row = tableLaborInfoResident.getSelectedRow();
        if (row >= 0) {
            int id = Integer.parseInt(tableLaborInfoResident.getModel().getValueAt(row, 0).toString());
            for (LaborInfoResident item : list) {
                if (item.getId() == id) {
                    FieldId.setText(String.valueOf(item.getId()));
                    FieldAge.setText(String.valueOf(item.getAge()));
                    FieldLaborAgeGroup.setText(item.getLaborAgeGroup());
                    FieldStatus.setText(item.getStatus());
                    FieldIDFamily.setText(item.getIDFamily());
                    FieldZone.setText(item.getZone());
                    FieldNote.setText(item.getNote());

                    btnEdit.setEnabled(true);
                    btnDelete.setEnabled(true);
                    btnAdd.setEnabled(false);
                    break;
                }
            }
        }
    }

    public void setListZone(List<String> list) {
        // No longer using JComboBox for Zone
    }

    public int getChooseSelectSort() {
        if (radioSortID.isSelected()) return 1;
        if (radioSortAge.isSelected()) return 2;
        if (radioSortIDFamily.isSelected()) return 3;
        return 0;
    }

    public void searchLaborInfoResidentInfo() {
        SearchDialog.setVisible(true);
    }

    public void cancelDialogSearchLaborInfoResidentInfo() {
        SearchDialog.setVisible(false);
    }

    public void cancelSearchLaborInfoResident() {
        FieldSearch.setText("");
        btnCancelSearch.setEnabled(false);
    }

    public int getChooseSelectSearch() {
        if (CheckBoxSearchIDFamily.isSelected()) return 1;
        if (CheckBoxSearchStatus.isSelected()) return 2;
        if (CheckBoxSearchLaborAgeGroup.isSelected()) return 3;
        return 0;
    }

    public String validateSearch() {
        return FieldSearch.getText().trim();
    }

    public String getFilterLaborAgeGroup() {
        return cbFilterLaborAgeGroup.getSelectedItem().toString();
    }

    // Show / hide statistic view
    public void displayStatisticView()
    {
        StatisticView.setVisible(true);
        LaborInfoResidentView.this.setVisible(false);
        StatisticView.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                StatisticView.dispose();
                System.exit(0);
            }
        });
    }

    public void underViewLaborInfoResident()
    {
        StatisticView.setVisible(false);
        LaborInfoResidentView.this.setVisible(true);
    }

    // Populate chart and table for statistics
    private void showStatisticChart(Map<String, Integer> countMap)
    {
        chart1.clear();
        int size1 = 18;
        if (tableStatistic.getRowCount() > 10)
        {
            size1 = size1 - (tableStatistic.getRowCount() - 10);
        }
        chart1.setFont(new Font("sansserif", Font.PLAIN, size1));
        Object[][] statistic = new Object[countMap.size()][2];
        int index = 0;
        for (Map.Entry<String, Integer> entry : countMap.entrySet())
        {
            chart1.addData(new ModelChart(entry.getKey(), new double[]{Double.valueOf(entry.getValue())}));
            statistic[index][0] = entry.getKey();
            statistic[index][1] = entry.getValue();
            index++;
        }
        tableStatistic.setModel(new DefaultTableModel(statistic, columnNames2));
        chart1.start();
    }

    public void showStatisticStatus(List<LaborInfoResident> list)
    {
        lblTable.setText("Thống kê số lượng theo tình trạng lao động");
        lblChart.setText("Biểu đồ thống kê theo tình trạng lao động");
        columnNames2 = new String[]{"Tình trạng lao động", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoResident item : list)
        {
            String key = item.getStatus();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    public void showStatisticLaborAgeGroup(List<LaborInfoResident> list)
    {
        lblTable.setText("Thống kê số lượng theo nhóm tuổi lao động");
        lblChart.setText("Biểu đồ thống kê theo nhóm tuổi lao động");
        columnNames2 = new String[]{"Nhóm tuổi lao động", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoResident item : list)
        {
            String key = item.getLaborAgeGroup();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    public void showStatisticZone(List<LaborInfoResident> list)
    {
        lblTable.setText("Thống kê số lượng theo khu/tổ dân cư");
        lblChart.setText("Biểu đồ thống kê theo khu/tổ dân cư");
        columnNames2 = new String[]{"Khu/Tổ dân cư", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoResident item : list)
        {
            String key = (item.getZone() == null || item.getZone().trim().isEmpty()) ? "Không rõ" : item.getZone();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    // Listeners
    public void addUndoListener(ActionListener al) { btnLaborInfoResidentUndo.addActionListener(al); }
    public void addAddLaborInfoResidentListener(ActionListener al) { btnAdd.addActionListener(al); }
    public void addEditLaborInfoResidentListener(ActionListener al) { btnEdit.addActionListener(al); }
    public void addDeleteLaborInfoResidentListener(ActionListener al) { btnDelete.addActionListener(al); }
    public void addClearListener(ActionListener al) { btnClear.addActionListener(al); }
    public void addSearchListener(ActionListener al) { btnSearch.addActionListener(al); }
    public void addSearchDialogListener(ActionListener al) { btnSearchDialog.addActionListener(al); }
    public void addCancelDialogListener(ActionListener al) { btnCancelDialog.addActionListener(al); }
    public void addCancelSearchLaborInfoResidentListener(ActionListener al) { btnCancelSearch.addActionListener(al); }
    public void addFilterLaborAgeGroupListener(ActionListener al) { cbFilterLaborAgeGroup.addActionListener(al); }
    // Event registration helpers for statistic buttons
    public void addStatisticListener(ActionListener listener)
    {
        btnStatisticView.addActionListener(listener);
    }

    public void addStatisticStatusListener(ActionListener listener)
    {
        btnStatisticStatus.addActionListener(listener);
    }

    public void addStatisticLaborAgeGroupListener(ActionListener listener)
    {
        btnStatisticLaborAgeGroup.addActionListener(listener);
    }

    public void addStatisticZoneListener(ActionListener listener)
    {
        btnStatisticZone.addActionListener(listener);
    }

    public void addStatisticUnderListener(ActionListener listener)
    {
        btnStatisticUnder.addActionListener(listener);
    }
    
    public void addSortLaborInfoResidentListener(ActionListener al) {
        btnStatistic.addActionListener(al);
    }

    public void addStatisticViewListener(ActionListener al) {
        btnStatisticView.addActionListener(al);
    }

    public void addListLaborInfoResidentSelectionListener(ListSelectionListener lsl) {
        tableLaborInfoResident.getSelectionModel().addListSelectionListener(lsl);
    }

    public static void main(String args[]) {
        try {
            // Tích hợp FlatLaf chuẩn Desktop hiện đại
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(LaborInfoResidentView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> {
            new LaborInfoResidentView().setVisible(true);
        });
    }

    // Variables declaration
    private javax.swing.ButtonGroup btnGroupSearch;
    private javax.swing.JDialog SearchDialog;
    private javax.swing.JPanel jPanelSearch;
    private javax.swing.JLabel jLabelSearchTitle;
    private javax.swing.JLabel jLabelSearchCriteria;
    private javax.swing.JCheckBox CheckBoxSearchIDFamily;
    private javax.swing.JLabel jLabelSearchIcon;
    private javax.swing.JCheckBox CheckBoxSearchStatus;
    private javax.swing.JCheckBox CheckBoxSearchLaborAgeGroup;
    private javax.swing.JLabel jLabelSearchContent;
    private javax.swing.JTextField FieldSearch;
    private javax.swing.JButton btnCancelDialog;
    private javax.swing.JButton btnSearchDialog;
    private javax.swing.JLabel jLabelSearchBg;

    private javax.swing.JFrame StatisticView;
    private javax.swing.JPanel panelChart;
    private javax.swing.JScrollPane ScrollPaneStatistic;
    private javax.swing.JTable tableStatistic;
    private javax.swing.JLabel lblTable;
    private com.raven.chart.Chart chart1;
    private javax.swing.JLabel lblChart;
    private javax.swing.JPanel jPanelStatisticSidebar;
    private javax.swing.JButton btnStatisticStatus;
    private javax.swing.JButton btnStatisticUnder;
    private javax.swing.JButton btnStatisticLaborAgeGroup;
    private javax.swing.JButton btnStatisticZone;

    private javax.swing.JPanel jPanelMain;
    private javax.swing.JPanel jPanelSidebar;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnCancelSearch;
    private javax.swing.JButton btnLaborInfoResidentUndo;

    private javax.swing.JLabel jLabelLogo;
    private javax.swing.JButton btnSortByIDFamily;
    private javax.swing.JButton btnSortByAge;
    private javax.swing.JButton btnSortByID;
    private javax.swing.JRadioButton radioSortID;
    private javax.swing.JRadioButton radioSortAge;
    private javax.swing.JRadioButton radioSortIDFamily;
    private javax.swing.ButtonGroup sortGroup;
    private javax.swing.JButton btnStatisticView;
    private javax.swing.JButton btnStatistic;
    private javax.swing.JLabel jLabelTitleTotal;
    private javax.swing.JTextField FieldSum;

    private javax.swing.JLabel jLabelID;
    private javax.swing.JTextField FieldId;
    private javax.swing.JLabel jLabelAge;
    private javax.swing.JTextField FieldAge;
    private javax.swing.JLabel jLabelLaborAgeGroup;
    private javax.swing.JTextField FieldLaborAgeGroup;
    private javax.swing.JLabel jLabelStatus;
    private javax.swing.JTextField FieldStatus;
    private javax.swing.JLabel jLabelIDFamily;
    private javax.swing.JTextField FieldIDFamily;
    private javax.swing.JLabel jLabelZone;
    private javax.swing.JTextField FieldZone;
    private javax.swing.JLabel jLabelNote;
    private javax.swing.JScrollPane jScrollPaneNote;
    private javax.swing.JTextArea FieldNote;
    private javax.swing.JLabel jLabelFilter;
    private javax.swing.JComboBox<String> cbFilterLaborAgeGroup;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JTable tableLaborInfoResident;
    private javax.swing.JLabel jLabelBg;
}