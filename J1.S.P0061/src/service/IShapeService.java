package service;

import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import java.util.List;

public interface IShapeService {

    /**
     * Tao cac hinh da hinh, luu vao repository va tra ve danh sach response DTO.
     */
    List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto);
}
