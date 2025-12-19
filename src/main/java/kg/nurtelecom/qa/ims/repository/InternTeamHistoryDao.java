package kg.nurtelecom.qa.ims.repository;

import java.util.UUID;

public interface InternTeamHistoryDao {

    void closeActive(UUID internId);

    void save(UUID internId, UUID teamId);
}
