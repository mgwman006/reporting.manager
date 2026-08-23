package tz.tante.project.manager.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import tz.tante.project.manager.enums.SiteStatus;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@Entity
@Table(name = "sites")
public class Site extends BaseEntity {

  @Column(nullable = false)
  private String name;

  private String description;

  private Long propertyId;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private SiteStatus siteStatus;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "project_id", nullable = false)
  private Project project;

  @OneToMany(
    mappedBy = "site",
    cascade = CascadeType.ALL,
    orphanRemoval = true
  )
  private Set<SiteDailyReport> dailyReports = new HashSet<>();

  public void addDailyReport(SiteDailyReport report) {
    dailyReports.add(report);
    report.setSite(this);
  }

  public void removeDailyReport(SiteDailyReport report) {
    dailyReports.remove(report);
    report.setSite(null);
  }
}
