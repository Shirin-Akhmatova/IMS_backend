package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;
import kg.nurtelecom.qa.ims.mapper.SelectionTestMapper;
import kg.nurtelecom.qa.ims.model.SelectionTest;
import kg.nurtelecom.qa.ims.repository.SelectionTestRepository;
import kg.nurtelecom.qa.ims.service.SelectionTestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SelectionTestServiceImpl implements SelectionTestService {

    private final SelectionTestRepository selectionTestRepository;

    public SelectionTestServiceImpl(SelectionTestRepository selectionTestRepository) {
        this.selectionTestRepository = selectionTestRepository;
    }

    @Override
    public List<SelectionTestResponseDto> getAll() {
        return SelectionTestMapper.toDtoList(selectionTestRepository.findAll());
    }

    @Override
    public SelectionTestResponseDto getById(Long id) {
        SelectionTest entity = selectionTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SelectionTest not found: " + id));
        return SelectionTestMapper.toDto(entity);
    }

    @Override
    public SelectionTestResponseDto create(SelectionTestRequestDto dto) {
        if (dto.candidateId() == null) {
            throw new IllegalArgumentException("candidateId is required");
        }
        SelectionTest saved = selectionTestRepository.insert(SelectionTestMapper.toEntity(dto));
        return SelectionTestMapper.toDto(saved);
    }

    @Override
    public SelectionTestResponseDto update(Long id, SelectionTestRequestDto dto) {
        SelectionTest current = selectionTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SelectionTest not found: " + id));

        SelectionTestMapper.updateEntityFromRequest(current, dto);
        SelectionTest updated = selectionTestRepository.update(id, current);
        return SelectionTestMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        selectionTestRepository.softDelete(id);
    }
}
