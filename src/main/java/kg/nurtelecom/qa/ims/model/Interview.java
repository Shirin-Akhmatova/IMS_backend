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

        private Candidate candidateId;
        private AppointmentInterview appointmentInterviewId;


        public Interview() {
        }

        public Interview(UUID id, String note, Boolean came, Integer interviewScore, Boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt, Candidate candidateId, AppointmentInterview appointmentInterviewId) {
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

        public Candidate getCandidateId() {
            return candidateId;
        }

        public AppointmentInterview getAppointmentInterviewId() {
            return appointmentInterviewId;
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

        public void setCandidateId(Candidate candidateId) {
            this.candidateId = candidateId;
        }

        public void setAppointmentInterviewId(AppointmentInterview appointmentInterviewId) {
            this.appointmentInterviewId = appointmentInterviewId;
        }
    }


