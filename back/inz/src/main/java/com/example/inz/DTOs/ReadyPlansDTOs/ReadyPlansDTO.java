package com.example.inz.DTOs.ReadyPlansDTOs;

import com.example.inz.model.ReadyPlanDetails;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadyPlansDTO {
    private Integer id;
    private String name;
    private String description;
    private List<ReadyPlanDetailsDTO> readyPlanDetailsDTOList;
}
