/*=== Tạo database ===*/
create database DA1_QuanLyBanHang;
go

/*=== Chạy database ===*/
use DA1_QuanLyBanHang;
go

/*=== Tạo bảng ===*/
/*--- Nhân Viên ---*/
create table NhanVien (
	manv nvarchar(10) primary key,		-- Mã nhân viên
	tennv nvarchar(max) not null,		-- Tên nhân viên
	sdtnv nvarchar(max) not null,		-- Số điện thoại nhân viên
	diachinv nvarchar(max) null,		-- Địa chỉ nhân viên
	emailnv nvarchar(max) null,			-- Email nhân viên
	cccdnv nvarchar(max) not null		-- Cccd nhân viên[DA1_QuanLyBanHang]
);
go

/*--- Tài Khoản ---*/
create table TaiKhoan (
	matk nvarchar(10) primary key,		-- Mã tài khoản
	mktk nvarchar(max) not null,		-- Mật khẩu tài khoản
	vaitrotk bit not null,				-- Vai trò nhân viên trên tài khoản
	manv nvarchar(10) not null,			-- Mã nhân viên
	hinhtk nvarchar(max) null			-- Hình đại diện tài khoản

	constraint fk_TaiKhoan_NhanVien
	foreign key (manv) 
	references NhanVien(manv)
);
go

/*--- Sản Phẩm ---*/
create table SanPham (
	masp nvarchar(10) primary key,		-- Mã sản phẩm
	tensp nvarchar(max) not null,		-- Tên sản phẩm 
	soluongsp int not null,				-- Số lượng sản phẩm
	giabansp money not null,			-- Giá bán sản phẩm
	hinhsp nvarchar(max) null		-- Hình sản phẩm
);
go

/*--- Khách Hàng ---*/
create table KhachHang (
	makh nvarchar(10) primary key,		-- Mã khách hàng
	tenkh nvarchar(max) not null,		-- Tên khách hàng
	sdtkh nvarchar (max) not null,		-- Số điện thoại khách hàng
	emailkh nvarchar(max) null,			-- Email khách hàng
);
go

/*--- Hóa Đơn ---*/
create table HoaDon(
	mahd nvarchar(10) primary key,		-- Mã hóa đơn
	makh nvarchar(10) not null,			-- Mã khách hàng
	ngaylaphd date not null,			-- Ngày lập hóa đơn
	manv nvarchar(10) not null,

	constraint fk_HoaDon_KhachHang
	foreign key (makh) 
	references KhachHang(makh),

	constraint fk_HoaDon_NhanVien
	foreign key (manv) 
	references NhanVien(manv)
);
go

/*--- Hóa Đơn Chi Tiết ---*/
create table HoaDonCT (
    mahdct nvarchar(10) primary key,	-- Mã hóa đơn chi tiết
    mahd nvarchar(10) not null,			-- Mã hóa đơn
    masphdct nvarchar(10) not null,		-- Tên sản phẩm chi tiết
    soluongsphd int not null,			-- Số lượng sản phẩm hóa đơn
    giabansphd money not null,			-- Giá bán sản phẩm ( 1 )

    constraint fk_HoaDonCT_HoaDon 
	foreign key (mahd) 
	references HoaDon(mahd),

	constraint fk_HoaDonCT_SanPham
	foreign key (masphdct)
	references SanPham(masp)
);
go

/*--- Giỏ Hàng ---*/
create table GioHang (
	id int IDENTITY(1,1) primary key,
	mahd nvarchar(10),					-- Mã hóa đơn
	masp nvarchar(10),					-- Mã sản phẩm
    soluongsp int not null,			-- Số lượng sản phẩm hóa đơn
	giabansp money not null,			-- Giá bán sản phẩm

	constraint fk_GH_SP
	foreign key (masp) 
	references SanPham(masp),

	constraint fk_HD_GH
	foreign key (mahd) 
	references HoaDon(mahd)
);
go

/*=== Tạo table tạm để setup MÃ tự tăng ===*/
/*--- Nhân Viên ---*/
if object_id('manhanvien', 'u') is null
begin
    create table manhanvien (
        macuoi nvarchar(10) not null
    );
    insert into manhanvien (macuoi) values ('NV0000');
end
go

/*--- Tài Khoản ---*/
-- Không có

/*--- Sản Phẩm ---*/
if object_id('masanpham', 'u') is null
begin
    create table masanpham (
        macuoi nvarchar(10) not null
    );
    insert into masanpham (macuoi) values ('SP0000');
end
go

/*--- Khách Hàng ---*/
if object_id('makhachhang', 'u') is null
begin
    create table makhachhang (
        macuoi nvarchar(10) not null
    );
    insert into makhachhang (macuoi) values ('KH0000');
end
go

/*--- Hóa Đơn ---*/
if object_id('mahoadon', 'u') is null
begin
    create table mahoadon (
        macuoi nvarchar(10) not null
    );
    insert into mahoadon (macuoi) values ('HD0000');
end
go

/*--- Hóa Đơn Chi Tiết ---*/
if object_id('mahoadonct', 'u') is null
begin
    create table mahoadonct (
        macuoi nvarchar(10) not null
    );
    insert into mahoadonct (macuoi) values ('CT0000');
end
go

/*=== Tạo trigger ===*/
/*--- Nhân Viên ---*/
create trigger trg_taomanvmoi
on NhanVien 
instead of insert
as
begin
    declare @mamoi nvarchar(10);

    -- lấy mã nhân viên cuối cùng từ bảng manhanvien
    select @mamoi = macuoi from manhanvien;

    -- sinh mã nhân viên mới
    set @mamoi = 'NV' + right('0000' + cast(cast(substring(@mamoi, 3, len(@mamoi)) as int) + 1 as nvarchar), 4);

    -- cập nhật mã nhân viên mới vào bảng manhanvien
    update manhanvien set macuoi = @mamoi;

    -- chèn bản ghi với mã nhân viên mới
    insert into nhanvien (manv, tennv, sdtnv, diachinv, emailnv, cccdnv)
    select @mamoi, tennv, sdtnv, diachinv, emailnv, cccdnv
    from inserted;
end;
go

/*--- Tài Khoản ---*/
-- Không có

/*--- Sản Phẩm ---*/
create trigger trg_taomaspmoi
on SanPham 
instead of insert
as
begin
    declare @mamoi nvarchar(10);

    -- Lấy mã sản phẩm cuối cùng từ bảng masanpham
    select @mamoi = macuoi from masanpham;

    -- Sinh mã sản phẩm mới
    set @mamoi = 'SP' + right('0000' + cast(cast(substring(@mamoi, 3, len(@mamoi)) as int) + 1 as nvarchar), 4);

    -- Cập nhật mã sản phẩm mới vào bảng masanpham
    update masanpham set macuoi = @mamoi;

    -- Chèn bản ghi với mã sản phẩm mới
    insert into SanPham (masp, tensp, soluongsp, giabansp, hinhsp)
    select @mamoi, tensp, soluongsp, giabansp, hinhsp
    from inserted;
end;
go

/*--- Khách Hàng ---*/
create trigger trg_taomakhmoi
on KhachHang 
instead of insert
as
begin
    declare @mamoi nvarchar(10);

    -- Lấy mã khách hàng cuối cùng từ bảng makhachhang
    select @mamoi = macuoi from makhachhang;

    -- Sinh mã khách hàng mới
    set @mamoi = 'KH' + right('0000' + cast(cast(substring(@mamoi, 3, len(@mamoi)) as int) + 1 as nvarchar), 4);

    -- Cập nhật mã khách hàng mới vào bảng makhachhang
    update makhachhang set macuoi = @mamoi;

    -- Chèn bản ghi với mã khách hàng mới
    insert into KhachHang (makh, tenkh, sdtkh, emailkh)
    select @mamoi, tenkh, sdtkh, emailkh
    from inserted;
end;
go

/*--- Hóa Đơn ---*/
create trigger trg_taomahdmoi
on HoaDon 
instead of insert
as
begin
    declare @mamoi nvarchar(10);

    -- Lấy mã hóa đơn cuối cùng từ bảng mahoadon
    select @mamoi = macuoi from mahoadon;

    -- Sinh mã hóa đơn mới
    set @mamoi = 'HD' + right('0000' + cast(cast(substring(@mamoi, 3, len(@mamoi)) as int) + 1 as nvarchar), 4);

    -- Cập nhật mã hóa đơn mới vào bảng mahoadon
    update mahoadon set macuoi = @mamoi;

    -- Chèn bản ghi với mã hóa đơn mới
    insert into HoaDon (mahd, makh, ngaylaphd, manv)
    select @mamoi, makh, ngaylaphd, manv
    from inserted;
end;
go

/*--- Hóa Đơn Chi Tiết ---*/
create trigger trg_taomahdctmoi
on HoaDonCT 
instead of insert
as
begin
    declare @mamoi nvarchar(10);

    -- Lấy mã hóa đơn chi tiết cuối cùng từ bảng mahoadonct
    select @mamoi = macuoi from mahoadonct;

    -- Sinh mã hóa đơn chi tiết mới
    set @mamoi = 'CT' + right('0000' + cast(cast(substring(@mamoi, 3, len(@mamoi)) as int) + 1 as nvarchar), 4);

    -- Cập nhật mã hóa đơn chi tiết mới vào bảng mahoadonct
    update mahoadonct set macuoi = @mamoi;

    -- Chèn bản ghi với mã hóa đơn chi tiết mới
    insert into HoaDonCT (mahdct, mahd, masphdct, soluongsphd, giabansphd)
    select @mamoi, mahd, masphdct, soluongsphd, giabansphd
    from inserted;
end;
go

/*--- Hỗ trợ Setup GiaBanSP ---*/
create trigger trg_UpdateGiaBan
on HoaDonCT
after insert, update
as
begin
    update hdct
    set giabansphd = sp.giabansp * hdct.soluongsphd
    from HoaDonCT hdct
    inner join inserted i on hdct.mahdct = i.mahdct
    inner join SanPham sp on i.masphdct = sp.masp;
end;
go

/*=== Tạo proc ===*/
/*--- Nhân Viên ---*/
create proc ThemNhanVien
    @tennv nvarchar(max),
    @sdtnv nvarchar(max),
    @diachinv nvarchar(max),
    @emailnv nvarchar(max),
    @cccdnv nvarchar(max)
as
begin
    insert into NhanVien (tennv, sdtnv, diachinv, emailnv, cccdnv)
    values (@tennv, @sdtnv, @diachinv, @emailnv, @cccdnv);
end;
go

create proc XoaNhanVien
    @manv nvarchar(10)
as
begin
    delete from NhanVien where manv = @manv;
end;
go

create proc SuaNhanVien
    @manv nvarchar(10),
    @tennv nvarchar(max),
    @sdtnv nvarchar(max),
    @diachinv nvarchar(max),
    @emailnv nvarchar(max),
    @cccdnv nvarchar(max)
as
begin
    update NhanVien
    set tennv = @tennv,
        sdtnv = @sdtnv,
        diachinv = @diachinv,
        emailnv = @emailnv,
        cccdnv = @cccdnv
    where manv = @manv;
end;
go

/*--- Tài Khoản ---*/
create proc ThemTaiKhoan
    @matk nvarchar(10),
    @mktk nvarchar(max),
    @vaitrotk bit,
    @manv nvarchar(10),
	@hinhtk nvarchar(max)
as
begin
    insert into TaiKhoan (matk, mktk, vaitrotk, manv, hinhtk)
    values (@matk, @mktk, @vaitrotk, @manv, @hinhtk);
end;
-- Thêm dữ liệu ( Quản lí (1), Nhân viên (2)
go

create proc XoaTaiKhoan
    @matk nvarchar(10)
as
begin
    delete from TaiKhoan where matk = @matk;
end;
go

create proc SuaTaiKhoan
    @matk nvarchar(10),
    @mktk nvarchar(max),
    @vaitrotk bit,
    @manv nvarchar(10),
	@hinhtk nvarchar(max)
as
begin
    update TaiKhoan
    set mktk = @mktk,
        vaitrotk = @vaitrotk,
        manv = @manv,
		hinhtk = @hinhtk
    where matk = @matk;
end;
go

/*--- Sản Phẩm ---*/
create proc ThemSanPham
    @tensp nvarchar(max),
    @soluongsp int,
    @giabansp money,
	@hinhsp nvarchar(max)
as
begin
    insert into SanPham (tensp, soluongsp, giabansp, hinhsp)
    values (@tensp, @soluongsp, @giabansp, @hinhsp);
end;
go

create proc XoaSanPham
    @masp nvarchar(10)
as
begin
    delete from SanPham where masp = @masp;
end;
go

create proc SuaSanPham
    @masp nvarchar(10),
    @tensp nvarchar(max),
    @soluongsp int,
    @giabansp money,
	@hinhsp nvarchar(max)
as
begin
    update SanPham
    set tensp = @tensp,
        soluongsp = @soluongsp,
        giabansp = @giabansp,
		hinhsp = @hinhsp
    where masp = @masp;
end;
go 

/*--- Khách Hàng ---*/
create proc ThemKhachHang
    @tenkh nvarchar(max),
    @sdtkh nvarchar(max),
    @emailkh nvarchar(max)
as
begin
    insert into KhachHang (tenkh, sdtkh, emailkh)
    values (@tenkh, @sdtkh, @emailkh);
end;
go

create proc XoaKhachHang
    @makh nvarchar(10)
as
begin
    delete from KhachHang where makh = @makh;
end;
go

create proc SuaKhachHang
    @makh nvarchar(10),
    @tenkh nvarchar(max),
    @sdtkh nvarchar(max),
    @emailkh nvarchar(max)
as
begin
    update KhachHang
    set tenkh = @tenkh,
        sdtkh = @sdtkh,
        emailkh = @emailkh
    where makh = @makh;
end;
go

/*--- Hóa Đơn ---*/
create proc ThemHoaDon
    @makh nvarchar(10),
    @ngaylaphd date,
	@manv nvarchar(10)
as
begin
    insert into HoaDon (makh, ngaylaphd, manv)
    values (@makh, @ngaylaphd, @manv);
end;
go

create proc XoaHoaDon
    @mahd nvarchar(10)
as
begin
    delete from HoaDon where mahd = @mahd;
end;
go

create proc SuaHoaDon
    @mahd nvarchar(10),
    @makh nvarchar(10)
	as
begin
    update HoaDon
    set makh = @makh
    where mahd = @mahd;
end;
go

/*--- Hóa Đơn Chi Tiết ---*/
create proc ThemHoaDonCT
    @mahd nvarchar(10),
    @masphdct nvarchar(10),
    @soluongsphd int
as
begin
	declare @giabansp money;

	select @giabansp = giabansp
	from SanPham
	where masp = @masphdct

    insert into HoaDonCT (mahd, masphdct, soluongsphd, giabansphd)
    values (@mahd, @masphdct, @soluongsphd, @soluongsphd*@giabansp);
end;
go

create proc XoaHoaDonCT
    @mahdct nvarchar(10)
as
begin
    delete from HoaDonCT where mahdct = @mahdct;
end;
go

create proc SuaHoaDonCT
    @mahdct nvarchar(10),
    @mahd nvarchar(10),
    @masphdct nvarchar(10),
    @soluongsphd int
as
begin
    -- lấy giá bán sản phẩm
    declare @giabansp money;

    select @giabansp = giabansp
    from sanpham
    where masp = @masphdct;

    -- cập nhật bản ghi trong bảng hoadonct
    update hoadonct
    set mahd = @mahd,
        masphdct = @masphdct,
        soluongsphd = @soluongsphd,
        giabansphd = @soluongsphd * @giabansp
    where mahdct = @mahdct;
end;
go

/*--- Giỏ Hàng ---*/
create proc ThemGioHang
    @mahd nvarchar(10),
    @masp nvarchar(10),
    @soluongsphd int,
    @giabansp money
as
begin
    insert into GioHang (mahd, masp, soluongsp, giabansp)
    values (@mahd, @masp, @soluongsphd, @giabansp);
end;
go

create proc XoaGioHang
    @id int
as
begin
    delete from GioHang where id = @id;
end;
go

create proc SuaGioHang
	@id int,
    @mahd nvarchar(10),
    @masp nvarchar(10),
    @soluongsphd int,
    @giabansp money
as
begin
    -- lấy giá bán sản phẩm
    declare @giabanspgh money;

    select @giabanspgh = giabansp
    from SanPham
    where masp = @masp;

    -- cập nhật bản ghi trong bảng hoadonct
    update GioHang
    set mahd = @mahd,
        masp = @masp,
        soluongsp = @soluongsphd,
        giabansp = @soluongsphd * @giabanspgh
    where id = @id;
end;
go

/*=== Tạo view ===*/
/*--- Doanh Thu ---*/
create view v_doanhthu as
select 
    sp.masp as "masp",
    sp.tensp as "tensp",
    sp.soluongsp as "soluong",
    isnull(sum(hdct.soluongsphd), 0) as "daban",
    sp.soluongsp - isnull(sum(hdct.soluongsphd), 0) as "conlai",
    isnull(sum(hdct.soluongsphd * sp.giabansp), 0) as "tongthunhap",
    datepart(month, hd.ngaylaphd) as "thang",
    datepart(year, hd.ngaylaphd) as "nam"
from sanpham as sp
left join hoadonct as hdct 
on sp.masp = hdct.masphdct
left join hoadon as hd
on hdct.mahd = hd.mahd
group by 
    sp.masp,
    sp.tensp,
    sp.soluongsp,
    sp.giabansp,
    datepart(month, hd.ngaylaphd),
    datepart(year, hd.ngaylaphd);
go

/*--- Nhân Viên ---*/
create view v_nhanvien as
select
    nv.manv,
    nv.tennv,
    year(h.ngaylaphd) as nam,
    month(h.ngaylaphd) as thang,
    count(h.mahd) as sohoadon
from
    nhanvien nv
left join
    hoadon h on nv.manv = h.manv
group by
    nv.manv,
    nv.tennv,
    year(h.ngaylaphd),
    month(h.ngaylaphd);
go

/*--- Khách Hàng ---*/
create view v_khachhang as
select
    k.makh,
    k.tenkh,
    count(h.mahd) as sohoadon
from
    khachhang k
left join
    hoadon h on k.makh = h.makh
group by
    k.makh,
    k.tenkh;
go

/*=== Insert dữ liệu mẫu cho  dự án ===*/
/*--- Nhân Viên ---*/
exec ThemNhanVien "Trần Phúc An",0123456789,"TP HCM","antpps40526@gmail.com",12345678987;
exec ThemNhanVien "Nguyễn Hải Bằng",0123456789,"TP HCM","bangnhps40430@gmail.com",12345678987;
exec ThemNhanVien "Văn Lẹ",0123456789,"TP HCM","levps34307@gmail.com",12345678987;
exec ThemNhanVien "Vũ Duy",0123456789,"TP HCM","duyvps40468@gmail.com",12345678987;
exec ThemNhanVien "Trần Lê Gia Bảo",0123456789,"TP HCM","baotlgps40633@gmail.com",12345678987;

/*--- Tài Khoản ---*/
exec ThemTaiKhoan "ps40526", 1234, 1, NV0001, " ";
exec ThemTaiKhoan "ps40430", 1234, 1, NV0002, " ";
exec ThemTaiKhoan "ps34307", 1234, 0, NV0003, " ";
exec ThemTaiKhoan "ps40468", 1234, 0, NV0004, " ";
exec ThemTaiKhoan "ps40633", 1234, 1, NV0005, " ";
exec ThemTaiKhoan "nhanvien", 1234, 0, NV0005, " ";
exec ThemTaiKhoan "admin", 1234, 1, NV0005, " ";

/*--- Sản Phẩm ---*/
exec ThemSanPham 'Smartphone XYZ', 10000, 15000000, '';
exec ThemSanPham 'Laptop ABC', 10000, 30000000, '';
exec ThemSanPham 'Tablet DEF', 10000, 21000000, '';
exec ThemSanPham 'Headphones GHI', 10000, 8000000, '';
exec ThemSanPham 'Smartwatch JKL', 10000, 8000000, '';
exec ThemSanPham 'Camera MNO', 10000, 12000000, '';
exec ThemSanPham 'Printer PQR', 10000, 9000000, '';
exec ThemSanPham 'Router STU', 10000, 9000000, '';
exec ThemSanPham 'Projector VWX', 10000, 30000000, '';
exec ThemSanPham 'External Hard Drive YZA', 10000, 8000000, '';

/*--- Khách Hàng ---*/
exec ThemKhachHang 'Nguyen Van A', '0909123456', 'nguyenvana@example.com';
exec ThemKhachHang 'Tran Thi B', '0912345678', 'tranthib@example.com';
exec ThemKhachHang 'Le Van C', '0987654321', 'levanc@example.com';
exec ThemKhachHang 'Pham Thi D', '0923456789', 'phamthid@example.com';
exec ThemKhachHang 'Hoang Van E', '0934567890', 'hoangvane@example.com';
exec ThemKhachHang 'Vo Thi F', '0945678901', 'vothif@example.com';
exec ThemKhachHang 'Do Van G', '0956789012', 'dovang@example.com';
exec ThemKhachHang 'Bui Thi H', '0967890123', 'buithih@example.com';
exec ThemKhachHang 'Ngo Van I', '0978901234', 'ngovani@example.com';
exec ThemKhachHang 'Trinh Thi J', '0989012345', 'trinhthij@example.com';
exec ThemKhachHang 'Mai Thi K', '0990123456', 'maithi_k@example.com';
exec ThemKhachHang 'Nguyen Thi L', '0909234567', 'nguyenthil@example.com';
exec ThemKhachHang 'Hoang Thi M', '0910345678', 'hoangthim@example.com';
exec ThemKhachHang 'Le Thi N', '0921456789', 'lethin@example.com';
exec ThemKhachHang 'Pham Thi O', '0932567890', 'phamthio@example.com';
exec ThemKhachHang 'Vu Thi P', '0943678901', 'vuthip@example.com';
exec ThemKhachHang 'Truong Thi Q', '0954789012', 'truongthiq@example.com';
exec ThemKhachHang 'Nguyen Thi R', '0965890123', 'nguyenthir@example.com';
exec ThemKhachHang 'Do Thi S', '0976901234', 'dothis@example.com';
exec ThemKhachHang 'Bui Thi T', '0987012345', 'buithit@example.com';

/*--- Hóa Đơn ---*/
exec ThemHoaDon 'KH0001', '2024-08-01', 'NV0002';
exec ThemHoaDon 'KH0002', '2024-08-02', 'NV0005';
exec ThemHoaDon 'KH0003', '2024-08-03', 'NV0001';
exec ThemHoaDon 'KH0004', '2024-08-04', 'NV0003';
exec ThemHoaDon 'KH0005', '2024-08-05', 'NV0004';
exec ThemHoaDon 'KH0006', '2024-08-06', 'NV0002';
exec ThemHoaDon 'KH0007', '2024-08-07', 'NV0005';
exec ThemHoaDon 'KH0008', '2024-08-08', 'NV0001';
exec ThemHoaDon 'KH0009', '2024-08-09', 'NV0003';
exec ThemHoaDon 'KH0010', '2024-08-10', 'NV0004';
exec ThemHoaDon 'KH0011', '2024-08-11', 'NV0005';
exec ThemHoaDon 'KH0012', '2024-08-12', 'NV0001';
exec ThemHoaDon 'KH0013', '2024-08-13', 'NV0002';
exec ThemHoaDon 'KH0014', '2024-08-14', 'NV0003';
exec ThemHoaDon 'KH0015', '2024-08-15', 'NV0004';
exec ThemHoaDon 'KH0016', '2024-08-16', 'NV0005';
exec ThemHoaDon 'KH0017', '2024-08-17', 'NV0002';
exec ThemHoaDon 'KH0018', '2024-08-18', 'NV0005';
exec ThemHoaDon 'KH0019', '2024-08-19', 'NV0001';
exec ThemHoaDon 'KH0020', '2024-08-20', 'NV0004';

/*--- Hóa Đơn Chi Tiết ---*/
exec ThemHoaDonCT 'HD0001', 'SP0001', 2;
exec ThemHoaDonCT 'HD0001', 'SP0002', 1;
exec ThemHoaDonCT 'HD0002', 'SP0003', 3;
exec ThemHoaDonCT 'HD0002', 'SP0004', 2;
exec ThemHoaDonCT 'HD0003', 'SP0005', 1;
exec ThemHoaDonCT 'HD0003', 'SP0006', 4;
exec ThemHoaDonCT 'HD0004', 'SP0007', 2;
exec ThemHoaDonCT 'HD0004', 'SP0008', 3;
exec ThemHoaDonCT 'HD0005', 'SP0009', 1;
exec ThemHoaDonCT 'HD0005', 'SP0010', 2;
exec ThemHoaDonCT 'HD0006', 'SP0001', 2;
exec ThemHoaDonCT 'HD0006', 'SP0003', 1;
exec ThemHoaDonCT 'HD0007', 'SP0004', 3;
exec ThemHoaDonCT 'HD0007', 'SP0005', 1;
exec ThemHoaDonCT 'HD0008', 'SP0006', 4;
exec ThemHoaDonCT 'HD0008', 'SP0007', 2;
exec ThemHoaDonCT 'HD0009', 'SP0008', 3;
exec ThemHoaDonCT 'HD0009', 'SP0009', 2;
exec ThemHoaDonCT 'HD0010', 'SP0010', 1;
exec ThemHoaDonCT 'HD0010', 'SP0001', 2;

/*=== Select kiểm tra dữ đã đầy đủ chưa ===*/
select * from NhanVien;
select * from TaiKhoan;
select * from SanPham;
select * from KhachHang;
select * from HoaDon;
select * from HoaDonCT;
select * from GioHang;
select * from v_doanhthu;
select * from v_nhanvien;
select * from v_khachhang;

-- TEST 
go
CREATE function TinhGia()
	returns table
as
	return(
		select mahd, (soluongsphd*giabansphd) as gia
		from HoaDonCT
	)
go

CREATE function TinhTT()
returns table
as
return(
select mahd, sum(gia) as Tonggia
from TinhGia()
group by mahd
)
go

create view HDTong as
select HD.* , FC.Tonggia
from HoaDon HD left Join TinhTT() FC
on HD.mahd = FC.mahd

go
select * from HDTong