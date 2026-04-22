package re.bai3_ss13.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines")
public class Medicine {

    /*
     * PHẦN 1 - PHÂN TÍCH
     *
     * Hibernate bắt buộc Entity phải có @Id vì @Id là khóa chính,
     * giúp Hibernate xác định duy nhất mỗi object Java tương ứng với
     * bản ghi nào trong Database.
     *
     * Nếu không có @Id, Hibernate không thể biết object nào đại diện
     * cho dòng dữ liệu nào, nên sẽ báo lỗi:
     * "No identifier specified for entity"
     *
     * Mặc định Hibernate có thể lấy tên class làm tên bảng.
     * Ví dụ class Medicine có thể ánh xạ thành bảng Medicine.
     *
     * Để đặt tên bảng khác với tên class, ta dùng:
     * @Table(name = "medicines")
     *
     * Như vậy class Medicine sẽ ánh xạ với bảng medicines.
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "medicine_code", nullable = false, unique = true, length = 50)
    private String medicineCode;

    @Column(name = "medicine_name", nullable = false, length = 255)
    private String medicineName;

    @Column(name = "unit", nullable = false, length = 50)
    private String unit;

    public Medicine() {
    }

    public Medicine(Integer id, String medicineCode, String medicineName, String unit) {
        this.id = id;
        this.medicineCode = medicineCode;
        this.medicineName = medicineName;
        this.unit = unit;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMedicineCode() {
        return medicineCode;
    }

    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}