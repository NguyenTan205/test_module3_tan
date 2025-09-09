create database mat_bang;

use mat_bang;

create table mat_bang(
    ma_mb varchar(20) not null primary key,
    dien_tich double not null check (dien_tich > 20),
    trang_thai varchar(20) not null,
    tang int not null check (tang >= 0),
    loai_van_phong varchar(120) not null,
    gia_thue double not null check (gia_thue > 1000000),
    ngay_bat_dau date not null,
    ngay_ket_thuc date not null,
    check (ngay_ket_thuc >= ngay_bat_dau)
);

insert into mat_bang(ma_mb, dien_tich, trang_thai, tang, loai_van_phong, gia_thue, ngay_bat_dau, ngay_ket_thuc) values('MB001', 100, 'Trong', 2, 'Cho thue', 2000000, '2020-11-20', '2021-11-25');
insert into mat_bang(ma_mb, dien_tich, trang_thai, tang, loai_van_phong, gia_thue, ngay_bat_dau, ngay_ket_thuc) values('MB002', 240, 'Trong', 5, 'Trong goi', 5000000, '2020-04-03', '2020-10-03');

SELECT DATE_FORMAT(ngay_bat_dau, '%d/%m/%Y') AS ngay_bat_dau,
       DATE_FORMAT(ngay_ket_thuc, '%d/%m/%Y') AS ngay_ket_thuc
FROM mat_bang;

