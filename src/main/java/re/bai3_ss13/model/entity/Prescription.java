package re.bai3_ss13.model.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    /*
     * PHẦN PHÂN TÍCH
     *
     * Một đơn thuốc có nhiều chi tiết đơn thuốc.
     * Vì vậy Prescription là phía One,
     * PrescriptionDetail là phía Many.
     *
     * cascade = CascadeType.ALL:
     * Khi lưu Prescription, Hibernate tự động lưu các PrescriptionDetail.
     * Khi xóa Prescription, Hibernate tự động xóa các PrescriptionDetail.
     *
     * Nếu không có CascadeType.ALL, khi gọi session.save(prescription),
     * Hibernate chỉ lưu Prescription mà không tự lưu các detail bên trong.
     * Khi đó các detail vẫn là object chưa được lưu, gây lỗi:
     * "TransientObjectException: object references an unsaved transient instance"
     *
     * orphanRemoval = true:
     * Nếu một detail bị remove khỏi danh sách details,
     * Hibernate sẽ xóa luôn dòng đó khỏi Database.
     *
     * fetch = FetchType.LAZY:
     * Không load danh sách chi tiết ngay khi lấy Prescription.
     * Chỉ khi gọi prescription.getDetails() thì mới load.
     * Cách này giúp tránh query nặng và tối ưu hiệu năng.
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "patient_name", nullable = false, length = 255)
    private String patientName;

    @Column(name = "doctor_name", nullable = false, length = 255)
    private String doctorName;

    @Column(name = "prescription_date", nullable = false)
    private LocalDate prescriptionDate;

    @OneToMany(
            mappedBy = "prescription",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<PrescriptionDetail> details = new ArrayList<>();

    public Prescription() {
    }

    public Prescription(Integer id, String patientName, String doctorName, LocalDate prescriptionDate) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.prescriptionDate = prescriptionDate;
    }

    public void addDetail(PrescriptionDetail detail) {
        details.add(detail);
        detail.setPrescription(this);
    }

    public void removeDetail(PrescriptionDetail detail) {
        details.remove(detail);
        detail.setPrescription(null);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public LocalDate getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(LocalDate prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public List<PrescriptionDetail> getDetails() {
        return details;
    }

    public void setDetails(List<PrescriptionDetail> details) {
        this.details = details;
    }
}
