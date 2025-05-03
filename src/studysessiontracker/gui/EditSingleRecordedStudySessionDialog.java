package studysessiontracker.gui;

import studysessiontracker.datastructure.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class EditSingleRecordedStudySessionDialog extends JDialog {
    private final JTextField durationField = new JTextField(10);

    private final JComboBox<Subject> subjectComboBox = new JComboBox<>(Subject.values());
    private final JComboBox<StudyType> studyTypeComboBox = new JComboBox<>(StudyType.values());
    private final JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
    private boolean saved = false;

    public EditSingleRecordedStudySessionDialog(Frame owner) {
        super(owner, "Edit Study Session", true);
        setLayout(new GridLayout(0, 2));

        add(new JLabel("Duration:"));
        add(durationField);

        add(new JLabel("Subject:"));
        add(subjectComboBox);


        add(new JLabel("Study Type:"));
        add(studyTypeComboBox);


        add(new JLabel("Date:"));
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        add(dateSpinner);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            saved = true;
            setVisible(false); // do not show dialog unless a to-be-edited study session is selected
        });
        add(saveButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> setVisible(false));
        add(cancelButton);

        pack();
    }

    public boolean showDialog(StudySession studySession) {
        // Initialize dialog fields with study session details
        durationField.setText(String.valueOf(studySession.duration()));
        subjectComboBox.setSelectedItem(studySession.subject());
        studyTypeComboBox.setSelectedItem(studySession.studyType());
        dateSpinner.setValue(java.sql.Date.valueOf(studySession.date()));

        saved = false; // Reset saved state

        // Set location relative to the owner frame
        setLocationRelativeTo(getOwner());

        setVisible(true); // Show dialog

        return saved; // Return true if saved, false otherwise
    }

    public StudySession getEditedSingleStudySession() {
        double duration = Double.parseDouble(durationField.getText());
        if (duration <= 0) {
            // show error message
            JOptionPane.showMessageDialog(this, "Duration must be greater than zero.", "Invalid Duration", JOptionPane.ERROR_MESSAGE);
            return null;
        } else {
            Subject subject = (Subject) subjectComboBox.getSelectedItem();
            StudyType studyType = (StudyType) studyTypeComboBox.getSelectedItem();
            Date date = (Date) dateSpinner.getValue();
            LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            return new StudySession(duration, subject, studyType, localDate);
        }

    }
}
