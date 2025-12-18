package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AppointmentInterviewDao {

    List<AppointmentInterview> findAll();

    Optional<AppointmentInterview> findById(UUID id);

    AppointmentInterview insert(AppointmentInterview appointmentInterview);

    AppointmentInterview update(UUID id, AppointmentInterview appointmentInterview);

    void delete(UUID id);
}