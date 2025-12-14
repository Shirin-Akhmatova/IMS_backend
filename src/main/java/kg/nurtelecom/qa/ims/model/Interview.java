package kg.nurtelecom.qa.ims.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

    public class Interview {

        private Long id;
        private String note;
        private Boolean came;
        private BigDecimal interviewScore;
        private Boolean deleted;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        private Long candidateId;
        private Long appointmentInterviewId;


        public Interview() {
        }

        public Interview(Long id, String note, Boolean came, BigDecimal interviewScore, Boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt, Long candidateId, Long appointmentInterviewId) {
            this.id = id;
            this.note = note;
            this.came = came;
            this.interviewScore = interviewScore;
            this.deleted = deleted;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
            this.candidateId = candidateId;
            this.appointmentInterviewId = appointmentInterviewId;
        }

        public Long getId() {
            return id;
        }

        public String getNote() {
            return note;
        }

        public Boolean getCame() {
            return came;
        }

        public BigDecimal getInterviewScore() {
            return interviewScore;
        }

        public Boolean getDeleted() {
            return deleted;
        }

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public LocalDateTime getUpdatedAt() {
            return updatedAt;
        }

        public Long getCandidateId() {
            return candidateId;
        }

        public Long getAppointmentInterviewId() {
            return appointmentInterviewId;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public void setNote(String note) {
            this.note = note;
        }

        public void setCame(Boolean came) {
            this.came = came;
        }

        public void setInterviewScore(BigDecimal interviewScore) {
            this.interviewScore = interviewScore;
        }

        public void setDeleted(Boolean deleted) {
            this.deleted = deleted;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }

        public void setUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
        }

        public void setCandidateId(Long candidateId) {
            this.candidateId = candidateId;
        }

        public void setAppointmentInterviewId(Long appointmentInterviewId) {
            this.appointmentInterviewId = appointmentInterviewId;
        }
    }


