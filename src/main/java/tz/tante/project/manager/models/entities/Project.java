package tz.tante.project.manager.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tz.tante.project.manager.enums.ProjectStatus;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "projects")
public class Project extends BaseEntity {

  @Column(nullable = false)
  private Long organizationId;

  @Column(nullable = false, unique = true)
  private String code;

  @Column(nullable = false)
  private String name;

  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private ProjectStatus status;

  @Column(nullable = false)
  private LocalDateTime startDate;

  @Column(nullable = false)
  private LocalDateTime expectedEndDate;

  private LocalDateTime actualEndDate;

  @OneToMany(
    mappedBy = "project",
    cascade = CascadeType.ALL,
    orphanRemoval = true
  )
  private Set<Site> sites = new HashSet<>();

  public void addSite(Site site)
  {
    sites.add(site);
    site.setProject(this);
  }

  public void removeSite(Site site)
  {
    sites.remove(site);
    site.setProject(null);
  }
}
