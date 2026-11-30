package pk.edu.caseit;

import java.util.Date;
import java.util.Objects;

/**
 * Student record with defensive copying and a consistent equals/hashCode contract.
 */
public class StudentRecord {
    private final String studentName;
    private final Date enrollmentDate;

    public StudentRecord(String studentName, Date enrollmentDate) {
        this.studentName = studentName;
        this.enrollmentDate = enrollmentDate == null
                ? null : new Date(enrollmentDate.getTime());
    }

    public String getStudentName() {
        return studentName;
    }

    public Date getEnrollmentDate() {
        return enrollmentDate == null
                ? null : new Date(enrollmentDate.getTime());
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

    @Override
    public int hashCode() {
        return Objects.hash(studentName, enrollmentDate);
    }
}
