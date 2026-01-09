package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.MakingPhoneCall;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MakingPhoneCallDao {
    List<MakingPhoneCall> findAll();

    Optional<MakingPhoneCall> findById(UUID id);

    MakingPhoneCall save(MakingPhoneCall mPC);

    MakingPhoneCall update(MakingPhoneCall mPC);

    void deleteAll();

    void deleteById(UUID id);
}
