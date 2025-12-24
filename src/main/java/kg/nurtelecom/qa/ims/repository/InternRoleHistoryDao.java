package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternRoleHistory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InternRoleHistoryDao {

    List<InternRoleHistory> findAll();
    Optional<InternRoleHistory> findById(UUID id);
    List<InternRoleHistory> findByInternId(UUID internId);
    Optional<InternRoleHistory> findCurrentRoleByInternId(UUID internId);
    InternRoleHistory save(InternRoleHistory internRoleHistory);
    InternRoleHistory update(InternRoleHistory internRoleHistory);
    void deleteById(UUID id);
}
