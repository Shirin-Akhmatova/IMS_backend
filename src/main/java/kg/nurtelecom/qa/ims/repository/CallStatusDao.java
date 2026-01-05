package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CallStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CallStatusDao {
    List<CallStatus> findAll();

    Optional<CallStatus> findById(UUID id);

    CallStatus save(CallStatus callStatus);

    CallStatus update(CallStatus callStatus);

    void deleteAll();

    void deleteById(UUID id);
}
