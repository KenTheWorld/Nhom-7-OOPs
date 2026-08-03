package com.mycompany.quanlydoituongdacbiet.controller;

import com.mycompany.quanlydoituongdacbiet.action.ManagerLaborInfoSpecialPerson;
import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoSpecialPerson;
import com.mycompany.quanlydoituongdacbiet.view.LaborInfoSpecialPersonView;
import com.mycompany.quanlydoituongdacbiet.view.MainView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Controller cho màn hình quản lý LaborInfoSpecialPerson (thông tin lao
 * động theo đối tượng đặc biệt) — viết theo đúng cấu trúc/thứ tự của
 * SpecialPersonController.java.
 *
 * id tự sinh khi thêm mới (xem ManagerLaborInfoSpecialPerson.add()).
 *
 * @author PC
 */
public class LaborInfoSpecialPersonController
{
    private LaborInfoSpecialPersonView laborInfoSpecialPersonView;
    private MainView mainView;
    private ManagerLaborInfoSpecialPerson managerLaborInfoSpecialPerson;

    public LaborInfoSpecialPersonController(LaborInfoSpecialPersonView view)
    {
        this.laborInfoSpecialPersonView = view;
        this.managerLaborInfoSpecialPerson = new ManagerLaborInfoSpecialPerson();
        view.addAddLaborInfoSpecialPersonListener(new AddLaborInfoSpecialPersonListener());
        view.addEditLaborInfoSpecialPersonListener(new EditLaborInfoSpecialPersonListener());
        view.addClearListener(new ClearLaborInfoSpecialPersonListener());
        view.addDeleteLaborInfoSpecialPersonListener(new DeleteLaborInfoSpecialPersonListener());
        view.addListLaborInfoSpecialPersonSelectionListener(new ListLaborInfoSpecialPersonSelectionListener());
        view.addSortByIDListener(new SortLaborInfoSpecialPersonIDListener());
        view.addSortByAgeListener(new SortLaborInfoSpecialPersonAgeListener());
        view.addSearchListener(new SearchLaborInfoSpecialPersonViewListener());
        view.addSearchDialogListener(new SearchLaborInfoSpecialPersonListener());
        view.addCancelSearchLaborInfoSpecialPersonListener(new CancelSearchLaborInfoSpecialPersonListener());
        view.addCancelDialogListener(new CancelDialogSearchLaborInfoSpecialPersonListener());
        view.addUndoListener(new UndoListener());
        view.addFilterLaborAgeGroupListener(new FilterLaborAgeGroupListener());
        view.addStatisticListener(new StatisticViewListener());
        view.addStatisticStatusListener(new StatisticStatusListener());
        view.addStatisticLaborAgeGroupListener(new StatisticLaborAgeGroupListener());
        view.addStatisticUnderListener(new StatisticUnderListener());
    }

    public void showManagerView()
    {
        List<LaborInfoSpecialPerson> list = managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson();
        laborInfoSpecialPersonView.setVisible(true);
        laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(list);
        laborInfoSpecialPersonView.showCountListLaborInfoSpecialPerson(list);
    }

    class AddLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoSpecialPerson item = laborInfoSpecialPersonView.getLaborInfoSpecialPersonInfo();
            if (item != null)
            {
                managerLaborInfoSpecialPerson.add(item);
                laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showCountListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showMessage("Thêm thành công!");
            }
        }
    }

    class EditLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoSpecialPerson item = laborInfoSpecialPersonView.getLaborInfoSpecialPersonInfo();
            if (item != null)
            {
                managerLaborInfoSpecialPerson.edit(item);
                laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showCountListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showMessage("Cập nhật thành công!");
            }
        }
    }

    class DeleteLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            LaborInfoSpecialPerson item = laborInfoSpecialPersonView.getLaborInfoSpecialPersonInfo();
            if (item != null)
            {
                managerLaborInfoSpecialPerson.delete(item);
                laborInfoSpecialPersonView.clearLaborInfoSpecialPersonInfo();
                laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showCountListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
                laborInfoSpecialPersonView.showMessage("Xóa thành công!");
            }
        }
    }

    class ClearLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.clearLaborInfoSpecialPersonInfo();
        }
    }

    class ListLaborInfoSpecialPersonSelectionListener implements ListSelectionListener
    {
        public void valueChanged(ListSelectionEvent e)
        {
            laborInfoSpecialPersonView.fillLaborInfoSpecialPersonFromSelectedRow();
        }
    }

    class SortLaborInfoSpecialPersonIDListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            managerLaborInfoSpecialPerson.sortLaborInfoSpecialPersonByID();
            laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
        }
    }

    class SortLaborInfoSpecialPersonAgeListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            managerLaborInfoSpecialPerson.sortLaborInfoSpecialPersonByAge();
            laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
        }
    }

    class SearchLaborInfoSpecialPersonViewListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.searchLaborInfoSpecialPersonInfo();
        }
    }

    class SearchLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            List<LaborInfoSpecialPerson> temp = new ArrayList<LaborInfoSpecialPerson>();
            int check = laborInfoSpecialPersonView.getChooseSelectSearch();
            String search = laborInfoSpecialPersonView.validateSearch();
            if (check == 1)
            {
                temp = managerLaborInfoSpecialPerson.searchLaborInfoSpecialPersonID(search);
            }
            else if (check == 2)
            {
                temp = managerLaborInfoSpecialPerson.searchLaborInfoSpecialPersonStatus(search);
            }
            else if (check == 3)
            {
                temp = managerLaborInfoSpecialPerson.searchLaborInfoSpecialPersonLaborAgeGroup(search);
            }
            if (!temp.isEmpty())
            {
                laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(temp);
            }
            else
            {
                laborInfoSpecialPersonView.showMessage("Không tìm thấy kết quả!");
            }
        }
    }

    class CancelDialogSearchLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.cancelDialogSearchLaborInfoSpecialPersonInfo();
        }
    }

    class CancelSearchLaborInfoSpecialPersonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
            laborInfoSpecialPersonView.cancelSearchLaborInfoSpecialPerson();
        }
    }

    class UndoListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            mainView = new MainView();
            MainController mainController = new MainController(mainView);
            mainController.showMainView();
            laborInfoSpecialPersonView.setVisible(false);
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
            String laborAgeGroup = laborInfoSpecialPersonView.getFilterLaborAgeGroup();
            List<LaborInfoSpecialPerson> filtered = managerLaborInfoSpecialPerson.filterByLaborAgeGroup(laborAgeGroup);
            laborInfoSpecialPersonView.showListLaborInfoSpecialPerson(filtered);
            laborInfoSpecialPersonView.showCountListLaborInfoSpecialPerson(filtered);
        }
    }

    class StatisticViewListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.displayStatisticView();
            laborInfoSpecialPersonView.showStatisticStatus(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
        }
    }

    class StatisticStatusListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.showStatisticStatus(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
        }
    }

    class StatisticLaborAgeGroupListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.showStatisticLaborAgeGroup(managerLaborInfoSpecialPerson.getListLaborInfoSpecialPerson());
        }
    }

    class StatisticUnderListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            laborInfoSpecialPersonView.underViewLaborInfoSpecialPerson();
        }
    }
}
