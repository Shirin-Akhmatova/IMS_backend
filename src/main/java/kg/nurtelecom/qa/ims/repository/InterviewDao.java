package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Interview;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InterviewDao {

    List<Interview> findAll();
    Optional<Interview> findById(UUID id);
    List<Interview> findByCandidateId(UUID candidateId);
    List<Interview> findByAppointmentInterviewId(UUID appointmentInterviewId);
    Interview save(Interview interview);
    Interview update(Interview interview);
    void deleteById(UUID id);

}
