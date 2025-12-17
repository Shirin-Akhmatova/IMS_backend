package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternRole;

import java.util.List;
import java.util.Optional;

public interface InternRoleDao {

    InternRole save(InternRole internRole);
    Optional<InternRole> findById(Long id);
    List<InternRole> findAll();
    InternRole update(InternRole internRole);
    void deleteById(Long id);
}
