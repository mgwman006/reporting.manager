package tz.tante.project.manager.models.dtos.requests.projects;

import java.time.LocalDateTime;

public record ProjectCreateDTO(
  Long organizationId,
  String name,
  String description,
  LocalDateTime startDate,
  LocalDateTime expectedEndDate)
{
}
