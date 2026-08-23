package tz.tante.project.manager.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "site_daily_reports")
public class SiteDailyReport extends BaseEntity
{
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "site_id", nullable = false)
  private Site site;

  @Column(name = "report_date", nullable = false)
  private LocalDateTime reportDate;

  @Column(columnDefinition = "TEXT")
  private String workCompleted;

  @Column(columnDefinition = "TEXT")
  private String workPlanned;

  @Column(columnDefinition = "TEXT")
  private String issues;

  @Column(columnDefinition = "TEXT")
  private String safetyNotes;

  private Integer workersPresent;

  @Column(columnDefinition = "TEXT")
  private String generalNotes;
}
