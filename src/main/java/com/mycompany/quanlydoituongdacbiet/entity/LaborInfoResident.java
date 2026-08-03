package com.mycompany.quanlydoituongdacbiet.entity;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

/**
 * Thông tin lao động của một cư dân trong Residents.xml.
 * Liên kết qua IDFamily tới hộ gia đình; id là khóa nội bộ của
 * LaborInfoResident, tự sinh khi thêm mới (giống ManagerResidents.add()).
 *
 * @author PC
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class LaborInfoResident
{
    private int id;
    private int age;
    private String laborAgeGroup;
    private String status;
    private String IDFamily;
    private String zone;
    private String note;

    public LaborInfoResident()
    {
    }

    public LaborInfoResident(int id, int age, String laborAgeGroup, String status, String IDFamily, String zone, String note)
    {
        this.id = id;
        this.age = age;
        this.laborAgeGroup = laborAgeGroup;
        this.status = status;
        this.IDFamily = IDFamily;
        this.zone = zone;
        this.note = note;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public String getLaborAgeGroup()
    {
        return laborAgeGroup;
    }

    public void setLaborAgeGroup(String laborAgeGroup)
    {
        this.laborAgeGroup = laborAgeGroup;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getIDFamily()
    {
        return IDFamily;
    }

    public void setIDFamily(String IDFamily)
    {
        this.IDFamily = IDFamily;
    }

    public String getZone()
    {
        return zone;
    }

    public void setZone(String zone)
    {
        this.zone = zone;
    }

    public String getNote()
    {
        return note;
    }

    public void setNote(String note)
    {
        this.note = note;
    }

    @Override
    public String toString()
    {
        return "LaborInfoResident{" + "id=" + id + ", age=" + age
                + ", laborAgeGroup=" + laborAgeGroup + ", status=" + status
                + ", IDFamily=" + IDFamily + ", zone=" + zone + ", note=" + note + '}';
    }
}
