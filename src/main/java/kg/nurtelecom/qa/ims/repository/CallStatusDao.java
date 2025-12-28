package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CallStatus;

import java.util.List;

public interface CallStatusDao {
    List<CallStatus> findAll();
}
