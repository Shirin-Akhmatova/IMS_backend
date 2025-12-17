package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternRole;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InternRoleDao {


    List<InternRole> findAll();
    Optional<InternRole> findById(UUID id);
    InternRole save(InternRole internRole);
    InternRole update(InternRole internRole);
    void deleteById(UUID id);
}
