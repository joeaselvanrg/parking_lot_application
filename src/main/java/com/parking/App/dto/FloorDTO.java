package com.parking.App.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FloorDTO {
	private Long id;
	
	@NotNull(message = "Floor No. is mandatory")
	private Integer floorNo;
	
	@NotNull(message = "Number of Two Wheeler is mandatory")
	private Integer twoWheeler;
	
	@NotNull(message = "Number of Four Wheeler is mandatory")
	private Integer fourWheeler;
}
