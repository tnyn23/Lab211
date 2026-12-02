package service;

import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import exception.ShapeBusinessException;
import java.util.List;

public interface IShapeService {

    /**
     * Kiem tra kich thuoc, luu cac hinh da hinh va tao danh sach response DTO.
     */
    List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto)
            throws ShapeBusinessException;
}
