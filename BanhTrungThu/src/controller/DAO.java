package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.MoonCake;

public class DAO {

    public ArrayList<MoonCake> getAll() {
          ArrayList<MoonCake> list = new ArrayList<>();
    String sql = "SELECT * FROM sanpham";

    Connection conn = ConnectDB.getConnection();
    if (conn == null) return list;

    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            MoonCake mc = new MoonCake();
            mc.setMaSp(rs.getString("masp"));
            mc.setTenSp(rs.getString("tensp"));
            mc.setSoluongbanh(rs.getInt("soluong"));
            mc.setGia(rs.getInt("gia"));
            mc.setLoai(rs.getString("loai"));
            mc.setMancc(rs.getString("mancc"));
            mc.setMoTA(rs.getString("mota"));
            list.add(mc);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
    }
    public boolean insert(MoonCake mc) {
    String sql = "INSERT INTO sanpham "
               + "(MaSp, TenSp, Loai, Soluong, Gia, MaNcc, MoTa) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, mc.getMaSp());
        ps.setString(2, mc.getTenSp());
        ps.setString(3, mc.getLoai());
        ps.setInt(4, mc.getSoluongbanh());
        ps.setInt(5, mc.getGia());
        ps.setString(6, mc.getMancc());
        ps.setString(7, mc.getMoTA());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    public boolean existsMaSp(String maSp) {
    String sql = "SELECT 1 FROM sanpham WHERE MaSp = ? LIMIT 1";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {   

        ps.setString(1, maSp);
        ResultSet rs = ps.executeQuery();

        return rs.next(); // có dữ liệu → trùng

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
public boolean update(MoonCake mc) {
    String sql = """
        UPDATE sanpham
        SET tensp = ?, loai = ?, soluong = ?, gia = ?, mancc = ?, mota = ?
        WHERE masp = ?
    """;

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, mc.getTenSp());
        ps.setString(2, mc.getLoai());
        ps.setInt(3, mc.getSoluongbanh());
        ps.setInt(4, mc.getGia());
        ps.setString(5, mc.getMancc());
        ps.setString(6, mc.getMoTA());
        ps.setString(7, mc.getMaSp());

        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean delete(String maSp) {
    String sql = "DELETE FROM sanpham WHERE masp = ?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, maSp);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}


}
