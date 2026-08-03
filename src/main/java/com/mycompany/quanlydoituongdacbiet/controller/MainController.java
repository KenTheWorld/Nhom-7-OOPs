/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.controller;

import com.mycompany.quanlydoituongdacbiet.action.ManagerSpecialPerson;
import com.mycompany.quanlydoituongdacbiet.entity.SpecialPerson;
import com.mycompany.quanlydoituongdacbiet.view.LaborInfoResidentView;
import com.mycompany.quanlydoituongdacbiet.view.LaborInfoSpecialPersonView;
import com.mycompany.quanlydoituongdacbiet.view.LoginView;
import com.mycompany.quanlydoituongdacbiet.view.MainView;
import com.mycompany.quanlydoituongdacbiet.view.ManagerView;
import com.mycompany.quanlydoituongdacbiet.view.ResidentView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 *
 * @author PC
 */
public class MainController 
{
    private LoginView loginView;
    private ManagerView managerView;
    private ResidentView residentView;
    private MainView mainView;
    // 2 view mới cho tính năng LaborInfo — cần tạo lớp view tương ứng
    // và 2 nút + 2 phương thức add..Listener trong MainView (xem ghi chú bên dưới)
    private LaborInfoResidentView laborInfoResidentView;
    private LaborInfoSpecialPersonView laborInfoSpecialPersonView;
    
    public MainController(MainView view)
    {
        this.mainView = view;
        view.addChooseSpecialPersonListener(new ChooseSpecialPersonListener());
        view.addChooseResidentsListener(new ChooseResidentListener());
        // Cần thêm 2 nút trên MainView (NetBeans GUI builder) + 2 phương thức
        // addChooseLaborInfoResidentListener() / addChooseLaborInfoSpecialPersonListener()
        // viết y hệt cách addChooseResidentsListener() đã có ở trên.
        view.addChooseLaborInfoResidentListener(new ChooseLaborInfoResidentListener());
        view.addChooseLaborInfoSpecialPersonListener(new ChooseLaborInfoSpecialPersonListener());
    }
    public void showMainView() 
    {
        mainView.setVisible(true);
    }
    class ChooseSpecialPersonListener implements ActionListener 
    {
        public void actionPerformed(ActionEvent e) 
        {
            managerView = new ManagerView();
            SpecialPersonController managerController = new SpecialPersonController(managerView);
            managerController.showManagerView();
            mainView.setVisible(false);
        }
    }
    
    class ChooseResidentListener implements ActionListener 
    {
        public void actionPerformed(ActionEvent e) 
        {
            residentView = new ResidentView();
            ResidentController residentController = new ResidentController(residentView);
            residentController.showManagerView();
            mainView.setVisible(false);
        }
    }

    class ChooseLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView = new LaborInfoResidentView();
            LaborInfoResidentController laborInfoResidentController = new LaborInfoResidentController(laborInfoResidentView);
            laborInfoResidentController.showManagerView();
            mainView.setVisible(false);
        }
    }

    class ChooseLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView = new LaborInfoSpecialPersonView();
            LaborInfoSpecialPersonController laborInfoSpecialPersonController = new LaborInfoSpecialPersonController(laborInfoSpecialPersonView);
            laborInfoSpecialPersonController.showManagerView();
            mainView.setVisible(false);
        }
    }
}
