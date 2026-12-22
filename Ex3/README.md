# Bài tập 3 (SS09): Triển khai Circuit Breaker cho dịch vụ Kiểm tra kho thuốc

## Cấu trúc dự án
- `pharmacy-config-repo/` — Kho Git cấu hình Resilience4j (`warehouseCB`: `failure-rate-threshold=50`, `wait-duration-in-open-state=20s`, `minimum-number-of-calls=5`).
- `config-server/` — Spring Cloud Config Server (Port `8888`).
- `warehouse-service/` — Kho tổng (Port `8085`), cung cấp `GET /api/v1/warehouse/stock/{medicineCode}`.
- `pharmacy-service/` — Gắn `@CircuitBreaker(name = "warehouseCB")` trong `WarehouseClientService` và mở `GET /api/v1/pharmacy/stock/{medicineCode}`.

## Cách chạy và kiểm tra
1. Chạy `config-server` (8888) và `pharmacy-service` (8084). Tắt `warehouse-service` (8085) để giả lập kho tổng sập.
2. Gọi `GET http://localhost:8084/api/v1/pharmacy/stock/PARA500` 5 lần liên tiếp.
3. Mạch `warehouseCB` chuyển sang `OPEN` (giữ trong `20s`); từ lần gọi thứ 6 hệ thống trả lỗi nhanh (Fail-fast) ngay lập tức thay vì treo máy tính tiền.
