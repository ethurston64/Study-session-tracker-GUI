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







