package tz.tante.project.manager.repositories;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tz.tante.project.manager.models.entities.ProjectSequence;

import java.util.Optional;

@Repository
public interface SequenceRepository extends JpaRepository<ProjectSequence, Long>
{
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT s FROM ProjectSequence s WHERE s.organizationId = :organizationId AND s.year = :year")
  Optional<ProjectSequence> findForUpdate(@Param("organizationId") Long organizationId, @Param("year") int year);
}
