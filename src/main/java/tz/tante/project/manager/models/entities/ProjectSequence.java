package tz.tante.project.manager.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
  name = "project_sequences",
  uniqueConstraints = @UniqueConstraint(
    name = "uk_project_sequence_org_year",
    columnNames = {"organization_id", "year"}
  )
)
@Getter
@Setter
@NoArgsConstructor
public class ProjectSequence extends BaseEntity {

  @Column(name = "organization_id", nullable = false)
  private Long organizationId;

  @Column(nullable = false)
  private Integer year;

  @Column(name = "last_sequence", nullable = false)
  private Long lastSequence = 0L;
}
