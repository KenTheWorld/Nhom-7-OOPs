package com.mycompany.quanlydoituongdacbiet.action;

import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoResident;
import com.mycompany.quanlydoituongdacbiet.entity.LaborInfoResidentList;
import com.mycompany.quanlydoituongdacbiet.utils.FileUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Xử lý nghiệp vụ cho LaborInfoResident (thông tin lao động theo cư dân),
 * viết theo đúng mẫu ManagerResidents.java: dùng chung FileUtils để
 * đọc/ghi XML, cùng phong cách đặt tên add/edit/delete/sort/search.
 *
 * id tự sinh (max + 1) khi thêm mới, giống hệt ManagerResidents.add().
 *
 * @author PC
 */
public class ManagerLaborInfoResident
{
    private static final String LABOR_INFO_RESIDENT_FILE_NAME = "LaborInfo_Residents.xml";
    private List<LaborInfoResident> listLaborInfoResident;

    public ManagerLaborInfoResident()
    {
        this.listLaborInfoResident = readListLaborInfoResident();
        if (listLaborInfoResident == null)
        {
            listLaborInfoResident = new ArrayList<LaborInfoResident>();
        }
    }

    public List<LaborInfoResident> readListLaborInfoResident()
    {
        List<LaborInfoResident> list = new ArrayList<LaborInfoResident>();
        LaborInfoResidentList laborInfoResidentList = (LaborInfoResidentList) FileUtils.readXMLFile(
                LABOR_INFO_RESIDENT_FILE_NAME, LaborInfoResidentList.class);
        if (laborInfoResidentList != null)
        {
            list = laborInfoResidentList.getLaborInfo();
        }
        return list;
    }

    public void writeListLaborInfoResident(List<LaborInfoResident> list)
    {
        LaborInfoResidentList laborInfoResidentList = new LaborInfoResidentList();
        laborInfoResidentList.setLaborInfo(list);
        FileUtils.writeXMLtoFile(LABOR_INFO_RESIDENT_FILE_NAME, laborInfoResidentList);
    }

    /* Tìm theo mã hộ gia đình (IDFamily) */
    public List<LaborInfoResident> searchLaborInfoResidentIDFamily(String search)
    {
        List<LaborInfoResident> temp = new ArrayList<LaborInfoResident>();
        for (LaborInfoResident item : listLaborInfoResident)
        {
            if (item.getIDFamily().contains(search))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /* Tìm theo tình trạng lao động */
    public List<LaborInfoResident> searchLaborInfoResidentStatus(String search)
    {
        List<LaborInfoResident> temp = new ArrayList<LaborInfoResident>();
        for (LaborInfoResident item : listLaborInfoResident)
        {
            if (item.getStatus().toLowerCase().contains(search.toLowerCase()))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /* Tìm theo nhóm tuổi lao động */
    public List<LaborInfoResident> searchLaborInfoResidentLaborAgeGroup(String search)
    {
        List<LaborInfoResident> temp = new ArrayList<LaborInfoResident>();
        for (LaborInfoResident item : listLaborInfoResident)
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
    public List<LaborInfoResident> filterByLaborAgeGroup(String laborAgeGroup)
    {
        if (laborAgeGroup == null || laborAgeGroup.trim().isEmpty() || "Tất cả".equalsIgnoreCase(laborAgeGroup.trim()))
        {
            return listLaborInfoResident;
        }
        List<LaborInfoResident> temp = new ArrayList<LaborInfoResident>();
        for (LaborInfoResident item : listLaborInfoResident)
        {
            if (item.getLaborAgeGroup() != null && item.getLaborAgeGroup().equalsIgnoreCase(laborAgeGroup.trim()))
            {
                temp.add(item);
            }
        }
        return temp;
    }

    /**
     * Thêm bản ghi LaborInfoResident, id tự sinh (max + 1) — giống
     * ManagerResidents.add().
     */
    public void add(LaborInfoResident item)
    {
        int max = 0;
        for (int i = 0; i < listLaborInfoResident.size(); i++)
        {
            if (listLaborInfoResident.get(i).getId() > max)
            {
                max = listLaborInfoResident.get(i).getId();
            }
        }
        item.setId(max + 1);
        listLaborInfoResident.add(item);
        writeListLaborInfoResident(listLaborInfoResident);
    }

    public void edit(LaborInfoResident item)
    {
        int size = listLaborInfoResident.size();
        for (int i = 0; i < size; i++)
        {
            if (listLaborInfoResident.get(i).getId() == item.getId())
            {
                listLaborInfoResident.get(i).setAge(item.getAge());
                listLaborInfoResident.get(i).setLaborAgeGroup(item.getLaborAgeGroup());
                listLaborInfoResident.get(i).setStatus(item.getStatus());
                listLaborInfoResident.get(i).setIDFamily(item.getIDFamily());
                listLaborInfoResident.get(i).setZone(item.getZone());
                listLaborInfoResident.get(i).setNote(item.getNote());
                writeListLaborInfoResident(listLaborInfoResident);
                break;
            }
        }
    }

    public boolean delete(LaborInfoResident item)
    {
        boolean isFound = false;
        int size = listLaborInfoResident.size();
        for (int i = 0; i < size; i++)
        {
            if (listLaborInfoResident.get(i).getId() == item.getId())
            {
                listLaborInfoResident.remove(i);
                isFound = true;
                break;
            }
        }
        if (isFound)
        {
            writeListLaborInfoResident(listLaborInfoResident);
        }
        return isFound;
    }

    public void sortLaborInfoResidentByID()
    {
        Collections.sort(listLaborInfoResident, new Comparator<LaborInfoResident>()
        {
            public int compare(LaborInfoResident item1, LaborInfoResident item2)
            {
                if (item1.getId() > item2.getId())
                {
                    return 1;
                }
                return -1;
            }
        });
    }

    public void sortLaborInfoResidentByAge()
    {
        Collections.sort(listLaborInfoResident, new Comparator<LaborInfoResident>()
        {
            public int compare(LaborInfoResident item1, LaborInfoResident item2)
            {
                return item1.getAge() - item2.getAge();
            }
        });
    }

    public void sortLaborInfoResidentByIDFamily()
    {
        Collections.sort(listLaborInfoResident, new Comparator<LaborInfoResident>()
        {
            public int compare(LaborInfoResident item1, LaborInfoResident item2)
            {
                return item1.getIDFamily().compareTo(item2.getIDFamily());
            }
        });
    }

    /**
     * Lấy danh sách khu/tổ dân cư không trùng lặp, đã sắp xếp, dùng để
     * hiển thị trong combo box cho người dùng chọn thay vì gõ tay.
     */
    public List<String> getListZone()
    {
        List<String> zones = new ArrayList<String>();
        for (LaborInfoResident item : listLaborInfoResident)
        {
            String zone = item.getZone();
            if (zone != null && !zone.trim().isEmpty() && !zones.contains(zone.trim()))
            {
                zones.add(zone.trim());
            }
        }
        Collections.sort(zones);
        return zones;
    }

    public List<LaborInfoResident> getListLaborInfoResident()
    {
        return this.listLaborInfoResident;
    }
}
