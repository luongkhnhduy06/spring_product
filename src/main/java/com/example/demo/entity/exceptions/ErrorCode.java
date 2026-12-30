package com.example.demo.entity.exceptions;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // GLobal Error code - 1000
    INTERNAL_SERVER_ERROR(1000, "Lỗi hệ thống không xác định", HttpStatus.INTERNAL_SERVER_ERROR),
    VALIDATION_ERROR(1001, "Dữ liệu đầu vào không hợp lệ", HttpStatus.BAD_REQUEST),
    INVALID_REQUEST_BODY(1002, "Định dạng dữ liệu đầu vào không hợp lệ", HttpStatus.BAD_REQUEST),
    INVALID_PATH_PARAMETER(1003, "Tham số đường dẫn không hợp lệ", HttpStatus.BAD_REQUEST),
    UNAUTHORIZED(1004, "Truy cập bị từ chối - Cần xác thực", HttpStatus.UNAUTHORIZED),
    FORBIDDEN(1005, "Không có quyền truy cập tài nguyên này", HttpStatus.FORBIDDEN),
    CONCURRENT_MODIFICATION(1006, "Dữ liệu vừa bị thay đổi, vui lòng thử lại!", HttpStatus.CONFLICT),
    DUPLICATE_IDEMPOTENCY_KEY(1007, "Yêu cầu đang được xử lý hoặc đã xử lý trước đó", HttpStatus.CONFLICT),
    
    // products errorcode - 2000
    PRODUCT_NOT_FOUND(2000, "Không tìm thấy sản phẩm", HttpStatus.NOT_FOUND),
    DUPLICATE_PRODUCT_SKU(2001, "Mã SKU đã tồn tại", HttpStatus.CONFLICT),
    VARIANT_NOT_FOUND(2002, "Không tìm thấy biến thể", HttpStatus.NOT_FOUND),
    DUPLICATE_VARIANT_SKU(2003, "Mã SKU của biến thể đã tồn tại", HttpStatus.CONFLICT),

    // warehouse errorcode - 3000
    WAREHOUSE_NOT_FOUND(3000, "Không tìm thấy kho", HttpStatus.NOT_FOUND),
    DUPLICATE_WAREHOUSE_CODE(3001, "Kho đã tồn tại", HttpStatus.CONFLICT),
    WAREHOUSE_INACTIVE(3002, "Kho không hoạt động", HttpStatus.CONFLICT),
    WAREHOUSE_HAS_ACTIVE_STOCK(3003, "Không thể ngừng/xóa kho khi đang còn hàng tồn!", HttpStatus.CONFLICT);

    private final int code;
    private final String message;
    private final HttpStatus status;
     
}
