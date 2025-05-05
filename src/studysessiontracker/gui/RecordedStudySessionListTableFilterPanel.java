package studysessiontracker.gui;

import studysessiontracker.datastructure.Subject;
import studysessiontracker.data.StudySessionListData;

import javax.swing.*;
import java.awt.*;

public class RecordedStudySessionListTableFilterPanel extends JPanel {
    private StudySessionListData studySessionListData;
    private RecordedStudySessionListTablePanel recordedStudySessionListTablePanel;
    private JComboBox<Subject> filterComboBox;
    private JButton filterButton;


    public RecordedStudySessionListTableFilterPanel(StudySessionListData studySessionListData, RecordedStudySessionListTablePanel recordedStudySessionListTablePanel) {


        this.studySessionListData = studySessionListData;
        this.recordedStudySessionListTablePanel = recordedStudySessionListTablePanel;

        setLayout(new FlowLayout(FlowLayout.LEFT));

        filterComboBox = new JComboBox<>(Subject.values());
        add(filterComboBox);

        filterButton = new JButton("Filter");
        add(filterButton);


    }


    public JButton getFilterButton() {
        return filterButton;
    }

    public JComboBox<Subject> getFilterComboBox() {
        return filterComboBox;
    }







}
