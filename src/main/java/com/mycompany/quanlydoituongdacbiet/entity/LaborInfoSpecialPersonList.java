/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.entity;

import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Ánh xạ toàn bộ file LaborInfo_SpecialPerson.xml.
 * Viết theo đúng mẫu SpecialPersonXML.java: root <LaborInfo>, mỗi phần tử
 * con lấy tên theo tên field (laborInfo -> thẻ <laborInfo>).
 *
 * @author PC
 */
@XmlRootElement(name = "LaborInfo")
@XmlAccessorType(XmlAccessType.FIELD)
public class LaborInfoSpecialPersonList
{
    private List<LaborInfoSpecialPerson> laborInfo;

    public List<LaborInfoSpecialPerson> getLaborInfo()
    {
        return laborInfo;
    }

    public void setLaborInfo(List<LaborInfoSpecialPerson> laborInfo)
    {
        this.laborInfo = laborInfo;
    }
}
