package studysessiontracker.datastructure;

import javax.swing.table.AbstractTableModel;
import java.util.List;


public class RecordedStudySessionListTable extends AbstractTableModel {
    private final String[] columnNames = {"Duration", "Subject", "Study Type", "Date"};
    private List<StudySession> studySessions;

    public RecordedStudySessionListTable(List<StudySession> studySessions) {
        this.studySessions = studySessions;
    }



    @Override
    public int getRowCount() {
        return studySessions.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StudySession studySession = studySessions.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> studySession.duration();
            case 1 -> studySession.studyType().getDisplayName();
            case 2 -> studySession.subject().getDisplayName();
            case 3 -> studySession.date().toString();
            default -> null;
        };
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }


    public void resetStudySessionsTable(List<StudySession> studySessions) {
        this.studySessions = studySessions;
        this.fireTableDataChanged(); // Notifies the table that the data has changed
    }
}
