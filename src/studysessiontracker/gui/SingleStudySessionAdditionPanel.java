package studysessiontracker.gui;

import studysessiontracker.datastructure.*;

import javax.swing.*;
import java.awt.*;
import java.util.stream.IntStream;
import java.time.LocalDate;

public class SingleStudySessionAdditionPanel extends JPanel {
    private final JTextField durationField;
    private final JComboBox<StudyType> studyTypeJComboBox;
    private final JComboBox<Subject> subjectJComboBox;
    private final JComboBox<Integer> dayComboBox;
    private final JComboBox<String> monthComboBox;
    private final JComboBox<Integer> yearComboBox;


    public SingleStudySessionAdditionPanel() {
        setLayout(new GridLayout(4, 4)); // Adjust layout as needed

        add(new JLabel("Duration (hour):"));
        durationField = new JTextField();
        add(durationField);



        add(new JLabel("Subject:"));
        subjectJComboBox = new JComboBox<>(Subject.values());
        add(subjectJComboBox);

        add(new JLabel("Study type:"));
        studyTypeJComboBox = new JComboBox<>(StudyType.values());
        add(studyTypeJComboBox);

        add(new JLabel("Date:"));
        // Day, month, and year combo boxes
        dayComboBox = new JComboBox<>(IntStream.rangeClosed(1, 31).boxed().toArray(Integer[]::new));
        monthComboBox = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        yearComboBox = new JComboBox<>(IntStream.rangeClosed(1900, 2100).boxed().toArray(Integer[]::new));
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.add(dayComboBox);
        datePanel.add(monthComboBox);
        datePanel.add(yearComboBox);
        add(datePanel);



    }




    public double getDuration() {
        try {
            return Double.parseDouble(durationField.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public Subject getSubject() {
        return (Subject) subjectJComboBox.getSelectedItem();
    }
    public StudyType getStudyType() {
        return (StudyType) studyTypeJComboBox.getSelectedItem();
    }

    public LocalDate getDate() {
        // Construct and return a LocalDate object from the date components
        // with dayComboBox, monthComboBox, yearComboBox
        Integer day = (Integer) dayComboBox.getSelectedItem();
        int month = monthComboBox.getSelectedIndex() + 1;
        Integer year = (Integer) yearComboBox.getSelectedItem();

        if (day == null || year == null) {
            // Handle the case where day or year is null as they are objects ,
            return null;
        }

        return LocalDate.of(year, month, day);
    }
}