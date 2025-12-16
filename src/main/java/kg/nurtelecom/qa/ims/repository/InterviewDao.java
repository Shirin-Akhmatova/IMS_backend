package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Interview;

import java.util.List;
import java.util.Optional;

public interface InterviewDao {

    Interview save(Interview interview);
    Optional<Interview> findById(Long id);
    List<Interview> findAll();
    List<Interview> findByCandidateId(Long candidateId);
    List<Interview> findByAppointmentInterviewId(Long appointmentInterviewId);
    Interview update(Interview interview);
    void deleteById(Long id);

}
