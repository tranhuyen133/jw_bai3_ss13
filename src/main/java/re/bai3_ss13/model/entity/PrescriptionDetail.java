package re.bai3_ss13.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "prescription_details")
public class PrescriptionDetail {

    /*
     * PrescriptionDetail là chi tiết đơn thuốc.
     *
     * Nhiều PrescriptionDetail thuộc về một Prescription,
     * nên dùng @ManyToOne.
     *
     * @JoinColumn(name = "prescription_id")
     * tạo khóa ngoại prescription_id trong bảng prescription_details.
     *
     * Mỗi PrescriptionDetail cũng gắn với một Medicine.
     * Vì nhiều dòng chi tiết có thể dùng cùng một loại thuốc,
     * nên quan hệ với Medicine cũng là @ManyToOne.
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "dosage", nullable = false, length = 255)
    private String dosage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;

    public PrescriptionDetail() {
    }

    public PrescriptionDetail(Integer id, Integer quantity, String dosage, Medicine medicine) {
        this.id = id;
        this.quantity = quantity;
        this.dosage = dosage;
        this.medicine = medicine;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        this.medicine = medicine;
    }
}
