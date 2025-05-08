# Assignment 3 Report

**Important:please do not alter the template or provide any personal information**


### Bug 1
* bug type:
```
Arraylist declaration missing brackets
```
* original code containing the bug:
```
studySessions = new ArrayList<>;
```
* fix:
```
studySessions = new ArrayList<>();
```

### Bug 2 
* bug type:
```
Variables filterComboBox and filterButton defined out of the scope of the methods in RecordedStudySessionListTableFilterPanel
```
* original code containing the bug:
```
public class RecordedStudySessionListTableFilterPanel extends JPanel {
    private StudySessionListData studySessionListData;
    private RecordedStudySessionListTablePanel recordedStudySessionListTablePanel;


    public RecordedStudySessionListTableFilterPanel(StudySessionListData studySessionListData, RecordedStudySessionListTablePanel recordedStudySessionListTablePanel) {

        JComboBox<Subject> filterComboBox;
        private JButton filterButton;
```
* fix:
```
public class RecordedStudySessionListTableFilterPanel extends JPanel {
    private StudySessionListData studySessionListData;
    private RecordedStudySessionListTablePanel recordedStudySessionListTablePanel;
    private JComboBox<Subject> filterComboBox;
    private JButton filterButton;


    public RecordedStudySessionListTableFilterPanel(StudySessionListData studySessionListData, RecordedStudySessionListTablePanel recordedStudySessionListTablePanel) {


```


### Bug 3
* bug type:
```
The variable duration in Main should have been a double and not an instance of the Duration class
```
* original code containing the bug:
```
Duration duration = singleStudySessionAdditionPanel.getDuration();            
```
* fix:
```
double duration = singleStudySessionAdditionPanel.getDuration();
               
```

### Bug 4
* bug type:
```
Method clearStudySessions not called properly in Main
```
* original code containing the bug:
```
singleStudySessionOperationPanel.getClearButton().addActionListener(e -> {
            clearStudySessions();
```
* fix:
```
 singleStudySessionOperationPanel.getClearButton().addActionListener(e -> {
            studySessionListData.clearStudySessions();
```

### Bug 5
* bug type:
```
Frame was set to not be visible 
```
* original code containing the bug:
```
frame.setVisible(false);
```
* fix:
```
 frame.setVisible(true);
```

### Bug 6
* bug type:
```
The array of months starts at 0 but the program was expecting the months to be 1-12 
```
* original code containing the bug:
```
int month = monthComboBox.getSelectedIndex();
```
* fix:
```
int month = monthComboBox.getSelectedIndex() + 1;
```

### Bug 7
* bug type:
```
Edit is not functional due to a line of code in Main where it was trying to replace the session with the same session
```
* original code containing the bug:
```
studySessionListData.replaceStudySession(selectedRow, selectedSingleStudySession);
```
* fix:
```
studySessionListData.replaceStudySession(selectedRow, editedSingleStudySession);
```

### Bug 8
* bug type:
```
The subject filter was not working because the getStudySessionsBySubject method was trying to filter the type rather than the subject
```
* original code containing the bug:
```
.filter(studySession -> studySession.studyType().toString().equals(subject.toString()))
```
* fix:
```
.filter(studySession -> studySession.subject() == subject)
```

### Bug 9
* bug type:
```
The headers for the columns study type and subject were the wrong way round 
```
* original code containing the bug:
```
private final String[] columnNames = {"Duration", "Subject", "Study Type", "Date"};
```
* fix:
```
private final String[] columnNames = {"Duration", "Study Type", "Subject", "Date"};
```

### Bug 10
* bug type:
```
 Logic was the wrong way round
```
* original code containing the bug:
```
if (duration >= 0) {
```
* fix:
```
if (duration <= 0) {
```




