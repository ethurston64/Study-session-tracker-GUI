package studysessiontracker;

import studysessiontracker.datastructure.*;
import studysessiontracker.gui.*;
import studysessiontracker.data.StudySessionListData;

import javax.swing.*;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        createAndShowGUI();
    }

    private static void createAndShowGUI() {
        JFrame frame;
        frame = new JFrame("Study Session Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Create the object of studysessionlist data that stores the run-time study session data
        // while providing necessary study session list manipulation methods
        StudySessionListData studySessionListData = new StudySessionListData();

        // Create instances of relevant panels
        SingleStudySessionAdditionPanel singleStudySessionAdditionPanel = new SingleStudySessionAdditionPanel();

        SingleStudySessionOperationPanel singleStudySessionOperationPanel = new SingleStudySessionOperationPanel();

        RecordedStudySessionListTablePanel recordedStudySessionListTablePanel = new RecordedStudySessionListTablePanel();


        RecordedStudySessionListTableFilterPanel recordedStudySessionListTableFilterPanel = new RecordedStudySessionListTableFilterPanel(studySessionListData, recordedStudySessionListTablePanel);

        // Create a container panel with vertical BoxLayout
        JPanel containerPanel = new JPanel();
        containerPanel.setLayout(new BoxLayout(containerPanel, BoxLayout.Y_AXIS));

        // Add each of the four panels to the container panel
        containerPanel.add(singleStudySessionAdditionPanel);
        containerPanel.add(singleStudySessionOperationPanel);
        containerPanel.add(recordedStudySessionListTablePanel);
        containerPanel.add(recordedStudySessionListTableFilterPanel);

        // Add the container panel to the frame's center region
        frame.add(containerPanel, BorderLayout.CENTER);


        frame.pack();
        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(false);




        // Listener for clicking save button
        singleStudySessionOperationPanel.getSaveButton().addActionListener(e ->  {
                double duration = singleStudySessionAdditionPanel.getDuration();
                if (duration <= 0) {
                    // show error message
                    JOptionPane.showMessageDialog(singleStudySessionAdditionPanel, "Duration must be greater than zero.", "Invalid Duration", JOptionPane.ERROR_MESSAGE);
                } else {


                    Subject subject = singleStudySessionAdditionPanel.getSubject();
                    StudyType studyType = singleStudySessionAdditionPanel.getStudyType();
                    LocalDate date = singleStudySessionAdditionPanel.getDate();

                    StudySession newStudySession = new StudySession(duration, subject, studyType, date);
                    studySessionListData.addStudySession(newStudySession);
                    recordedStudySessionListTablePanel.updateRecordedStudySessionListTablePanel(studySessionListData.getAllStudySessions());

                }

        });

        EditSingleRecordedStudySessionDialog editSingleRecordedStudySessionDialog = new EditSingleRecordedStudySessionDialog(frame);

        // Edit Button ActionListener
        singleStudySessionOperationPanel.getEditButton().addActionListener(e -> {
            int selectedRow = recordedStudySessionListTablePanel.getRecordeStudySessionIndex();
            if (selectedRow != -1) {
                // get the index
                StudySession selectedSingleStudySession = studySessionListData.getAllStudySessions().get(selectedRow);
                boolean saved = editSingleRecordedStudySessionDialog.showDialog(selectedSingleStudySession);
                if (saved) {
                    StudySession editedSingleStudySession = editSingleRecordedStudySessionDialog.getEditedSingleStudySession();
                    if (editedSingleStudySession != null) {
                        studySessionListData.replaceStudySession(selectedRow, selectedSingleStudySession);
                        recordedStudySessionListTablePanel.updateRecordedStudySessionListTablePanel(studySessionListData.getAllStudySessions());
                    } else {}


                    }

                }
        });

        // Delete Button ActionListener
        singleStudySessionOperationPanel.getDeleteButton().addActionListener(e -> {
            int selectedRow = recordedStudySessionListTablePanel.getRecordeStudySessionIndex();
            if (selectedRow != -1) {
                StudySession selectedStudySession = studySessionListData.getAllStudySessions().get(selectedRow);
                studySessionListData.deleteStudySession(selectedStudySession);
                recordedStudySessionListTablePanel.updateRecordedStudySessionListTablePanel(studySessionListData.getAllStudySessions());
            }
        });

        // Clear Button ActionListener
        singleStudySessionOperationPanel.getClearButton().addActionListener(e -> {
            studySessionListData.clearStudySessions();
            recordedStudySessionListTablePanel.updateRecordedStudySessionListTablePanel(studySessionListData.getAllStudySessions());
        });


        // Filter Button ActionListener

        recordedStudySessionListTableFilterPanel.getFilterButton().addActionListener(e -> {
            Subject selectedSubject = (Subject) recordedStudySessionListTableFilterPanel.getFilterComboBox().getSelectedItem();
            recordedStudySessionListTablePanel.updateRecordedStudySessionListTablePanel(
                    studySessionListData.getStudySessionsBySubject(selectedSubject)
            );
        });




    }
}
