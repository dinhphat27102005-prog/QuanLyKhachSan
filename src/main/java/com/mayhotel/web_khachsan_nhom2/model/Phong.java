package com.mayhotel.web_khachsan_nhom2.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Phong")
public class Phong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Price", nullable = false)
    private BigDecimal price;

    @Column(name = "Detail")
    private String detail;

    @Column(name = "ImageUrl")
    private String imageUrl;

    @Column(name = "MaLoai", insertable = false, updatable = false)
    private Integer maLoai;

    @Column(name = "MaTrangThai")
    private Integer maTrangThai;

    @Column(name = "GhiChu")
    private String ghiChu;

    @Column(name = "SoGiuongPhuToiDa")
    private Integer soGiuongPhuToiDa;

    // Thiết lập mối quan hệ với LoaiPhong
    @ManyToOne
    @JoinColumn(name = "MaLoai", referencedColumnName = "MaLoai")
    private LoaiPhong loaiPhong;

    public Phong() {}

    // --- Getters and Setters ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Integer getMaLoai() { return maLoai; }
    public void setMaLoai(Integer maLoai) { this.maLoai = maLoai; }
    public Integer getMaTrangThai() { return maTrangThai; }
    public void setMaTrangThai(Integer maTrangThai) { this.maTrangThai = maTrangThai; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
    public Integer getSoGiuongPhuToiDa() { return soGiuongPhuToiDa; }
    public void setSoGiuongPhuToiDa(Integer soGiuongPhuToiDa) { this.soGiuongPhuToiDa = soGiuongPhuToiDa; }
    public LoaiPhong getLoaiPhong() { return loaiPhong; }
    public void setLoaiPhong(LoaiPhong loaiPhong) { this.loaiPhong = loaiPhong; }
}