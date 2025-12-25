package kg.nurtelecom.qa.ims.repository;

import java.util.UUID;

public interface InternTeamHistoryDao {

    int closeActive(UUID internId);

    boolean save(UUID internId, UUID teamId);
}
