package studysessiontracker.gui;

import studysessiontracker.datastructure.StudySession;
import studysessiontracker.datastructure.RecordedStudySessionListTable;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RecordedStudySessionListTablePanel extends JPanel {
    private RecordedStudySessionListTable recordedStudySessionListTable;
    private JTable jrecordedStudySessionsTable;


    public RecordedStudySessionListTablePanel() {
        setLayout(new BorderLayout());

        // Initially empty and ready to be added or exported
        recordedStudySessionListTable = new RecordedStudySessionListTable(new ArrayList<>());
        jrecordedStudySessionsTable = new JTable(recordedStudySessionListTable);

        JScrollPane scrollPane = new JScrollPane(jrecordedStudySessionsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void updateRecordedStudySessionListTablePanel(List<StudySession> studySessions) {
        recordedStudySessionListTable.resetStudySessionsTable(studySessions);
    }


   // method to select the saved study session for further manipulation
    public int getRecordeStudySessionIndex() {
        return jrecordedStudySessionsTable.getSelectedRow(); // Returns -1 if no row is selected
    }


}
