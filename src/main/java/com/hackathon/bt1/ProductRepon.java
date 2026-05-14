package com.hackathon.bt1;

public interface ProductRepon {
    List<Product> findByCategoryAndPriceLessThanEqualAndInStockTrue(String category, Double maxPrice);

}
//Sai về điều kiện giá
//
//Hàm dùng PriceLessThan nghĩa là chỉ lấy sản phẩm có giá nhỏ hơn giá truyền vào.
//
//Quy tắc nghiệp vụ yêu cầu: sản phẩm có giá nhỏ hơn hoặc bằng giá lọc (ví dụ: đúng bằng 10.000.000 VNĐ cũng phải xuất hiện).
//
//→ Lỗi: sản phẩm có giá chính xác bằng 10.000.000 VNĐ sẽ bị loại bỏ.
//
//Sai về điều kiện tồn kho (availability)
//
//Hàm hiện tại chỉ lọc theo category và price, không xét đến trạng thái còn hàng/hết hàng.
//
//→ Lỗi: sản phẩm đã hết hàng vẫn xuất hiện trong kết quả, gây khó chịu cho người dùng.