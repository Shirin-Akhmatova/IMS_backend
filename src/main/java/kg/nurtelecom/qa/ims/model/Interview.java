package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Interview {

        private UUID id;
        private String note;
        private Boolean came;
        private Integer interviewScore;
        private Boolean deleted;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        private Candidate candidate;
        private AppointmentInterview appointmentInterview;


        public Interview() {
        }

        public Interview(UUID id, String note, Boolean came, Integer interviewScore, Boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt, Candidate candidate, AppointmentInterview appointmentInterview) {
            this.id = id;
            this.note = note;
            this.came = came;
            this.interviewScore = interviewScore;
            this.deleted = deleted;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
            this.candidate = candidate;
            this.appointmentInterview = appointmentInterview;
        }

        public UUID getId() {
            return id;
        }

        public String getNote() {
            return note;
        }

        public Boolean getCame() {
            return came;
        }

        public Integer getInterviewScore() {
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

        public Candidate getCandidate() {
            return candidate;
        }

        public AppointmentInterview getAppointmentInterview() {
            return appointmentInterview;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public void setNote(String note) {
            this.note = note;
        }

        public void setCame(Boolean came) {
            this.came = came;
        }

        public void setInterviewScore(Integer interviewScore) {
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

        public void setCandidate(Candidate candidate) {
            this.candidate = candidate;
        }

        public void setAppointmentInterview(AppointmentInterview appointmentInterview) {
            this.appointmentInterview = appointmentInterview;
        }
    }


