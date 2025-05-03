package studysessiontracker.datastructure;

import java.io.Serializable;
import java.time.LocalDate;



public record StudySession(double duration, Subject subject, StudyType studyType, LocalDate date) implements Serializable { }
