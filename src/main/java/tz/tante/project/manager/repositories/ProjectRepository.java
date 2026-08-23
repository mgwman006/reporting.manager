package tz.tante.project.manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tz.tante.project.manager.models.entities.Project;

public interface ProjectRepository extends JpaRepository<Project, Long>
{
}
