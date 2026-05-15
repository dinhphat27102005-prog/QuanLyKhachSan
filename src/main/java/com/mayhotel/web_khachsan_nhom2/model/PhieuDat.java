package com.mayhotel.web_khachsan_nhom2.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "HoaDon") // Lưu vào bảng HoaDon vì bảng này có đủ cột
public class PhieuDat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHD") // Tên cột ID trong SQL của bạn là MaHD
    private Integer id;

    @Column(name = "HoTen")
    private String hoTen;

    @Column(name = "DienThoai")
    private String sdt;

    @Column(name = "NgayDat")
    private LocalDateTime ngayDat = LocalDateTime.now();

    @Column(name = "NgayNhan")
    private LocalDate ngayCheckIn;

    @Column(name = "NgayTra")
    private LocalDate ngayCheckOut;

    @Column(name = "TongTien")
    private Double totalPrice;

    // Không có cột Email, RoomId, Quantity trong bảng HoaDon của SQL nên ta để transent (không lưu)
    // Hoặc tạm thời bỏ qua để không bị lỗi SQL

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public LocalDate getNgayCheckIn() { return ngayCheckIn; }
    public void setNgayCheckIn(LocalDate ngayCheckIn) { this.ngayCheckIn = ngayCheckIn; }
    public LocalDate getNgayCheckOut() { return ngayCheckOut; }
    public void setNgayCheckOut(LocalDate ngayCheckOut) { this.ngayCheckOut = ngayCheckOut; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}