package com.mycompany.quanlydoituongdacbiet.entity;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

/**
 * Thông tin lao động của một đối tượng trong SpecialPerson.xml.
 * Trường IDSpecialPerson lưu số CCCD (Căn cước công dân) của SpecialPerson
 * được liên kết (SpecialPerson.CCCD), thay vì id tự sinh như trước đây.
 *
 * @author PC
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class LaborInfoSpecialPerson
{
    private int id;
    private int age;
    private String laborAgeGroup;
    private String status;
    private String IDSpecialPerson;
    private String note;

    public LaborInfoSpecialPerson()
    {
    }

    public LaborInfoSpecialPerson(int id, int age, String laborAgeGroup, String status, String IDSpecialPerson, String note)
    {
        this.id = id;
        this.age = age;
        this.laborAgeGroup = laborAgeGroup;
        this.status = status;
        this.IDSpecialPerson = IDSpecialPerson;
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

    public String getIDSpecialPerson()
    {
        return IDSpecialPerson;
    }

    public void setIDSpecialPerson(String IDSpecialPerson)
    {
        this.IDSpecialPerson = IDSpecialPerson;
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
        return "LaborInfoSpecialPerson{" + "id=" + id + ", age=" + age
                + ", laborAgeGroup=" + laborAgeGroup + ", status=" + status
                + ", IDSpecialPerson=" + IDSpecialPerson + ", note=" + note + '}';
    }
}
