package studysessiontracker.data;

import studysessiontracker.datastructure.StudySession;
import studysessiontracker.datastructure.Subject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudySessionListData {
    private List<StudySession> studySessions;


    public StudySessionListData() {
        // initially no study session
        studySessions = new ArrayList<>();
    }

    // add a study session to the existing list of study sessions
    public void addStudySession(StudySession studySession) {
        studySessions.add(studySession);
    }

    // Edit a study session.
    public void replaceStudySession(int index, StudySession studySession) {
        if (index >= 0 && index < studySessions.size()) {
            studySessions.set(index, studySession);
        }
    }

    // Delete a study session
    public void deleteStudySession(StudySession studySession) {
        studySessions.remove(studySession);
    }

    // Clear all study sessions
    public void clearStudySessions() {
        studySessions.clear();
    }


    // return the entire list of study sessions added so far
    public List<StudySession> getAllStudySessions() {
        return new ArrayList<>(studySessions);
    }


    // get the study sessions based on subject for subject filter panel
    public List<StudySession> getStudySessionsBySubject(Subject subject) {
        return studySessions.stream()
                .filter(studySession -> studySession.studyType().toString().equals(subject.toString()))
                .collect(Collectors.toList());
    }

}
