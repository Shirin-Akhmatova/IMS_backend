package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Topic;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TopicDao {

    List<Topic> findAll();

    Optional<Topic> findById(UUID id);

    Topic save(Topic topic);

    Topic update(UUID id, Topic topic);

    void deleteAll();

    void deleteById(UUID id);
}
