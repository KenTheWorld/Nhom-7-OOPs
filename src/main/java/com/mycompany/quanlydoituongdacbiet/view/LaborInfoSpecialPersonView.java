/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.view;

import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoSpecialPerson;
import com.raven.chart.Chart;
import com.raven.chart.ModelChart;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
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
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

/**
 * View quản lý LaborInfoSpecialPerson (thông tin lao động theo đối
 * tượng đặc biệt). Viết theo đúng phong cách/quy ước của ManagerView.java:
 * layout null, màu nút xanh đậm (0,0,102) chữ trắng font Times New
 * Roman, RoundedBorder cho nút, SearchDialog dùng JCheckBox +
 * ButtonGroup, sắp xếp dùng 2 nút riêng (theo ID / theo tuổi) —
 * đúng như addSortByIDListener/addSortByAgeListener của Controller.
 *
 * @author PC
 */
public class LaborInfoSpecialPersonView extends javax.swing.JFrame
{
    private String[] columnNames = new String[]{
        "ID", "Tuổi", "Nhóm tuổi lao động", "Tình trạng lao động", "CCCD đối tượng đặc biệt", "Ghi chú"
    };
    private static final String[] LABOR_AGE_GROUPS = new String[]{
        "Tất cả", "Dưới độ tuổi lao động", "Trong độ tuổi lao động", "Quá độ tuổi lao động"
    };
    private String[] columnNames2 = new String[]{"<none>", "Số lượng"};

    public LaborInfoSpecialPersonView()
    {
        initComponents();
        FieldId.setEditable(false);
        FieldId.setToolTipText("ID tự sinh khi thêm mới");
        btnAdd.setEnabled(true);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnCancelSearch.setEnabled(false);
        chart1.addLegend("Số lượng", new Color(0, 178, 238));
    }

    public class RoundedBorder implements Border
    {
        private int radius;

        RoundedBorder(int radius)
        {
            this.radius = radius;
        }

        public Insets getBorderInsets(Component c)
        {
            return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius);
        }

        public boolean isBorderOpaque()
        {
            return true;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height)
        {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents()
    {
        btnGroupSearch = new ButtonGroup();

        SearchDialog = new JDialog(this, true);
        jPanelSearch = new JPanel();
        jLabelSearchTitle = new JLabel();
        jLabelSearchContent = new JLabel();
        FieldSearch = new JTextField();
        jLabelSearchCriteria = new JLabel();
        CheckBoxSearchID = new JCheckBox();
        CheckBoxSearchStatus = new JCheckBox();
        CheckBoxSearchLaborAgeGroup = new JCheckBox();
        btnSearchDialog = new JButton();
        btnCancelDialog = new JButton();

        jPanelMain = new JPanel();
        jLabelTitle = new JLabel();
        jLabelId = new JLabel();
        FieldId = new JTextField();
        jLabelAge = new JLabel();
        FieldAge = new JTextField();
        jLabelLaborAgeGroup = new JLabel();
        FieldLaborAgeGroup = new JTextField();
        jLabelStatus = new JLabel();
        FieldStatus = new JTextField();
        jLabelIDSpecialPerson = new JLabel();
        FieldIDSpecialPerson = new JTextField();
        jLabelNote = new JLabel();
        FieldNote = new JTextField();
        btnAdd = new JButton();
        btnEdit = new JButton();
        btnDelete = new JButton();
        btnClear = new JButton();
        btnSearch = new JButton();
        btnCancelSearch = new JButton();
        btnLaborInfoSpecialPersonUndo = new JButton();
        btnSortByID = new JButton();
        btnSortByAge = new JButton();
        jLabelFilter = new JLabel();
        cbFilterLaborAgeGroup = new JComboBox<String>(LABOR_AGE_GROUPS);
        jLabelSum = new JLabel();
        FieldSum = new JTextField();
        jScrollPane1 = new JScrollPane();
        tableLaborInfoSpecialPerson = new JTable();

        StatisticView = new javax.swing.JFrame();
        panelChart = new JPanel();
        jPanelStatisticButtons = new JPanel();
        btnStatisticStatus = new JButton();
        btnStatisticLaborAgeGroup = new JButton();
        btnStatisticUnder = new JButton();
        lblStatisticTable = new JLabel();
        ScrollPaneStatistic = new JScrollPane();
        tableStatistic = new JTable();
        lblStatisticChart = new JLabel();
        chart1 = new Chart();
        btnStatistic = new JButton();

        // ================= SearchDialog =================
        SearchDialog.setTitle("Tìm kiếm thông tin lao động");
        SearchDialog.setResizable(false);
        SearchDialog.setSize(430, 340);
        SearchDialog.setLocationRelativeTo(this);

        jPanelSearch.setLayout(null);
        jPanelSearch.setBackground(new Color(240, 245, 255));

        jLabelSearchTitle.setFont(new Font("Times New Roman", Font.BOLD, 24));
        jLabelSearchTitle.setForeground(new Color(0, 0, 102));
        jLabelSearchTitle.setText("Tìm kiếm");
        jPanelSearch.add(jLabelSearchTitle);
        jLabelSearchTitle.setBounds(150, 20, 150, 30);

        jLabelSearchContent.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelSearchContent.setText("Nhập nội dung tìm kiếm:");
        jPanelSearch.add(jLabelSearchContent);
        jLabelSearchContent.setBounds(30, 70, 260, 25);

        FieldSearch.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        FieldSearch.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelSearch.add(FieldSearch);
        FieldSearch.setBounds(30, 100, 350, 35);

        jLabelSearchCriteria.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelSearchCriteria.setText("Chọn tiêu chí tìm kiếm:");
        jPanelSearch.add(jLabelSearchCriteria);
        jLabelSearchCriteria.setBounds(30, 150, 260, 25);

        btnGroupSearch.add(CheckBoxSearchID);
        CheckBoxSearchID.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        CheckBoxSearchID.setText("CCCD đối tượng đặc biệt");
        CheckBoxSearchID.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSearchID.setOpaque(false);
        jPanelSearch.add(CheckBoxSearchID);
        CheckBoxSearchID.setBounds(30, 180, 240, 25);

        btnGroupSearch.add(CheckBoxSearchStatus);
        CheckBoxSearchStatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        CheckBoxSearchStatus.setText("Tình trạng lao động");
        CheckBoxSearchStatus.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSearchStatus.setOpaque(false);
        jPanelSearch.add(CheckBoxSearchStatus);
        CheckBoxSearchStatus.setBounds(30, 210, 220, 25);

        btnGroupSearch.add(CheckBoxSearchLaborAgeGroup);
        CheckBoxSearchLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        CheckBoxSearchLaborAgeGroup.setText("Nhóm tuổi lao động");
        CheckBoxSearchLaborAgeGroup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSearchLaborAgeGroup.setOpaque(false);
        jPanelSearch.add(CheckBoxSearchLaborAgeGroup);
        CheckBoxSearchLaborAgeGroup.setBounds(30, 240, 220, 25);

        btnSearchDialog.setBackground(new Color(0, 0, 102));
        btnSearchDialog.setForeground(Color.WHITE);
        btnSearchDialog.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        btnSearchDialog.setText("Tìm kiếm");
        btnSearchDialog.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSearchDialog.setBorder(new RoundedBorder(20));
        btnSearchDialog.setOpaque(false);
        jPanelSearch.add(btnSearchDialog);
        btnSearchDialog.setBounds(60, 280, 140, 45);

        btnCancelDialog.setBackground(new Color(255, 255, 255));
        btnCancelDialog.setForeground(new Color(0, 0, 102));
        btnCancelDialog.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        btnCancelDialog.setText("Hủy");
        btnCancelDialog.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelDialog.setBorder(new RoundedBorder(20));
        jPanelSearch.add(btnCancelDialog);
        btnCancelDialog.setBounds(230, 280, 120, 45);

        SearchDialog.getContentPane().add(jPanelSearch);
        jPanelSearch.setBounds(0, 0, 420, 300);

        // ================= Main frame =================
        setTitle("Quản lý thông tin lao động - Đối tượng đặc biệt");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1050, 720);
        setLocationRelativeTo(null);

        getContentPane().setLayout(null);
        jPanelMain.setLayout(null);
        jPanelMain.setBackground(Color.WHITE);

        jLabelTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
        jLabelTitle.setForeground(new Color(0, 0, 102));
        jLabelTitle.setText("Quản lý thông tin lao động đối tượng đặc biệt");
        jPanelMain.add(jLabelTitle);
        jLabelTitle.setBounds(30, 15, 650, 40);

        jLabelId.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelId.setText("ID:");
        jPanelMain.add(jLabelId);
        jLabelId.setBounds(30, 70, 60, 25);

        FieldId.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldId.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldId);
        FieldId.setBounds(90, 68, 100, 30);

        jLabelAge.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelAge.setText("Tuổi:");
        jPanelMain.add(jLabelAge);
        jLabelAge.setBounds(210, 70, 60, 25);

        FieldAge.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldAge.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldAge);
        FieldAge.setBounds(260, 68, 100, 30);

        jLabelLaborAgeGroup.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelLaborAgeGroup.setText("Nhóm tuổi lao động:");
        jPanelMain.add(jLabelLaborAgeGroup);
        jLabelLaborAgeGroup.setBounds(390, 70, 190, 25);

        FieldLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldLaborAgeGroup.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldLaborAgeGroup);
        FieldLaborAgeGroup.setBounds(590, 68, 220, 30);

        jLabelStatus.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelStatus.setText("Tình trạng lao động:");
        jPanelMain.add(jLabelStatus);
        jLabelStatus.setBounds(30, 120, 190, 25);

        FieldStatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldStatus.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldStatus);
        FieldStatus.setBounds(220, 118, 220, 30);

        jLabelIDSpecialPerson.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelIDSpecialPerson.setText("CCCD đối tượng đặc biệt:");
        jPanelMain.add(jLabelIDSpecialPerson);
        jLabelIDSpecialPerson.setBounds(470, 120, 200, 25);

        FieldIDSpecialPerson.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldIDSpecialPerson.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldIDSpecialPerson);
        FieldIDSpecialPerson.setBounds(660, 118, 150, 30);

        jLabelNote.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelNote.setText("Ghi chú:");
        jPanelMain.add(jLabelNote);
        jLabelNote.setBounds(30, 170, 100, 25);

        FieldNote.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldNote.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldNote);
        FieldNote.setBounds(130, 168, 700, 30);

        int btnY = 220;
        int btnH = 40;
        btnAdd.setBackground(new Color(0, 0, 102));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnAdd.setText("Thêm");
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAdd.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnAdd);
        btnAdd.setBounds(30, btnY, 110, btnH);

        btnEdit.setBackground(new Color(0, 0, 102));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnEdit.setText("Sửa");
        btnEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEdit.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnEdit);
        btnEdit.setBounds(150, btnY, 110, btnH);

        btnDelete.setBackground(new Color(0, 0, 102));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnDelete.setText("Xóa");
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDelete.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnDelete);
        btnDelete.setBounds(270, btnY, 110, btnH);

        btnClear.setBackground(new Color(0, 0, 102));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnClear.setText("Làm mới");
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClear.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnClear);
        btnClear.setBounds(390, btnY, 110, btnH);

        btnSearch.setBackground(new Color(0, 0, 102));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnSearch.setText("Tìm kiếm");
        btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSearch.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnSearch);
        btnSearch.setBounds(510, btnY, 110, btnH);

        btnCancelSearch.setBackground(new Color(0, 0, 102));
        btnCancelSearch.setForeground(Color.WHITE);
        btnCancelSearch.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnCancelSearch.setText("Hủy tìm kiếm");
        btnCancelSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelSearch.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnCancelSearch);
        btnCancelSearch.setBounds(630, btnY, 140, btnH);

        btnLaborInfoSpecialPersonUndo.setBackground(new Color(0, 0, 102));
        btnLaborInfoSpecialPersonUndo.setForeground(Color.WHITE);
        btnLaborInfoSpecialPersonUndo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnLaborInfoSpecialPersonUndo.setText("Quay lại");
        btnLaborInfoSpecialPersonUndo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLaborInfoSpecialPersonUndo.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnLaborInfoSpecialPersonUndo);
        btnLaborInfoSpecialPersonUndo.setBounds(790, btnY, 110, btnH);

        btnSortByID.setBackground(new Color(0, 0, 102));
        btnSortByID.setForeground(Color.WHITE);
        btnSortByID.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        btnSortByID.setText("Sắp xếp theo ID");
        btnSortByID.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSortByID.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnSortByID);
        btnSortByID.setBounds(30, 275, 160, 35);

        btnSortByAge.setBackground(new Color(0, 0, 102));
        btnSortByAge.setForeground(Color.WHITE);
        btnSortByAge.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        btnSortByAge.setText("Sắp xếp theo tuổi");
        btnSortByAge.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSortByAge.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnSortByAge);
        btnSortByAge.setBounds(200, 275, 170, 35);

        jLabelFilter.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelFilter.setText("Lọc theo nhóm tuổi lao động:");
        jPanelMain.add(jLabelFilter);
        jLabelFilter.setBounds(420, 278, 260, 25);

        cbFilterLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        jPanelMain.add(cbFilterLaborAgeGroup);
        cbFilterLaborAgeGroup.setBounds(680, 275, 260, 30);

        btnStatistic.setBackground(new Color(0, 0, 102));
        btnStatistic.setForeground(Color.WHITE);
        btnStatistic.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        btnStatistic.setText("Thống kê");
        btnStatistic.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatistic.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnStatistic);
        btnStatistic.setBounds(30, 320, 180, 35);

        tableLaborInfoSpecialPerson.setModel(new DefaultTableModel(new Object[0][6], columnNames));
        jScrollPane1.setViewportView(tableLaborInfoSpecialPerson);
        jPanelMain.add(jScrollPane1);
        jScrollPane1.setBounds(30, 365, 950, 260);

        jLabelSum.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelSum.setText("Tổng số:");
        jPanelMain.add(jLabelSum);
        jLabelSum.setBounds(820, 635, 90, 25);

        FieldSum.setFont(new Font("Times New Roman", Font.BOLD, 16));
        FieldSum.setEditable(false);
        FieldSum.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.WHITE));
        jPanelMain.add(FieldSum);
        FieldSum.setBounds(910, 633, 70, 30);

        getContentPane().add(jPanelMain);
        jPanelMain.setBounds(0, 0, 1030, 690);

        // ================= StatisticView =================
        StatisticView.setTitle("Thống kê thông tin lao động - Đối tượng đặc biệt");
        StatisticView.setSize(1250, 600);
        StatisticView.setLocationRelativeTo(null);

        panelChart.setLayout(null);
        panelChart.setBackground(new Color(240, 245, 255));

        jPanelStatisticButtons.setLayout(null);
        jPanelStatisticButtons.setBackground(new Color(0, 102, 255));

        btnStatisticStatus.setBackground(new Color(0, 0, 102));
        btnStatisticStatus.setForeground(Color.WHITE);
        btnStatisticStatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticStatus.setText("Tình trạng lao động");
        btnStatisticStatus.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticStatus.setBorder(new RoundedBorder(15));
        jPanelStatisticButtons.add(btnStatisticStatus);
        btnStatisticStatus.setBounds(20, 40, 160, 44);

        btnStatisticLaborAgeGroup.setBackground(new Color(0, 0, 102));
        btnStatisticLaborAgeGroup.setForeground(Color.WHITE);
        btnStatisticLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticLaborAgeGroup.setText("Nhóm tuổi lao động");
        btnStatisticLaborAgeGroup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticLaborAgeGroup.setBorder(new RoundedBorder(15));
        jPanelStatisticButtons.add(btnStatisticLaborAgeGroup);
        btnStatisticLaborAgeGroup.setBounds(20, 100, 160, 44);

        btnStatisticUnder.setBackground(new Color(0, 0, 102));
        btnStatisticUnder.setForeground(Color.WHITE);
        btnStatisticUnder.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticUnder.setText("Quay lại");
        btnStatisticUnder.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticUnder.setBorder(new RoundedBorder(15));
        jPanelStatisticButtons.add(btnStatisticUnder);
        btnStatisticUnder.setBounds(20, 480, 160, 44);

        panelChart.add(jPanelStatisticButtons);
        jPanelStatisticButtons.setBounds(0, 0, 200, 600);

        lblStatisticTable.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lblStatisticTable.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatisticTable.setText("Thống kê số lượng");
        panelChart.add(lblStatisticTable);
        lblStatisticTable.setBounds(220, 15, 430, 30);

        tableStatistic.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        tableStatistic.setModel(new DefaultTableModel(
            new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, columnNames2));
        tableStatistic.setRowHeight(30);
        ScrollPaneStatistic.setViewportView(tableStatistic);
        panelChart.add(ScrollPaneStatistic);
        ScrollPaneStatistic.setBounds(220, 55, 430, 490);

        lblStatisticChart.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lblStatisticChart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatisticChart.setText("Biểu đồ");
        panelChart.add(lblStatisticChart);
        lblStatisticChart.setBounds(670, 15, 550, 30);

        chart1.setFont(new Font("sansserif", Font.PLAIN, 16));
        panelChart.add(chart1);
        chart1.setBounds(670, 55, 550, 490);

        StatisticView.getContentPane().add(panelChart);
        panelChart.setBounds(0, 0, 1250, 600);
    }

    // ===================== Đăng ký sự kiện =====================

    public void addAddLaborInfoSpecialPersonListener(ActionListener listener)
    {
        btnAdd.addActionListener(listener);
    }

    public void addEditLaborInfoSpecialPersonListener(ActionListener listener)
    {
        btnEdit.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener)
    {
        btnClear.addActionListener(listener);
    }

    public void addDeleteLaborInfoSpecialPersonListener(ActionListener listener)
    {
        btnDelete.addActionListener(listener);
    }

    public void addListLaborInfoSpecialPersonSelectionListener(ListSelectionListener listener)
    {
        tableLaborInfoSpecialPerson.getSelectionModel().addListSelectionListener(listener);
    }

    public void addSortByIDListener(ActionListener listener)
    {
        btnSortByID.addActionListener(listener);
    }

    public void addSortByAgeListener(ActionListener listener)
    {
        btnSortByAge.addActionListener(listener);
    }

    public void addStatisticListener(ActionListener listener)
    {
        btnStatistic.addActionListener(listener);
    }

    public void addStatisticStatusListener(ActionListener listener)
    {
        btnStatisticStatus.addActionListener(listener);
    }

    public void addStatisticLaborAgeGroupListener(ActionListener listener)
    {
        btnStatisticLaborAgeGroup.addActionListener(listener);
    }

    public void addStatisticUnderListener(ActionListener listener)
    {
        btnStatisticUnder.addActionListener(listener);
    }

    public void addSearchListener(ActionListener listener)
    {
        btnSearch.addActionListener(listener);
    }

    public void addSearchDialogListener(ActionListener listener)
    {
        btnSearchDialog.addActionListener(listener);
    }

    public void addCancelSearchLaborInfoSpecialPersonListener(ActionListener listener)
    {
        btnCancelSearch.addActionListener(listener);
    }

    public void addFilterLaborAgeGroupListener(ActionListener listener)
    {
        cbFilterLaborAgeGroup.addActionListener(listener);
    }

    public String getFilterLaborAgeGroup()
    {
        Object selected = cbFilterLaborAgeGroup.getSelectedItem();
        return selected == null ? "Tất cả" : selected.toString();
    }

    public void addCancelDialogListener(ActionListener listener)
    {
        btnCancelDialog.addActionListener(listener);
    }

    public void addUndoListener(ActionListener listener)
    {
        btnLaborInfoSpecialPersonUndo.addActionListener(listener);
    }

    // ===================== Hiển thị / lấy dữ liệu =====================

    public void showListLaborInfoSpecialPerson(List<LaborInfoSpecialPerson> list)
    {
        int size = list.size();
        Object[][] data = new Object[size][6];
        for (int i = 0; i < size; i++)
        {
            data[i][0] = list.get(i).getId();
            data[i][1] = list.get(i).getAge();
            data[i][2] = list.get(i).getLaborAgeGroup();
            data[i][3] = list.get(i).getStatus();
            data[i][4] = list.get(i).getIDSpecialPerson();
            data[i][5] = list.get(i).getNote();
        }
        tableLaborInfoSpecialPerson.setModel(new DefaultTableModel(data, columnNames));
    }

    public void showCountListLaborInfoSpecialPerson(List<LaborInfoSpecialPerson> list)
    {
        FieldSum.setText(String.valueOf(list.size()));
    }

    // ===================== Thống kê =====================

    public void displayStatisticView()
    {
        StatisticView.setVisible(true);
        LaborInfoSpecialPersonView.this.setVisible(false);
        StatisticView.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                StatisticView.dispose();
                System.exit(0);
            }
        });
    }

    public void underViewLaborInfoSpecialPerson()
    {
        StatisticView.setVisible(false);
        LaborInfoSpecialPersonView.this.setVisible(true);
    }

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

    public void showStatisticStatus(List<LaborInfoSpecialPerson> list)
    {
        lblStatisticTable.setText("Thống kê số lượng theo tình trạng lao động");
        lblStatisticChart.setText("Biểu đồ thống kê theo tình trạng lao động");
        columnNames2 = new String[]{"Tình trạng lao động", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoSpecialPerson item : list)
        {
            String key = item.getStatus();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    public void showStatisticLaborAgeGroup(List<LaborInfoSpecialPerson> list)
    {
        lblStatisticTable.setText("Thống kê số lượng theo nhóm tuổi lao động");
        lblStatisticChart.setText("Biểu đồ thống kê theo nhóm tuổi lao động");
        columnNames2 = new String[]{"Nhóm tuổi lao động", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoSpecialPerson item : list)
        {
            String key = item.getLaborAgeGroup();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    public LaborInfoSpecialPerson getLaborInfoSpecialPersonInfo()
    {
        if (!validateAge() || !validateLaborAgeGroup() || !validateStatus() || !validateIDSpecialPerson())
        {
            return null;
        }
        try
        {
            // id tự sinh khi thêm mới; khi sửa, id đã được điền sẵn qua fillLaborInfoSpecialPersonFromSelectedRow()
            int id = 0;
            String idText = FieldId.getText();
            if (idText != null && !idText.trim().isEmpty())
            {
                id = Integer.parseInt(idText.trim());
            }
            int age = Integer.parseInt(FieldAge.getText().trim());
            String laborAgeGroup = FieldLaborAgeGroup.getText().trim();
            String status = FieldStatus.getText().trim();
            String idSpecialPerson = FieldIDSpecialPerson.getText().trim();
            String note = FieldNote.getText().trim();
            return new LaborInfoSpecialPerson(id, age, laborAgeGroup, status, idSpecialPerson, note);
        }
        catch (Exception e)
        {
            showMessage(e.getMessage());
        }
        return null;
    }

    private boolean validateAge()
    {
        String ageText = FieldAge.getText();
        if (ageText == null || "".equals(ageText.trim()) || !ageText.trim().matches("\\d+"))
        {
            FieldAge.requestFocus();
            showMessage("Tuổi không hợp lệ!");
            return false;
        }
        return true;
    }

    private boolean validateLaborAgeGroup()
    {
        if (FieldLaborAgeGroup.getText() == null || "".equals(FieldLaborAgeGroup.getText().trim()))
        {
            FieldLaborAgeGroup.requestFocus();
            showMessage("Nhóm tuổi lao động không được trống!");
            return false;
        }
        return true;
    }

    private boolean validateStatus()
    {
        if (FieldStatus.getText() == null || "".equals(FieldStatus.getText().trim()))
        {
            FieldStatus.requestFocus();
            showMessage("Tình trạng lao động không được trống!");
            return false;
        }
        return true;
    }

    private boolean validateIDSpecialPerson()
    {
        String cccd = FieldIDSpecialPerson.getText();
        if (cccd == null || "".equals(cccd.trim()))
        {
            FieldIDSpecialPerson.requestFocus();
            showMessage("CCCD đối tượng đặc biệt không được trống!");
            return false;
        }
        if (!cccd.trim().matches("\\d{12}"))
        {
            FieldIDSpecialPerson.requestFocus();
            showMessage("CCCD đối tượng đặc biệt không hợp lệ, phải gồm đúng 12 chữ số!");
            return false;
        }
        return true;
    }

    public void fillLaborInfoSpecialPersonFromSelectedRow()
    {
        int row = tableLaborInfoSpecialPerson.getSelectedRow();
        if (row >= 0)
        {
            FieldId.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 0).toString());
            FieldAge.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 1).toString());
            FieldLaborAgeGroup.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 2).toString());
            FieldStatus.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 3).toString());
            FieldIDSpecialPerson.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 4).toString());
            FieldNote.setText(tableLaborInfoSpecialPerson.getModel().getValueAt(row, 5).toString());
            // enable Edit và Delete
            btnEdit.setEnabled(true);
            btnDelete.setEnabled(true);
            // disable Add
            btnAdd.setEnabled(false);
        }
    }

    public void clearLaborInfoSpecialPersonInfo()
    {
        FieldId.setText("");
        FieldAge.setText("");
        FieldLaborAgeGroup.setText("");
        FieldStatus.setText("");
        FieldIDSpecialPerson.setText("");
        FieldNote.setText("");
        tableLaborInfoSpecialPerson.clearSelection();
        // disable Edit, Delete
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        // enable Add
        btnAdd.setEnabled(true);
    }

    public void showMessage(String message)
    {
        JOptionPane.showMessageDialog(this, message);
    }

    // ===================== Tìm kiếm =====================

    public void searchLaborInfoSpecialPersonInfo()
    {
        FieldSearch.setText("");
        SearchDialog.setVisible(true);
    }

    public void cancelDialogSearchLaborInfoSpecialPersonInfo()
    {
        SearchDialog.setVisible(false);
    }

    public int getChooseSelectSearch()
    {
        if (CheckBoxSearchID.isSelected())
        {
            return 1;
        }
        else if (CheckBoxSearchStatus.isSelected())
        {
            return 2;
        }
        else if (CheckBoxSearchLaborAgeGroup.isSelected())
        {
            return 3;
        }
        return 0;
    }

    public String validateSearch()
    {
        String search = FieldSearch.getText();
        if (search == null || "".equals(search.trim()))
        {
            FieldSearch.requestFocus();
            showMessage("Nội dung tìm kiếm không hợp lệ!");
            return "";
        }
        btnCancelSearch.setEnabled(true);
        SearchDialog.setVisible(false);
        btnAdd.setEnabled(false);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnClear.setEnabled(false);
        btnSearch.setEnabled(false);
        return search;
    }

    public void cancelSearchLaborInfoSpecialPerson()
    {
        String id = FieldId.getText();
        btnCancelSearch.setEnabled(false);
        btnSearch.setEnabled(true);
        btnClear.setEnabled(true);
        if (id == null || "".equals(id.trim()))
        {
            btnAdd.setEnabled(true);
            btnEdit.setEnabled(false);
            btnDelete.setEnabled(false);
        }
        else
        {
            btnAdd.setEnabled(false);
            btnEdit.setEnabled(true);
            btnDelete.setEnabled(true);
        }
    }

    // Variables declaration
    private ButtonGroup btnGroupSearch;

    private JDialog SearchDialog;
    private JPanel jPanelSearch;
    private JLabel jLabelSearchTitle;
    private JLabel jLabelSearchContent;
    private JTextField FieldSearch;
    private JLabel jLabelSearchCriteria;
    private JCheckBox CheckBoxSearchID;
    private JCheckBox CheckBoxSearchStatus;
    private JCheckBox CheckBoxSearchLaborAgeGroup;
    private JButton btnSearchDialog;
    private JButton btnCancelDialog;

    private JPanel jPanelMain;
    private JLabel jLabelTitle;
    private JLabel jLabelId;
    private JTextField FieldId;
    private JLabel jLabelAge;
    private JTextField FieldAge;
    private JLabel jLabelLaborAgeGroup;
    private JTextField FieldLaborAgeGroup;
    private JLabel jLabelStatus;
    private JTextField FieldStatus;
    private JLabel jLabelIDSpecialPerson;
    private JTextField FieldIDSpecialPerson;
    private JLabel jLabelNote;
    private JTextField FieldNote;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnCancelSearch;
    private JButton btnLaborInfoSpecialPersonUndo;
    private JButton btnSortByID;
    private JButton btnSortByAge;
    private JLabel jLabelFilter;
    private JComboBox<String> cbFilterLaborAgeGroup;
    private JLabel jLabelSum;
    private JTextField FieldSum;
    private JScrollPane jScrollPane1;
    private JTable tableLaborInfoSpecialPerson;

    private javax.swing.JFrame StatisticView;
    private JPanel panelChart;
    private JPanel jPanelStatisticButtons;
    private JButton btnStatisticStatus;
    private JButton btnStatisticLaborAgeGroup;
    private JButton btnStatisticUnder;
    private JLabel lblStatisticTable;
    private JScrollPane ScrollPaneStatistic;
    private JTable tableStatistic;
    private JLabel lblStatisticChart;
    private Chart chart1;
    private JButton btnStatistic;
}
