package com.lab5;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/** JavaFX School Management System: login, students, teachers, grades, CRUD and TableView. */
public class SchoolManagementApp extends Application{
 private final ObservableList<Person> students=FXCollections.observableArrayList(),teachers=FXCollections.observableArrayList();
 private final ObservableList<Grade> grades=FXCollections.observableArrayList();
 public void start(Stage stage){stage.setTitle("Dragon Ball Academy - School Management");login(stage);}
 private void login(Stage stage){
  Label title=new Label("DRAGON BALL ACADEMY");title.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#9b3b13;");
  TextField user=new TextField();user.setPromptText("Username");PasswordField pass=new PasswordField();pass.setPromptText("Password");
  Label msg=new Label("Demo account: admin / admin123");Button go=new Button("LOGIN");go.setDefaultButton(true);
  go.setStyle("-fx-background-color:#e87519;-fx-text-fill:white;-fx-font-weight:bold;-fx-padding:9 30;");
  go.setOnAction(e->{if(user.getText().equals("admin")&&pass.getText().equals("admin123"))dashboard(stage);else msg.setText("Incorrect username or password.");});
  VBox card=new VBox(13,title,new Label("School Management System"),user,pass,go,msg);card.setPadding(new Insets(32));card.setMaxWidth(390);
  card.setStyle("-fx-background-color:#fff7e8;-fx-border-color:#f0a43a;-fx-border-width:2;-fx-background-radius:12;-fx-border-radius:12;");
  StackPane pane=new StackPane(card);pane.setStyle("-fx-background-color:linear-gradient(to bottom right,#ffcc68,#e7efff);");stage.setScene(new Scene(pane,900,620));stage.show();
 }
 private void dashboard(Stage stage){
  TabPane tabs=new TabPane();tabs.getTabs().add(personTab("Students","Student",students));tabs.getTabs().add(personTab("Teachers","Teacher",teachers));tabs.getTabs().add(gradeTab());
  Button logout=new Button("Logout");logout.setOnAction(e->login(stage));Label banner=new Label("DRAGON BALL ACADEMY | Administration Dashboard");banner.setStyle("-fx-font-size:17px;-fx-font-weight:bold;-fx-text-fill:#963c12;");
  HBox top=new HBox(banner,new Region(),logout);HBox.setHgrow(top.getChildren().get(1),Priority.ALWAYS);top.setPadding(new Insets(12));top.setStyle("-fx-background-color:#ffe1a5;");
  BorderPane root=new BorderPane(tabs);root.setTop(top);root.setStyle("-fx-background-color:#fffaf0;");stage.setScene(new Scene(root,1050,680));
 }
 private Tab personTab(String tabName,String type,ObservableList<Person> data){
  TableView<Person> table=new TableView<>(data);TableColumn<Person,String> id=new TableColumn<>("ID");id.setCellValueFactory(c->c.getValue().id);
  TableColumn<Person,String> name=new TableColumn<>("Full name");name.setCellValueFactory(c->c.getValue().name);
  TableColumn<Person,String> detail=new TableColumn<>(type.equals("Student")?"Class / Group":"Subject");detail.setCellValueFactory(c->c.getValue().detail);
  table.getColumns().addAll(id,name,detail);table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
  TextField fi=new TextField();fi.setPromptText("ID");TextField fn=new TextField();fn.setPromptText("Full name");TextField fd=new TextField();fd.setPromptText(type.equals("Student")?"Class / Group":"Subject");
  Button add=new Button("Add"),update=new Button("Update selected"),delete=new Button("Delete selected"),clear=new Button("Clear");
  add.setOnAction(e->{if(!filled(fi,fn,fd)){info("Fill in all fields.");return;}if(data.stream().anyMatch(p->p.id.get().equalsIgnoreCase(fi.getText().trim()))){info("ID already exists.");return;}data.add(new Person(fi.getText(),fn.getText(),fd.getText()));clear(fi,fn,fd);});
  update.setOnAction(e->{Person p=table.getSelectionModel().getSelectedItem();if(p==null){info("Select a row first.");return;}if(!filled(fi,fn,fd)){info("Fill in all fields.");return;}if(data.stream().anyMatch(q->q!=p&&q.id.get().equalsIgnoreCase(fi.getText().trim()))){info("ID already used.");return;}p.id.set(fi.getText().trim());p.name.set(fn.getText().trim());p.detail.set(fd.getText().trim());table.refresh();});
  delete.setOnAction(e->{Person p=table.getSelectionModel().getSelectedItem();if(p==null)info("Select a row first.");else{if(type.equals("Student"))grades.removeIf(g->g.studentId.get().equals(p.id.get()));data.remove(p);}});
  table.getSelectionModel().selectedItemProperty().addListener((o,old,p)->{if(p!=null){fi.setText(p.id.get());fn.setText(p.name.get());fd.setText(p.detail.get());}});
  clear.setOnAction(e->clear(fi,fn,fd));VBox box=new VBox(12,new Label(type+" registration and management"),new HBox(8,fi,fn,fd),new HBox(8,add,update,delete,clear),table);box.setPadding(new Insets(16));VBox.setVgrow(table,Priority.ALWAYS);return new Tab(tabName,box);
 }
 private Tab gradeTab(){
  TableView<Grade> table=new TableView<>(grades);TableColumn<Grade,String> sid=new TableColumn<>("Student ID");sid.setCellValueFactory(c->c.getValue().studentId);
  TableColumn<Grade,String> sub=new TableColumn<>("Subject");sub.setCellValueFactory(c->c.getValue().subject);TableColumn<Grade,String> mark=new TableColumn<>("Grade / 20");mark.setCellValueFactory(c->c.getValue().mark);
  table.getColumns().addAll(sid,sub,mark);table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
  TextField fi=new TextField();fi.setPromptText("Existing student ID");TextField fs=new TextField();fs.setPromptText("Subject");TextField fm=new TextField();fm.setPromptText("Grade (0-20)");
  Button add=new Button("Add grade"),update=new Button("Update selected"),delete=new Button("Delete selected"),clear=new Button("Clear");
  add.setOnAction(e->{if(!validGrade(fi,fs,fm))return;grades.add(new Grade(fi.getText(),fs.getText(),fm.getText()));clear(fi,fs,fm);});
  update.setOnAction(e->{Grade g=table.getSelectionModel().getSelectedItem();if(g==null){info("Select a grade row first.");return;}if(!validGrade(fi,fs,fm))return;g.studentId.set(fi.getText().trim());g.subject.set(fs.getText().trim());g.mark.set(fm.getText().trim());table.refresh();});
  delete.setOnAction(e->{Grade g=table.getSelectionModel().getSelectedItem();if(g==null)info("Select a grade row first.");else grades.remove(g);});
  table.getSelectionModel().selectedItemProperty().addListener((o,old,g)->{if(g!=null){fi.setText(g.studentId.get());fs.setText(g.subject.get());fm.setText(g.mark.get());}});
  clear.setOnAction(e->clear(fi,fs,fm));VBox box=new VBox(12,new Label("Grade management"),new HBox(8,fi,fs,fm),new HBox(8,add,update,delete,clear),table);box.setPadding(new Insets(16));VBox.setVgrow(table,Priority.ALWAYS);return new Tab("Grades",box);
 }
 private boolean validGrade(TextField id,TextField subject,TextField mark){
  if(id.getText().isBlank()||subject.getText().isBlank()){info("Fill in all grade fields.");return false;}
  if(students.stream().noneMatch(s->s.id.get().equalsIgnoreCase(id.getText().trim()))){info("Register this student first; Student ID must exist.");return false;}
  try{double n=Double.parseDouble(mark.getText().trim());if(n<0||n>20)throw new NumberFormatException();return true;}catch(NumberFormatException e){info("Grade must be a number from 0 to 20.");return false;}
 }
 private boolean filled(TextField...f){for(TextField x:f)if(x.getText().isBlank())return false;return true;}
 private void clear(TextField...f){for(TextField x:f)x.clear();}
 private void info(String s){new Alert(Alert.AlertType.INFORMATION,s,ButtonType.OK).showAndWait();}
 public static class Person{final SimpleStringProperty id,name,detail;Person(String i,String n,String d){id=new SimpleStringProperty(i.trim());name=new SimpleStringProperty(n.trim());detail=new SimpleStringProperty(d.trim());}}
 public static class Grade{final SimpleStringProperty studentId,subject,mark;Grade(String i,String s,String m){studentId=new SimpleStringProperty(i.trim());subject=new SimpleStringProperty(s.trim());mark=new SimpleStringProperty(m.trim());}}
 public static void main(String[]args){launch(args);}
}
