/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serial;
import java.io.Serializable;

/**
 *
 * @author NITRO 5
 */
public class MoonCake implements Serializable{
    private String TenSp,MaSp,Loai,Mancc,MoTA;
    private int Soluongbanh,Gia;
    public String getTenSp() {
        return TenSp;
    }
       public void setTenSp(String TenSp) {
        this.TenSp = TenSp;
    }

    public String getMaSp() {
        return MaSp;
    }

    public void setMaSp(String MaSp) {
        this.MaSp = MaSp;
    }

    public String getLoai() {
        return Loai;
    }

    public void setLoai(String Loai) {
        this.Loai = Loai;
    }

    public String getMancc() {
        return Mancc;
    }

    public void setMancc(String Mancc) {
        this.Mancc = Mancc;
    }

    public String getMoTA() {
        return MoTA;
    }

    public void setMoTA(String MoTA) {
        this.MoTA = MoTA;
    }

    public int getSoluongbanh() {
        return Soluongbanh;
    }

    public void setSoluongbanh(int Soluongbanh) {
        this.Soluongbanh = Soluongbanh;
    }

    public int getGia() {
        return Gia;
    }

    public void setGia(int Gia) {
        this.Gia = Gia;
    }

    
  
    
}
