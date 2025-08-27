+ bỏ dấu tiếng Việt
+ Tach tu tieng Viet
+ mask dữ liệu
+ hash string
+ dữ liệu hợp lệ nhưng lib chưa support
+ mã định danh sai format (VD: CMND chỉ 9 số nhưng input có 8 số)
+ giá trị không map được về true/false
+ URL không hợp lệ
+ email không hợp lệ
+ số điện thoại sai format
+ không parse được tiền tệ
+ chuỗi số không hợp lệ
+ ngày tháng sai định dạng hoặc không tồn tại
+ Lay ra patern cua ngay thang


1. Detection (Nhận diện loại dữ liệu)
    + Detect số (123, -123.45, 1,234.56)
    + Detect ngày (2025-08-27, 27/08/2025, Aug 27, 2025)
    + Detect thời gian (12:30, 23:59:59, 12:30 PM)
    + Detect datetime (2025-08-27T12:30:00+07:00)
    + Detect boolean (true/false, yes/no, 0/1)
    + Detect email (abc@gmail.com)
    + Detect URL (https://openai.com)
    + Detect IP (IPv4, IPv6)
    + Detect số điện thoại (theo region: VN, US, …)
    + Detect currency ($100, 100 USD, 100₫)
    + Detect percent (10%)
    + Detect mã định danh (CMND, CCCD, Passport, Tax ID, …)
    + Detect tên người (tách được Họ, Tên đệm, Tên)
    + Detect địa chỉ (có thể cơ bản thôi: tỉnh, quận, phường)
    + Detect mã code (UUID, SHA256, Base64, Hex string, …)
    + Detect text language (tiếng Việt, English, Japanese, …)

2. Normalization (Chuẩn hóa dữ liệu)
   + Normalize số: "1,234" → 1234
   + Normalize ngày: "27/08/2025" → 2025-08-27 (ISO 8601)
   + Normalize thời gian: "12:30 PM" → 12:30:00 (24h format)
   + Normalize datetime: "27/08/2025 12:30" → 2025-08-27T12:30:00
   + Normalize boolean: "yes" → true
   + Normalize số điện thoại: "090 123 4567" → +84901234567
   + Normalize email: lowercase + trim spaces
   + Normalize URL: remove trailing /, force https nếu cần
   + Normalize currency: "USD 100.00" → 100.00 USD
   + Normalize percent: "0.1" → "10%"
   + Normalize tên: "Nguyen Van A" → {firstName: "A", lastName: "Nguyen", middleName: "Van"} 
   + Normalize slug: "Xin Chào Thế Giới" → xin-chao-the-gioi 
   + Normalize accent: "Nguyễn Văn A" → "Nguyen Van A"

3. Validation (Xác thực dữ liệu)
   + Validate số ("123a" ❌)
   + Validate ngày (2025-02-30 ❌)
   + Validate email (abc@@gmail.com ❌)
   + Validate URL (htp://abc.com ❌)
   + Validate IP (999.999.999.999 ❌)
   + Validate boolean (maybe ❌)
   + Validate số điện thoại (theo regex quốc gia)
   + Validate currency (100$USD ❌)
   + Validate mã định danh (VD: CCCD phải 12 số)
   + Validate slug (chỉ [a-z0-9-])
   + Validate JSON (check cú pháp)
   + Validate regex custom (cho phép user truyền pattern)

4. Chuẩn hoá dữ liệu văn bản (Text Normalization)
   + Xóa khoảng trắng thừa, chuẩn hoá khoảng trắng. 
   + Chuẩn hoá chữ hoa / chữ thường (lowercase, uppercase, capitalize). 
   + Xoá ký tự đặc biệt, ký tự không in được. 
   + Chuẩn hoá dấu tiếng Việt (chuyển có dấu → không dấu). 
   + Chuẩn hoá Unicode (NFC, NFD, NFKC, NFKD). 
   + Loại bỏ hoặc thay thế emoji. 
   + Chuẩn hoá ký tự escape (\n, \t, \r). 
   + Chuẩn hoá HTML entity (&nbsp;, &amp;, &lt;, …). 
   + Loại bỏ ký tự control (ASCII < 32). 
   + Chuẩn hoá mã quốc gia (ISO country code: VN ↔ Vietnam). 
   + Chuẩn hoá mã ngôn ngữ (ISO 639).