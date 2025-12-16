package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Topic;

import java.util.List;
import java.util.Optional;

public interface TopicDao {

    Optional<Topic> findById(Long id);
    List<Topic> findAll();
    Topic save(Topic topic);
    Topic update(Long id, Topic topic);
    void delete(Long id);
    void deleteAll();
}