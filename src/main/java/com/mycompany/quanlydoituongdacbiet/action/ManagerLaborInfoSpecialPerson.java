package com.mycompany.quanlydoituongdacbiet.action;

import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoSpecialPerson;
import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoSpecialPersonList;
import com.mycompany.quanlydoituongdacbiet.utils.FileUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Xử lý nghiệp vụ cho LaborInfoSpecialPerson (thông tin lao động theo đối
 * tượng đặc biệt), viết theo đúng mẫu ManagerSpecialPerson.java.
 *
 * id tự sinh (max + 1) khi thêm mới, giống hệt ManagerSpecialPerson.add().
 *
 * @author PC
 */
public class ManagerLaborInfoSpecialPerson
{
    private static final String LABOR_INFO_SPECIALPERSON_FILE_NAME = "LaborInfo_SpecialPerson.xml";
    private List<LaborInfoSpecialPerson> listLaborInfoSpecialPerson;

    public ManagerLaborInfoSpecialPerson()
    {
        this.listLaborInfoSpecialPerson = readListLaborInfoSpecialPerson();
        if (listLaborInfoSpecialPerson == null)
        {
            listLaborInfoSpecialPerson = new ArrayList<LaborInfoSpecialPerson>();
        }
    }

    public List<LaborInfoSpecialPerson> readListLaborInfoSpecialPerson()
    {
        List<LaborInfoSpecialPerson> list = new ArrayList<LaborInfoSpecialPerson>();
        LaborInfoSpecialPersonList laborInfoSpecialPersonList = (LaborInfoSpecialPersonList) FileUtils.readXMLFile(
                LABOR_INFO_SPECIALPERSON_FILE_NAME, LaborInfoSpecialPersonList.class);
        if (laborInfoSpecialPersonList != null)
        {
            list = laborInfoSpecialPersonList.getLaborInfo();
        }
        return list;
    }

    public void writeListLaborInfoSpecialPerson(List<LaborInfoSpecialPerson> list)
    {
        LaborInfoSpecialPersonList laborInfoSpecialPersonList = new LaborInfoSpecialPersonList();
        laborInfoSpecialPersonList.setLaborInfo(list);
        FileUtils.writeXMLtoFile(LABOR_INFO_SPECIALPERSON_FILE_NAME, laborInfoSpecialPersonList);
    }

    /* Tìm theo id đối tượng đặc biệt (IDSpecialPerson) */
    public List<LaborInfoSpecialPerson> searchLaborInfoSpecialPersonID(String search)
    {
        List<LaborInfoSpecialPerson> temp = new ArrayList<LaborInfoSpecialPerson>();
        for (LaborInfoSpecialPerson item : listLaborInfoSpecialPerson)
        {
            if (item.getIDSpecialPerson().contains(search))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /* Tìm theo tình trạng lao động */
    public List<LaborInfoSpecialPerson> searchLaborInfoSpecialPersonStatus(String search)
    {
        List<LaborInfoSpecialPerson> temp = new ArrayList<LaborInfoSpecialPerson>();
        for (LaborInfoSpecialPerson item : listLaborInfoSpecialPerson)
        {
            if (item.getStatus().toLowerCase().contains(search.toLowerCase()))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /* Tìm theo nhóm tuổi lao động */
    public List<LaborInfoSpecialPerson> searchLaborInfoSpecialPersonLaborAgeGroup(String search)
    {
        List<LaborInfoSpecialPerson> temp = new ArrayList<LaborInfoSpecialPerson>();
        for (LaborInfoSpecialPerson item : listLaborInfoSpecialPerson)
        {
            if (item.getLaborAgeGroup().toLowerCase().contains(search.toLowerCase()))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /**
     * Lọc chính xác theo nhóm tuổi lao động (dùng cho chức năng Filter).
     * Trả về toàn bộ danh sách nếu laborAgeGroup là null / "Tất cả".
     */
    public List<LaborInfoSpecialPerson> filterByLaborAgeGroup(String laborAgeGroup)
    {
        if (laborAgeGroup == null || laborAgeGroup.trim().isEmpty() || "Tất cả".equalsIgnoreCase(laborAgeGroup.trim()))
        {
            return listLaborInfoSpecialPerson;
        }
        List<LaborInfoSpecialPerson> temp = new ArrayList<LaborInfoSpecialPerson>();
        for (LaborInfoSpecialPerson item : listLaborInfoSpecialPerson)
        {
            if (item.getLaborAgeGroup() != null && item.getLaborAgeGroup().equalsIgnoreCase(laborAgeGroup.trim()))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /**
     * Thêm bản ghi LaborInfoSpecialPerson, id tự sinh (max + 1) — giống
     * ManagerSpecialPerson.add().
     */
    public void add(LaborInfoSpecialPerson item)
    {
        int max = 0;
        for (int i = 0; i < listLaborInfoSpecialPerson.size(); i++)
        {
            if (listLaborInfoSpecialPerson.get(i).getId() > max)
            {
                max = listLaborInfoSpecialPerson.get(i).getId();
            }
        }
        item.setId(max + 1);
        listLaborInfoSpecialPerson.add(item);
        writeListLaborInfoSpecialPerson(listLaborInfoSpecialPerson);
    }

    public void edit(LaborInfoSpecialPerson item)
    {
        int size = listLaborInfoSpecialPerson.size();
        for (int i = 0; i < size; i++)
        {
            if (listLaborInfoSpecialPerson.get(i).getId() == item.getId())
            {
                listLaborInfoSpecialPerson.get(i).setAge(item.getAge());
                listLaborInfoSpecialPerson.get(i).setLaborAgeGroup(item.getLaborAgeGroup());
                listLaborInfoSpecialPerson.get(i).setStatus(item.getStatus());
                listLaborInfoSpecialPerson.get(i).setIDSpecialPerson(item.getIDSpecialPerson());
                listLaborInfoSpecialPerson.get(i).setNote(item.getNote());
                writeListLaborInfoSpecialPerson(listLaborInfoSpecialPerson);
                break;
            }
        }
    }

    public boolean delete(LaborInfoSpecialPerson item)
    {
        boolean isFound = false;
        int size = listLaborInfoSpecialPerson.size();
        for (int i = 0; i < size; i++)
        {
            if (listLaborInfoSpecialPerson.get(i).getId() == item.getId())
            {
                listLaborInfoSpecialPerson.remove(i);
                isFound = true;
                break;
            }
        }
        if (isFound)
        {
            writeListLaborInfoSpecialPerson(listLaborInfoSpecialPerson);
        }
        return isFound;
    }

    public void sortLaborInfoSpecialPersonByID()
    {
        Collections.sort(listLaborInfoSpecialPerson, new Comparator<LaborInfoSpecialPerson>()
        {
            public int compare(LaborInfoSpecialPerson item1, LaborInfoSpecialPerson item2)
            {
                if (item1.getId() > item2.getId())
                {
                    return 1;
                }
                return -1;
            }
        });
    }

    public void sortLaborInfoSpecialPersonByAge()
    {
        Collections.sort(listLaborInfoSpecialPerson, new Comparator<LaborInfoSpecialPerson>()
        {
            public int compare(LaborInfoSpecialPerson item1, LaborInfoSpecialPerson item2)
            {
                return item1.getAge() - item2.getAge();
            }
        });
    }

    public List<LaborInfoSpecialPerson> getListLaborInfoSpecialPerson()
    {
        return listLaborInfoSpecialPerson;
    }
}
