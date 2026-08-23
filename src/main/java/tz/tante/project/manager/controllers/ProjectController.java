package tz.tante.project.manager.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tz.tante.project.manager.models.dtos.ApiResponse;
import tz.tante.project.manager.models.dtos.requests.projects.ProjectCreateDTO;
import tz.tante.project.manager.models.dtos.responses.ProjectDetailsDTO;
import tz.tante.project.manager.services.ProjectService;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@AllArgsConstructor
public class ProjectController
{
  private final ProjectService projectService;

  @PostMapping
  public ResponseEntity<ApiResponse<ProjectDetailsDTO>> createProject(@Valid @RequestBody ProjectCreateDTO request)
  {
    ProjectDetailsDTO project = projectService.createProject(request);
    return ResponseEntity.status(HttpStatus.CREATED.value())
      .body(ApiResponse.success(project,HttpStatus.CREATED.value()));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<ProjectDetailsDTO>>> getAllProjects()
  {
    List<ProjectDetailsDTO> projects = projectService.getAllProjects();
    return ResponseEntity.status(HttpStatus.OK.value())
      .body(ApiResponse.success(projects,HttpStatus.OK.value()));
  }
}
