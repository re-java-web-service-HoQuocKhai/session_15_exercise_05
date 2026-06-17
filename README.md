# Phần 1 - Phân tích logic

- **`@RestController`**: Là một annotation kết hợp giữa `@Controller` và `@ResponseBody`. Nó đánh dấu một class là một Controller trong Spring MVC, đồng thời tự động chuyển đổi tất cả các giá trị trả về của các phương thức trong class đó thành định dạng JSON (hoặc XML) và ghi trực tiếp vào phần body của HTTP response, thay vì trả về một view (HTML).
- **`@RequestBody`**: Annotation này được sử dụng để ánh xạ phần body của một HTTP request (thường là JSON) vào một đối tượng Java (DTO). Spring Boot sử dụng `HttpMessageConverter` (thường là Jackson) để tự động thực hiện việc parse JSON thành object Java.
- **`ResponseEntity`**: Là một class đại diện cho toàn bộ HTTP response, bao gồm status code, headers, và body. Sử dụng `ResponseEntity` giúp chúng ta có thể tùy chỉnh linh hoạt mã trạng thái HTTP trả về (như 201 Created, 200 OK, 401 Unauthorized, 409 Conflict) và nội dung body theo đúng chuẩn RESTful API, thay vì chỉ trả về mã 200 OK mặc định của Spring MVC.
