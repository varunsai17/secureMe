package com.example.secureMe.dtos;

import java.util.Date;

public record JobExperienceDto(Date startDate,Date endDate, String jobRole, String company) {
}
