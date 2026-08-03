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
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * View quản lý LaborInfoResident (thông tin lao động theo hộ dân cư).
 * Viết theo đúng phong cách/quy ước của ResidentView.java: layout null
 * (tọa độ tuyệt đối), màu nút xanh đậm (0,0,102) chữ trắng font Times
 * New Roman, RoundedBorder cho nút, SearchDialog dùng JCheckBox +
 * ButtonGroup (không phải combo box), sắp xếp cũng dùng JCheckBox +
 * ButtonGroup + 1 nút "Sắp xếp" (giống ResidentView, khác ManagerView).
 *
 * @author PC
 */
public class LaborInfoResidentView extends javax.swing.JFrame
{
    private String[] columnNames = new String[]{
        "ID", "Tuổi", "Nhóm tuổi lao động", "Tình trạng lao động", "Mã hộ gia đình", "Khu/Tổ dân cư", "Ghi chú"
    };
    private static final String[] LABOR_AGE_GROUPS = new String[]{
        "Tất cả", "Dưới độ tuổi lao động", "Trong độ tuổi lao động", "Quá độ tuổi lao động"
    };
    private String[] columnNames2 = new String[]{"<none>", "Số lượng"};

    public LaborInfoResidentView()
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
        btnGroupSort = new ButtonGroup();
        btnGroupSearch = new ButtonGroup();

        SearchDialog = new JDialog(this, true);
        jPanelSearch = new JPanel();
        jLabelSearchTitle = new JLabel();
        jLabelSearchContent = new JLabel();
        FieldSearch = new JTextField();
        jLabelSearchCriteria = new JLabel();
        CheckBoxSearchIDFamily = new JCheckBox();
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
        jLabelIDFamily = new JLabel();
        FieldIDFamily = new JTextField();
        jLabelZone = new JLabel();
        FieldZone = new JComboBox<String>();
        jLabelNote = new JLabel();
        FieldNote = new JTextField();
        btnAdd = new JButton();
        btnEdit = new JButton();
        btnDelete = new JButton();
        btnClear = new JButton();
        btnSearch = new JButton();
        btnCancelSearch = new JButton();
        btnLaborInfoResidentUndo = new JButton();
        jLabelSort = new JLabel();
        CheckBoxSortID = new JCheckBox();
        CheckBoxSortAge = new JCheckBox();
        CheckBoxSortIDFamily = new JCheckBox();
        btnSort = new JButton();
        jLabelFilter = new JLabel();
        cbFilterLaborAgeGroup = new JComboBox<String>(LABOR_AGE_GROUPS);
        jLabelSum = new JLabel();
        FieldSum = new JTextField();
        jScrollPane1 = new JScrollPane();
        tableLaborInfoResident = new JTable();

        StatisticView = new javax.swing.JFrame();
        panelChart = new JPanel();
        jPanelStatisticButtons = new JPanel();
        btnStatisticStatus = new JButton();
        btnStatisticLaborAgeGroup = new JButton();
        btnStatisticZone = new JButton();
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

        btnGroupSearch.add(CheckBoxSearchIDFamily);
        CheckBoxSearchIDFamily.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        CheckBoxSearchIDFamily.setText("Mã hộ gia đình");
        CheckBoxSearchIDFamily.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSearchIDFamily.setOpaque(false);
        jPanelSearch.add(CheckBoxSearchIDFamily);
        CheckBoxSearchIDFamily.setBounds(30, 180, 180, 25);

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
        setTitle("Quản lý thông tin lao động - Cư dân");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1050, 730);
        setLocationRelativeTo(null);

        getContentPane().setLayout(null);
        jPanelMain.setLayout(null);
        jPanelMain.setBackground(Color.WHITE);

        jLabelTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
        jLabelTitle.setForeground(new Color(0, 0, 102));
        jLabelTitle.setText("Quản lý thông tin lao động theo hộ dân cư");
        jPanelMain.add(jLabelTitle);
        jLabelTitle.setBounds(30, 15, 600, 40);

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

        jLabelIDFamily.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelIDFamily.setText("Mã hộ gia đình:");
        jPanelMain.add(jLabelIDFamily);
        jLabelIDFamily.setBounds(470, 120, 150, 25);

        FieldIDFamily.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldIDFamily.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldIDFamily);
        FieldIDFamily.setBounds(610, 118, 200, 30);

        jLabelZone.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelZone.setText("Khu/Tổ dân cư:");
        jPanelMain.add(jLabelZone);
        jLabelZone.setBounds(30, 170, 160, 25);

        FieldZone.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldZone.setEditable(true);
        FieldZone.setToolTipText("Chọn khu/tổ có sẵn hoặc gõ tên khu/tổ mới. Ví dụ: Khu A, Tổ 3");
        jPanelMain.add(FieldZone);
        FieldZone.setBounds(200, 168, 220, 30);

        jLabelNote.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelNote.setText("Ghi chú:");
        jPanelMain.add(jLabelNote);
        jLabelNote.setBounds(30, 220, 100, 25);

        FieldNote.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        FieldNote.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 0, 102)));
        jPanelMain.add(FieldNote);
        FieldNote.setBounds(130, 218, 700, 30);

        int btnY = 270;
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

        btnLaborInfoResidentUndo.setBackground(new Color(0, 0, 102));
        btnLaborInfoResidentUndo.setForeground(Color.WHITE);
        btnLaborInfoResidentUndo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnLaborInfoResidentUndo.setText("Quay lại");
        btnLaborInfoResidentUndo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLaborInfoResidentUndo.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnLaborInfoResidentUndo);
        btnLaborInfoResidentUndo.setBounds(790, btnY, 110, btnH);

        jLabelSort.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelSort.setText("Chọn tiêu chí sắp xếp:");
        jPanelMain.add(jLabelSort);
        jLabelSort.setBounds(30, 325, 220, 25);

        btnGroupSort.add(CheckBoxSortID);
        CheckBoxSortID.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        CheckBoxSortID.setText("Theo ID");
        CheckBoxSortID.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSortID.setOpaque(false);
        jPanelMain.add(CheckBoxSortID);
        CheckBoxSortID.setBounds(260, 325, 110, 25);

        btnGroupSort.add(CheckBoxSortAge);
        CheckBoxSortAge.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        CheckBoxSortAge.setText("Theo tuổi");
        CheckBoxSortAge.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSortAge.setOpaque(false);
        jPanelMain.add(CheckBoxSortAge);
        CheckBoxSortAge.setBounds(380, 325, 120, 25);

        btnGroupSort.add(CheckBoxSortIDFamily);
        CheckBoxSortIDFamily.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        CheckBoxSortIDFamily.setText("Theo hộ gia đình");
        CheckBoxSortIDFamily.setCursor(new Cursor(Cursor.HAND_CURSOR));
        CheckBoxSortIDFamily.setOpaque(false);
        jPanelMain.add(CheckBoxSortIDFamily);
        CheckBoxSortIDFamily.setBounds(510, 325, 170, 25);

        btnSort.setBackground(new Color(0, 0, 102));
        btnSort.setForeground(Color.WHITE);
        btnSort.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        btnSort.setText("Sắp xếp");
        btnSort.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSort.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnSort);
        btnSort.setBounds(700, 320, 110, 35);

        btnStatistic.setBackground(new Color(0, 0, 102));
        btnStatistic.setForeground(Color.WHITE);
        btnStatistic.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        btnStatistic.setText("Thống kê");
        btnStatistic.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatistic.setBorder(new RoundedBorder(15));
        jPanelMain.add(btnStatistic);
        btnStatistic.setBounds(830, 320, 150, 35);

        jLabelFilter.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelFilter.setText("Lọc theo nhóm tuổi lao động:");
        jPanelMain.add(jLabelFilter);
        jLabelFilter.setBounds(30, 370, 280, 25);

        cbFilterLaborAgeGroup.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        jPanelMain.add(cbFilterLaborAgeGroup);
        cbFilterLaborAgeGroup.setBounds(310, 367, 280, 30);

        tableLaborInfoResident.setModel(new DefaultTableModel(new Object[0][7], columnNames));
        jScrollPane1.setViewportView(tableLaborInfoResident);
        jPanelMain.add(jScrollPane1);
        jScrollPane1.setBounds(30, 410, 950, 220);

        jLabelSum.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jLabelSum.setText("Tổng số:");
        jPanelMain.add(jLabelSum);
        jLabelSum.setBounds(820, 645, 90, 25);

        FieldSum.setFont(new Font("Times New Roman", Font.BOLD, 16));
        FieldSum.setEditable(false);
        FieldSum.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.WHITE));
        jPanelMain.add(FieldSum);
        FieldSum.setBounds(910, 643, 70, 30);

        getContentPane().add(jPanelMain);
        jPanelMain.setBounds(0, 0, 1030, 700);

        // ================= StatisticView =================
        StatisticView.setTitle("Thống kê thông tin lao động - Cư dân");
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

        btnStatisticZone.setBackground(new Color(0, 0, 102));
        btnStatisticZone.setForeground(Color.WHITE);
        btnStatisticZone.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        btnStatisticZone.setText("Khu/Tổ dân cư");
        btnStatisticZone.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStatisticZone.setBorder(new RoundedBorder(15));
        jPanelStatisticButtons.add(btnStatisticZone);
        btnStatisticZone.setBounds(20, 160, 160, 44);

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

        // Tự động phân loại nhóm tuổi lao động khi nhập tuổi
        FieldLaborAgeGroup.setEditable(false);
        FieldAge.getDocument().addDocumentListener(new DocumentListener()
        {
            public void insertUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
            public void removeUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
            public void changedUpdate(DocumentEvent e) { updateLaborAgeGroup(); }
        });
    }

    /**
     * Tự động xác định nhóm tuổi lao động dựa vào FieldAge và điền vào
     * FieldLaborAgeGroup.
     * &lt; 15: Dưới độ tuổi lao động
     * 15 - 60: Trong độ tuổi lao động
     * &gt; 60: Quá độ tuổi lao động
     */
    private void updateLaborAgeGroup()
    {
        String ageText = FieldAge.getText().trim();
        if (ageText.isEmpty() || !ageText.matches("\\d+"))
        {
            FieldLaborAgeGroup.setText("");
            return;
        }
        int age = Integer.parseInt(ageText);
        String group;
        if (age < 15)
        {
            group = "Dưới độ tuổi lao động";
        }
        else if (age <= 60)
        {
            group = "Trong độ tuổi lao động";
        }
        else
        {
            group = "Quá độ tuổi lao động";
        }
        FieldLaborAgeGroup.setText(group);
    }

    // ===================== Đăng ký sự kiện =====================

    public void addUndoListener(ActionListener listener)
    {
        btnLaborInfoResidentUndo.addActionListener(listener);
    }

    public void addAddLaborInfoResidentListener(ActionListener listener)
    {
        btnAdd.addActionListener(listener);
    }

    public void addListLaborInfoResidentSelectionListener(ListSelectionListener listener)
    {
        tableLaborInfoResident.getSelectionModel().addListSelectionListener(listener);
    }

    public void addEditLaborInfoResidentListener(ActionListener listener)
    {
        btnEdit.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener)
    {
        btnClear.addActionListener(listener);
    }

    public void addDeleteLaborInfoResidentListener(ActionListener listener)
    {
        btnDelete.addActionListener(listener);
    }

    public void addSortLaborInfoResidentListener(ActionListener listener)
    {
        btnSort.addActionListener(listener);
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

    public void addStatisticZoneListener(ActionListener listener)
    {
        btnStatisticZone.addActionListener(listener);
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

    public void addCancelSearchLaborInfoResidentListener(ActionListener listener)
    {
        btnCancelSearch.addActionListener(listener);
    }

    public void addFilterLaborAgeGroupListener(ActionListener listener)
    {
        cbFilterLaborAgeGroup.addActionListener(listener);
    }

    /**
     * Nạp danh sách khu/tổ dân cư (không trùng lặp) vào combo box FieldZone
     * để người dùng chọn thay vì phải gõ tay. Vẫn có thể gõ mới nếu khu/tổ
     * chưa có trong danh sách (combo box editable).
     */
    public void setListZone(List<String> zones)
    {
        Object current = FieldZone.getEditor().getItem();
        FieldZone.removeAllItems();
        FieldZone.addItem("");
        if (zones != null)
        {
            for (String zone : zones)
            {
                FieldZone.addItem(zone);
            }
        }
        if (current != null)
        {
            FieldZone.getEditor().setItem(current);
        }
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

    // ===================== Hiển thị / lấy dữ liệu =====================

    public void showListLaborInfoResident(List<LaborInfoResident> list)
    {
        int size = list.size();
        Object[][] data = new Object[size][7];
        for (int i = 0; i < size; i++)
        {
            data[i][0] = list.get(i).getId();
            data[i][1] = list.get(i).getAge();
            data[i][2] = list.get(i).getLaborAgeGroup();
            data[i][3] = list.get(i).getStatus();
            data[i][4] = list.get(i).getIDFamily();
            data[i][5] = list.get(i).getZone();
            data[i][6] = list.get(i).getNote();
        }
        tableLaborInfoResident.setModel(new DefaultTableModel(data, columnNames));
    }

    public void showCountListLaborInfoResident(List<LaborInfoResident> list)
    {
        FieldSum.setText(String.valueOf(list.size()));
    }

    // ===================== Thống kê =====================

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
        lblStatisticTable.setText("Thống kê số lượng theo tình trạng lao động");
        lblStatisticChart.setText("Biểu đồ thống kê theo tình trạng lao động");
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
        lblStatisticTable.setText("Thống kê số lượng theo nhóm tuổi lao động");
        lblStatisticChart.setText("Biểu đồ thống kê theo nhóm tuổi lao động");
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
        lblStatisticTable.setText("Thống kê số lượng theo khu/tổ dân cư");
        lblStatisticChart.setText("Biểu đồ thống kê theo khu/tổ dân cư");
        columnNames2 = new String[]{"Khu/Tổ dân cư", "Số lượng"};
        Map<String, Integer> countMap = new HashMap<String, Integer>();
        for (LaborInfoResident item : list)
        {
            String key = (item.getZone() == null || item.getZone().trim().isEmpty()) ? "Không rõ" : item.getZone();
            countMap.put(key, countMap.containsKey(key) ? countMap.get(key) + 1 : 1);
        }
        showStatisticChart(countMap);
    }

    public LaborInfoResident getLaborInfoResidentInfo()
    {
        if (!validateAge() || !validateLaborAgeGroup() || !validateStatus() || !validateIDFamily())
        {
            return null;
        }
        try
        {
            // id tự sinh khi thêm mới; khi sửa, id đã được điền sẵn qua fillLaborInfoResidentFromSelectedRow()
            int id = 0;
            String idText = FieldId.getText();
            if (idText != null && !idText.trim().isEmpty())
            {
                id = Integer.parseInt(idText.trim());
            }
            int age = Integer.parseInt(FieldAge.getText().trim());
            String laborAgeGroup = FieldLaborAgeGroup.getText().trim();
            String status = FieldStatus.getText().trim();
            String idFamily = FieldIDFamily.getText().trim();
            Object zoneEntered = FieldZone.getEditor().getItem();
            String zone = zoneEntered == null ? "" : zoneEntered.toString().trim();
            String note = FieldNote.getText().trim();
            return new LaborInfoResident(id, age, laborAgeGroup, status, idFamily, zone, note);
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

    private boolean validateIDFamily()
    {
        if (FieldIDFamily.getText() == null || "".equals(FieldIDFamily.getText().trim()))
        {
            FieldIDFamily.requestFocus();
            showMessage("Mã hộ gia đình không được trống!");
            return false;
        }
        return true;
    }

    public void fillLaborInfoResidentFromSelectedRow(List<LaborInfoResident> list)
    {
        int row = tableLaborInfoResident.getSelectedRow();
        if (row >= 0)
        {
            int id = Integer.parseInt(tableLaborInfoResident.getModel().getValueAt(row, 0).toString());
            LaborInfoResident selected = findLaborInfoResidentByID(list, id);
            if (selected != null)
            {
                FieldId.setText(String.valueOf(selected.getId()));
                FieldAge.setText(String.valueOf(selected.getAge()));
                FieldLaborAgeGroup.setText(selected.getLaborAgeGroup());
                FieldStatus.setText(selected.getStatus());
                FieldIDFamily.setText(selected.getIDFamily());
                FieldZone.setSelectedItem(selected.getZone());
                FieldNote.setText(selected.getNote());
                // enable Edit và Delete
                btnEdit.setEnabled(true);
                btnDelete.setEnabled(true);
                // disable Add
                btnAdd.setEnabled(false);
            }
        }
    }

    private LaborInfoResident findLaborInfoResidentByID(List<LaborInfoResident> list, int id)
    {
        for (LaborInfoResident item : list)
        {
            if (item.getId() == id)
            {
                return item;
            }
        }
        return null;
    }

    public void clearLaborInfoResidentInfo()
    {
        FieldId.setText("");
        FieldAge.setText("");
        FieldLaborAgeGroup.setText("");
        FieldStatus.setText("");
        FieldIDFamily.setText("");
        FieldZone.setSelectedItem("");
        FieldNote.setText("");
        tableLaborInfoResident.clearSelection();
        // disable Edit, Delete
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        // enable Add
        btnAdd.setEnabled(true);
    }

    public int getChooseSelectSort()
    {
        if (CheckBoxSortID.isSelected())
        {
            return 1;
        }
        else if (CheckBoxSortAge.isSelected())
        {
            return 2;
        }
        else if (CheckBoxSortIDFamily.isSelected())
        {
            return 3;
        }
        return 0;
    }

    public void showMessage(String message)
    {
        JOptionPane.showMessageDialog(this, message);
    }

    // ===================== Tìm kiếm =====================

    public void searchLaborInfoResidentInfo()
    {
        FieldSearch.setText("");
        SearchDialog.setVisible(true);
    }

    public void cancelDialogSearchLaborInfoResidentInfo()
    {
        SearchDialog.setVisible(false);
    }

    public int getChooseSelectSearch()
    {
        if (CheckBoxSearchIDFamily.isSelected())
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

    public void cancelSearchLaborInfoResident()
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
    private ButtonGroup btnGroupSort;
    private ButtonGroup btnGroupSearch;

    private JDialog SearchDialog;
    private JPanel jPanelSearch;
    private JLabel jLabelSearchTitle;
    private JLabel jLabelSearchContent;
    private JTextField FieldSearch;
    private JLabel jLabelSearchCriteria;
    private JCheckBox CheckBoxSearchIDFamily;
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
    private JLabel jLabelIDFamily;
    private JTextField FieldIDFamily;
    private JLabel jLabelZone;
    private JComboBox<String> FieldZone;
    private JLabel jLabelNote;
    private JTextField FieldNote;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnCancelSearch;
    private JButton btnLaborInfoResidentUndo;
    private JLabel jLabelSort;
    private JCheckBox CheckBoxSortID;
    private JCheckBox CheckBoxSortAge;
    private JCheckBox CheckBoxSortIDFamily;
    private JButton btnSort;
    private JLabel jLabelFilter;
    private JComboBox<String> cbFilterLaborAgeGroup;
    private JLabel jLabelSum;
    private JTextField FieldSum;
    private JScrollPane jScrollPane1;
    private JTable tableLaborInfoResident;

    private javax.swing.JFrame StatisticView;
    private JPanel panelChart;
    private JPanel jPanelStatisticButtons;
    private JButton btnStatisticStatus;
    private JButton btnStatisticLaborAgeGroup;
    private JButton btnStatisticZone;
    private JButton btnStatisticUnder;
    private JLabel lblStatisticTable;
    private JScrollPane ScrollPaneStatistic;
    private JTable tableStatistic;
    private JLabel lblStatisticChart;
    private Chart chart1;
    private JButton btnStatistic;
}
