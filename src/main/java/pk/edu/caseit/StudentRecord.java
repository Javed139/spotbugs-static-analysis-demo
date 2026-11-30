package pk.edu.caseit;

import java.util.Date;
import java.util.Objects;

/**
 * Demonstration class for static-analysis practice.
 * This initial version intentionally contains quality defects.
 */
public class StudentRecord {
    private final String studentName;
    private final Date enrollmentDate;

    public StudentRecord(String studentName, Date enrollmentDate) {
        this.studentName = studentName;
        this.enrollmentDate = enrollmentDate; // Mutable input is stored directly.
    }

    public String getStudentName() {
        return studentName;
    }

    public Date getEnrollmentDate() {
        return enrollmentDate; // Internal mutable object is exposed.
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StudentRecord other)) {
            return false;
        }
        return Objects.equals(studentName, other.studentName)
                && Objects.equals(enrollmentDate, other.enrollmentDate);
    }

    // Intentionally missing hashCode() for the initial scan.
}
