package com.mycompany.quanlydoituongdacbiet.controller;

import com.mycompany.quanlydoituongdacbiet.action.ManagerLaborInfoResident;
import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoResident;
import com.mycompany.quanlydoituongdacbiet.view.LaborInfoResidentView;
import com.mycompany.quanlydoituongdacbiet.view.MainView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Controller cho màn hình quản lý LaborInfoResident (thông tin lao động
 * theo hộ dân cư) — viết theo đúng cấu trúc/thứ tự của ResidentController.java.
 *
 * id tự sinh khi thêm mới (xem ManagerLaborInfoResident.add()), nên
 * AddLaborInfoResidentListener không còn kiểm tra trùng id nữa.
 *
 * @author PC
 */
public class LaborInfoResidentController
{
    private LaborInfoResidentView laborInfoResidentView;
    private MainView mainView;
    private ManagerLaborInfoResident managerLaborInfoResident;

    public LaborInfoResidentController(LaborInfoResidentView view)
    {
        this.laborInfoResidentView = view;
        this.managerLaborInfoResident = new ManagerLaborInfoResident();
        view.addUndoListener(new UndoListener());
        view.addAddLaborInfoResidentListener(new AddLaborInfoResidentListener());
        view.addListLaborInfoResidentSelectionListener(new ListLaborInfoResidentSelectionListener());
        view.addEditLaborInfoResidentListener(new EditLaborInfoResidentListener());
        view.addClearListener(new ClearLaborInfoResidentListener());
        view.addDeleteLaborInfoResidentListener(new DeleteLaborInfoResidentListener());
        view.addSortLaborInfoResidentListener(new SortLaborInfoResidentListener());
        view.addSearchListener(new SearchLaborInfoResidentViewListener());
        view.addSearchDialogListener(new SearchLaborInfoResidentListener());
        view.addCancelSearchLaborInfoResidentListener(new CancelSearchLaborInfoResidentListener());
        view.addCancelDialogListener(new CancelDialogSearchLaborInfoResidentListener());
        view.addFilterLaborAgeGroupListener(new FilterLaborAgeGroupListener());
        view.addStatisticListener(new StatisticViewListener());
        view.addStatisticStatusListener(new StatisticStatusListener());
        view.addStatisticLaborAgeGroupListener(new StatisticLaborAgeGroupListener());
        view.addStatisticZoneListener(new StatisticZoneListener());
        view.addStatisticUnderListener(new StatisticUnderListener());
    }

    public void showManagerView()
    {
        List<LaborInfoResident> list = managerLaborInfoResident.getListLaborInfoResident();
        laborInfoResidentView.setVisible(true);
        laborInfoResidentView.showListLaborInfoResident(list);
        laborInfoResidentView.showCountListLaborInfoResident(list);
        laborInfoResidentView.setListZone(managerLaborInfoResident.getListZone());
    }

    class UndoListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            mainView = new MainView();
            MainController mainController = new MainController(mainView);
            mainController.showMainView();
            laborInfoResidentView.setVisible(false);
        }
    }

    class AddLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoResident item = laborInfoResidentView.getLaborInfoResidentInfo();
            if (item != null)
            {
                managerLaborInfoResident.add(item);
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.showCountListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.setListZone(managerLaborInfoResident.getListZone());
                laborInfoResidentView.showMessage("Thêm thành công!");
            }
        }
    }

    class EditLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoResident item = laborInfoResidentView.getLaborInfoResidentInfo();
            if (item != null)
            {
                managerLaborInfoResident.edit(item);
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.showCountListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.setListZone(managerLaborInfoResident.getListZone());
                laborInfoResidentView.showMessage("Cập nhật thành công!");
            }
        }
    }

    class DeleteLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoResident item = laborInfoResidentView.getLaborInfoResidentInfo();
            if (item != null)
            {
                managerLaborInfoResident.delete(item);
                laborInfoResidentView.clearLaborInfoResidentInfo();
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.showCountListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
                laborInfoResidentView.setListZone(managerLaborInfoResident.getListZone());
                laborInfoResidentView.showMessage("Xóa thành công!");
            }
        }
    }

    class ListLaborInfoResidentSelectionListener implements ListSelectionListener
    {
        public void valueChanged(ListSelectionEvent e)
        {
            List<LaborInfoResident> list = managerLaborInfoResident.getListLaborInfoResident();
            laborInfoResidentView.fillLaborInfoResidentFromSelectedRow(list);
        }
    }

    class ClearLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.clearLaborInfoResidentInfo();
        }
    }

    class SortLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            int check = laborInfoResidentView.getChooseSelectSort();
            if (check == 1)
            {
                managerLaborInfoResident.sortLaborInfoResidentByID();
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
            }
            else if (check == 2)
            {
                managerLaborInfoResident.sortLaborInfoResidentByAge();
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
            }
            else if (check == 3)
            {
                managerLaborInfoResident.sortLaborInfoResidentByIDFamily();
                laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
            }
            else
            {
                laborInfoResidentView.showMessage("Bạn chưa chọn tiêu chí sắp xếp");
            }
        }
    }

    class SearchLaborInfoResidentViewListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.searchLaborInfoResidentInfo();
        }
    }

    class CancelDialogSearchLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.cancelDialogSearchLaborInfoResidentInfo();
        }
    }

    class CancelSearchLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.showListLaborInfoResident(managerLaborInfoResident.getListLaborInfoResident());
            laborInfoResidentView.cancelSearchLaborInfoResident();
        }
    }

    class SearchLaborInfoResidentListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            List<LaborInfoResident> temp = new ArrayList<LaborInfoResident>();
            int check = laborInfoResidentView.getChooseSelectSearch();
            String search = laborInfoResidentView.validateSearch();
            if (check == 1)
            {
                temp = managerLaborInfoResident.searchLaborInfoResidentIDFamily(search);
            }
            else if (check == 2)
            {
                temp = managerLaborInfoResident.searchLaborInfoResidentStatus(search);
            }
            else if (check == 3)
            {
                temp = managerLaborInfoResident.searchLaborInfoResidentLaborAgeGroup(search);
            }
            if (!temp.isEmpty())
            {
                laborInfoResidentView.showListLaborInfoResident(temp);
            }
            else
            {
                laborInfoResidentView.showMessage("Không tìm thấy kết quả!");
            }
        }
    }

    /**
     * Lọc danh sách hiển thị theo nhóm tuổi lao động được chọn trong
     * combo box Filter (Tất cả / Dưới / Trong / Quá độ tuổi lao động).
     */
    class FilterLaborAgeGroupListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            String laborAgeGroup = laborInfoResidentView.getFilterLaborAgeGroup();
            List<LaborInfoResident> filtered = managerLaborInfoResident.filterByLaborAgeGroup(laborAgeGroup);
            laborInfoResidentView.showListLaborInfoResident(filtered);
            laborInfoResidentView.showCountListLaborInfoResident(filtered);
        }
    }

    class StatisticViewListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.displayStatisticView();
            laborInfoResidentView.showStatisticStatus(managerLaborInfoResident.getListLaborInfoResident());
        }
    }

    class StatisticStatusListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.showStatisticStatus(managerLaborInfoResident.getListLaborInfoResident());
        }
    }

    class StatisticLaborAgeGroupListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.showStatisticLaborAgeGroup(managerLaborInfoResident.getListLaborInfoResident());
        }
    }

    class StatisticZoneListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.showStatisticZone(managerLaborInfoResident.getListLaborInfoResident());
        }
    }

    class StatisticUnderListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoResidentView.underViewLaborInfoResident();
        }
    }
}
