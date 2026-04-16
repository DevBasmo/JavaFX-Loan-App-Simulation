



import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoanApp extends Application{
    private TextField nameField, phoneField, emailField;
    private ComboBox<String>  monthlyIncome,  employmentStatus, loanTenureBox,
            loanPurposeBox,loanAmountBox,avalCollateralBox;
    private ComboBox<Integer> ageBox;
    private TextArea noteArea;
    private ToggleGroup collateralGroup;
    private RadioButton yesButton, noButton;
    private Button submitButton, exitButton, clearButton;

        public static void main(String[] args) {
            launch(args);
        
    }

    @Override
    public void start(Stage stage) {
        
        stage.setTitle("Basmos Loaning App");
        
        ImageView logo = new ImageView (new Image("loan.png"));
        logo.setFitHeight(75);
        logo.setFitWidth(105);
        logo.setPreserveRatio(true);
        
        
        Label heading = new Label("Basmos Loan Application");
        heading.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: #003366");
        
        BorderPane topBanner = new BorderPane();
        topBanner.setLeft(logo);
        topBanner.setCenter(heading);
        BorderPane.setAlignment(logo, Pos.CENTER_LEFT);
        BorderPane.setAlignment(heading, Pos.CENTER);
        topBanner.setPadding(new Insets(10));
        
        
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(140);
        
        
        
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.NEVER);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);
        
        
        //Name Field
        Label fullName = new Label("Full Name:");
        fullName.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366;");
        
        
        nameField = new TextField();
        nameField.setFont(Font.font("Inter", 14));
      
        
        
        //Age Field
        Label age = new Label("Age:");
        age.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        
        ageBox = new ComboBox<>();
        for(int i = 18; i <= 70; i++)
        {
            ageBox.getItems().add(i);
            
        }
        ageBox.setStyle("-fx-font-family: 'Inter'; -fx-font-size: 14px;");
        ageBox.setPromptText("Select Age");
        ageBox.setPrefHeight(30);
        ageBox.setPrefWidth(500);
        ageBox.setMaxWidth(Double.MAX_VALUE);
        
        //Email Field
        
        Label email =new Label("Email:");
        email.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        emailField = new TextField();
        emailField.setFont(Font.font("Inter", 14));
        
        
        //Phone Number Field
        Label phone = new Label("Phone Number:");
        phone.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        
        phoneField = new TextField();
        phoneField.setFont(Font.font("Inter", 14));
        phoneField.setAlignment(Pos.BASELINE_RIGHT);
        
        
        
        //Monthly Income Field
        Label income = new Label("Monthly Income (N):");
        income.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        monthlyIncome  = new ComboBox<>();
        monthlyIncome.getItems().addAll(
                "#50,000", "#100,000", "#150,000", "#200,000",
                "#250,000", "#300,000", "350000", "400000",
                "#500,000", "#1,000,000"
        );
        monthlyIncome.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        monthlyIncome.setPromptText("Select Monthly Income");
        monthlyIncome.setPrefHeight(30);
        monthlyIncome.setPrefWidth(500);
        monthlyIncome.setMaxWidth(Double.MAX_VALUE);
        
        
        
        //Employment Status
        Label employment = new Label("Employment Status:");
        employment.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        employmentStatus = new ComboBox<>();
        employmentStatus.getItems().addAll(
                "Employed", "Self-employed", "Unemployed", "Student"
        );
        employmentStatus.setPromptText("Select Employment Status");
        employmentStatus.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        employmentStatus.setPrefHeight(30);
        employmentStatus.setPrefWidth(500);
        employmentStatus.setMaxWidth(Double.MAX_VALUE);
        
        //Loan Amount
        Label loanAmount = new Label("Loan Amount:");
        loanAmount.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        loanAmountBox = new ComboBox<>();
        loanAmountBox.getItems().addAll(
                "#50,000", "#100,000", "#150,000", "#200,000",
                "#250,000", "#300,000", "#350,000", "#400,000",
                "#500,000", "#1,000,000"
        );
        loanAmountBox.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        loanAmountBox.setPromptText("Select Monthly Income");
        loanAmountBox.setPrefHeight(30);
        loanAmountBox.setPrefWidth(500);
        loanAmountBox.setMaxWidth(Double.MAX_VALUE);
        
        
        //Loan Purpose
        Label loanPurpose =  new Label("Loan Purpose");
        loanPurpose.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        
        loanPurposeBox = new ComboBox<>();
        loanPurposeBox.getItems().addAll(
                "Business", "Education", "Medical", "Other"
        );
        loanPurposeBox.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        loanPurposeBox.setPromptText("Select Loan Purpose");
        loanPurposeBox.setPrefHeight(30);
        loanPurposeBox.setPrefWidth(500);
        loanPurposeBox.setMaxWidth(Double.MAX_VALUE);
        
        
        //Loan Tenure
        Label loanTenure = new Label("Loan Tenure (Months):");
        loanTenure.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        loanTenureBox = new ComboBox<>();
        loanTenureBox.getItems().addAll(
                "3 months", "6 months", "12 months", "24 months"
        );
        loanTenureBox.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        loanTenureBox.setPromptText("Select Loan Tenure");
        loanTenureBox.setPrefHeight(30);
        loanTenureBox.setPrefWidth(500);
        loanTenureBox.setMaxWidth(Double.MAX_VALUE);
        
        
        //Collateral
        Label collateralLabel = new Label("Collateral Available?");
        collateralLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        collateralGroup = new ToggleGroup();
        yesButton = new RadioButton("Yes");
        noButton = new RadioButton("No");
        yesButton.setToggleGroup(collateralGroup);
        noButton.setToggleGroup(collateralGroup);
        HBox collateralBox = new HBox(20, yesButton, noButton);
        
        
        
        //Collateral Available
        Label avalCollateral = new Label("Available Collateral:");
        avalCollateral.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        avalCollateralBox = new ComboBox<>();
        avalCollateralBox.getItems().addAll(
                "Land or property Title (C OF O",
                "Registered Vehicle (with Papers)",
                "Gold or Valuable Jewelry",
                "Fixed Deposit or Bank Savings",
                "Business Equipment or Machinery "
                
        );
        avalCollateralBox.setPromptText("Select Available Collateral");
        avalCollateralBox.setStyle("-fx-font-family: 'Inter'; -fx-font-size:  14px;");
        avalCollateralBox.setPrefHeight(30);
        avalCollateralBox.setPrefWidth(500);
        avalCollateralBox.setMaxWidth(Double.MAX_VALUE);
        
        
        
        
        //Notes
        Label notesLabel = new Label("Additional Notes:");
        notesLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 19px; -fx-text-fill: #003366");
        
        
        noteArea = new TextArea();
        noteArea.setPrefRowCount(3);
        
        
      
        //Submit ButtonButton
        submitButton = new Button("Submit");
        submitButton.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 16px");
        submitButton.setPrefWidth(100);
        submitButton.setOnAction(e ->{
            processLoan();
        }
        );
        
        
        //Clear Button
        clearButton = new Button("Clear");
        clearButton.setStyle("-fx-background-color: #CCCCCC; -fx-text-fill:  black; -fx-font-size: 16px;");
        clearButton.setPrefWidth(100);
        
       // exit Button
        exitButton = new Button("Exit");
        exitButton.setStyle("-fx-background-color: #FF4C4C; -fx-text-fill: white; -fx-font-size: 16px");
        exitButton.setPrefWidth(100);
        exitButton.setOnAction(e -> stage.close());
        
        
        HBox buttonBox = new HBox(20, submitButton,clearButton, exitButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));
        
        
        clearButton.setOnAction(e -> {
            
             nameField.clear();
        phoneField.clear();
        emailField.clear();
        monthlyIncome.setValue(null);
        monthlyIncome.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? monthlyIncome.getPromptText() : item);
               }
           });
        employmentStatus.setValue(null);
        employmentStatus.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? employmentStatus.getPromptText() : item);
               }
           });
        loanPurposeBox.setValue(null);
        loanPurposeBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanPurposeBox.getPromptText() : item);
               }
           });
        loanAmountBox.setValue(null);
        loanAmountBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanAmountBox.getPromptText() : item);
               }
           });
        avalCollateralBox.setValue(null);
        avalCollateralBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? avalCollateralBox.getPromptText() : item);
               }
           });
        
        ageBox.setValue(null);
        ageBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(Integer item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? ageBox.getPromptText() : item.toString());
               }
           });
        noteArea.clear();
        loanTenureBox.setValue(null);
        loanTenureBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanTenureBox.getPromptText() : item);
               }
           });
        collateralGroup.selectToggle(null);
        loanTenureBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanTenureBox.getPromptText() : item);
               }
           });
        });
        
        
        
        
        
        
        
        
        
        grid.add(fullName, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(age, 0, 1);
        grid.add(ageBox, 1, 1);
        grid.add(email, 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(phone, 0, 3);
        grid.add(phoneField, 1, 3);
        grid.add(income, 0, 4);
        grid.add(monthlyIncome, 1, 4);
        grid.add(employment, 0, 5);
        grid.add(employmentStatus, 1, 5);
        grid.add(loanAmount, 0, 6);
        grid.add(loanAmountBox, 1, 6);
        grid.add(loanPurpose, 0, 7);
        grid.add(loanPurposeBox, 1, 7);
        grid.add(loanTenure, 0, 8);
        grid.add(loanTenureBox, 1, 8);
        grid.add(collateralLabel, 0, 9);
        grid.add(collateralBox, 1, 9);
        grid.add(avalCollateral, 0, 10);
        grid.add(avalCollateralBox, 1, 10);
        grid.add(notesLabel, 0, 11);
        
        grid.add(noteArea, 1, 11);
        
        
        
        
       
        
        VBox root = new VBox(5, topBanner, grid, buttonBox);
        root.setPadding(new Insets(20));
        
        ScrollPane scrollpane = new ScrollPane(root);
        scrollpane.setFitToWidth(true);
        scrollpane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollpane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        
        
        Scene scene = new Scene( scrollpane, 1000,500);
        stage.setScene(scene);
        stage.show();
        
        grid.requestFocus();
    }
    
   
     //Calculate Score
    public int calculateCreditScore(double income, double loanAmount, String employmentStatuss)
    {
        int score = 0;
        if( income >= 100000) score +=40;
        else if(income >= 50000) score += 30;
        else if(income >= 20000) score +=20;
        else score += 10;
        
        if(loanAmount < income * 0.5) score += 30;
        else if(loanAmount < income) score += 15;
        
        if(employmentStatuss.equalsIgnoreCase("Employed")) score +=30;
        else if (employmentStatuss.equalsIgnoreCase("Self-employed")) score+=20;
        else score += 5;
        
        return score;
    }
   
    
    private void processLoan()
    {
        if(!validateInuts())
        {
            return;
        }
        
        String name = nameField.getText();
        String iCome = monthlyIncome.getValue().replaceAll("[^\\d.]", "").trim();
        double income = Double.parseDouble(iCome);
        
        String lAmount = loanAmountBox.getValue().replaceAll("[^\\d.]", "").trim();
        double loanAmount = Double.parseDouble(lAmount);
        String employmentStatuss = employmentStatus.getValue();
        
        int creditScore = calculateCreditScore(income, loanAmount, employmentStatuss);
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Loan Result");
        
        if(creditScore >= 40)
        {
            alert.setHeaderText("Loan Approved");
            alert.setContentText("Hello "+ name + ",\n\nYour loan has been approved!\n"+
                    "Credit Score: " + creditScore + "\n" +
                    "Loan Amount: #" + loanAmount
                    );
        }else{
            alert.setHeaderText("Loan Declined ");
            alert.setContentText("Sorry " + name + ",your loan application was declined.\n" +
                    "Credit Score: " + creditScore + "\n" +
                    "Try again with higher income or lower loan request."
                    );
        }
        alert.showAndWait();
        
        nameField.clear();
        phoneField.clear();
        emailField.clear();
        monthlyIncome.setValue(null);
        monthlyIncome.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? monthlyIncome.getPromptText() : item);
               }
           });
        employmentStatus.setValue(null);
        employmentStatus.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? employmentStatus.getPromptText() : item);
               }
           });
        loanPurposeBox.setValue(null);
        loanPurposeBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanPurposeBox.getPromptText() : item);
               }
           });
        loanAmountBox.setValue(null);
        loanAmountBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanAmountBox.getPromptText() : item);
               }
           });
        avalCollateralBox.setValue(null);
        avalCollateralBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? avalCollateralBox.getPromptText() : item);
               }
           });
        
        ageBox.setValue(null);
        ageBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(Integer item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? ageBox.getPromptText() : item.toString());
               }
           });
        noteArea.clear();
        loanTenureBox.setValue(null);
        loanTenureBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanTenureBox.getPromptText() : item);
               }
           });
        collateralGroup.selectToggle(null);
        loanTenureBox.setButtonCell(new ListCell<>() {
               
               protected void updateItem(String item, boolean empty)
               {
                   super.updateItem(item, empty);
                   setText(empty || item == null ? loanTenureBox.getPromptText() : item);
               }
           });
    }
    
    
    
    //Dsiplay Message for invalid Input
    private void showAlert(String title, String message)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    //Validate input method
    private boolean validateInuts()
            {
                StringBuilder errors = new StringBuilder();
                String name = nameField.getText().trim();
                
                
                //name
                if (name == null || !name.matches("^[A-Za-z][A-Za-z\\s'\\-]{1,49}$"))
                {
                    errors.append("\u2022 Full name is required.\n");
                    nameField.setStyle("-fx-border-color: red;");
                    
                }else{
                    nameField.setStyle("");
                }
                
                //age
                Integer age = ageBox.getValue();
         
                if( age == null || age < 18)
                {
                    errors.append("\u2022 Select Age.\n");
                    ageBox.setStyle("-fx-border-color: red;");                  
                }else{ageBox.setStyle("");
                
                
                }
                //Email
                String email = emailField.getText();
                
                if( email == null || !email.matches("^\\S+@\\S+\\.\\S+$"))
                {
                    errors.append("\u2022 Enter a valide email adddress.\n");
                    emailField.setStyle("-fx-border-color: red;");
                }else{emailField.setStyle("");
                }
                
                //phonenumber
                String phone = phoneField.getText();
                
                if(phone == null || !phone.matches("\\d{10,15}"))
                {
                    errors.append("\u2022 Phone number must be 10-15 digit.\n");
                    phoneField.setStyle("-fx-border-color: red;");
                }else{
                    phoneField.setStyle("");
                }
                
                //Income
                if(monthlyIncome.getValue() == null || monthlyIncome.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select monthly Income.\n");
                    monthlyIncome.setStyle("-fx-border-color: red;");               }
                else{
                    monthlyIncome.setStyle("");
                
                }
                //Employment status
                if (employmentStatus.getValue() == null || employmentStatus.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select employment status.\n");
                    employmentStatus.setStyle("-fx-border-color: red;");
                }else{
                    employmentStatus.setStyle("");
                }
                
                //Loan Amount
                if (loanAmountBox.getValue() == null || loanAmountBox.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select loan amount.\n");
                    loanAmountBox.setStyle("-fx-border-color: red;");
                }else{
                    loanAmountBox.setStyle("");
                }
                
                //Loan Puprpose
                if (loanPurposeBox.getValue() == null || loanPurposeBox.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select loan purpose.\n");
                    loanPurposeBox.setStyle("-fx-border-color: red;");
                }else{
                    loanPurposeBox.setStyle("");
                }
                
                //Loan Tenure Box
                if (loanTenureBox.getValue() == null || loanTenureBox.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select loan tenure.\n");
                    loanTenureBox.setStyle("-fx-border-color: red;");
                }else{
                    loanTenureBox.setStyle("");
                }
                
                //Collateral toggle
                if (collateralGroup.getSelectedToggle() == null){
                    errors.append("\u2022 Please select(yes/no)if collateral is available.\n");
                    yesButton.setStyle("-fx-border-color: red;");
                    noButton.setStyle("-fx-border-color: red;");
                }else{
                    yesButton.setStyle("");
                    noButton.setStyle("");
                    
                }
                
                //collateral Box
                 if (avalCollateralBox.getValue() == null || avalCollateralBox.getValue().trim().isEmpty())
                {
                    errors.append("\u2022 Please select available collateral.\n");
                    avalCollateralBox.setStyle("-fx-border-color: red;");
                }else{
                    avalCollateralBox.setStyle("");
                }
               
                
                
                
                
                    
                
                
                
                if( errors.length() >0)
                {
                    showAlert("Input Validation Error", errors.toString());
                    return false;
                }
                return true;
    
                
            }
            
    
    
    
}
