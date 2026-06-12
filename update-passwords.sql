
-- Bước 1: Cập nhật tất cả mật khẩu trong bảng USERSS thành BCrypt hash của "123456"
USE HT_LMS;
GO

UPDATE USERSS
SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'
WHERE password IS NOT NULL;
GO

-- Thông báo hoàn tất
PRINT 'Đã cập nhật tất cả mật khẩu thành 123456 (đã mã hóa BCrypt)!';
