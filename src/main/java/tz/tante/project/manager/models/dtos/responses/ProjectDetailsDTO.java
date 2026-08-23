package tz.tante.project.manager.models.dtos.responses;

import tz.tante.project.manager.enums.PaymentStatus;
import tz.tante.project.manager.enums.ProjectStatus;
import tz.tante.project.manager.models.entities.Project;

import java.time.LocalDateTime;

public record ProjectDetailsDTO(
  Long id,
  Long organizationId,
  String name,
  String description,
  String code,
  ProjectStatus status,
  LocalDateTime startDate,
  LocalDateTime expectedEndDate,
  LocalDateTime actualEndDate)
{
}
