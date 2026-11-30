package com.example.applebanksystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Random;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;

public class AppleBankUIController {

    private Main app;
    private final LoginController loginController = new LoginController();
    private final AccountController accountController = new AccountController();

    @FXML private TextField loginAccountField;
    @FXML private PasswordField loginPasswordField;

    @FXML private Label regTitleLabel;
    @FXML private Label regIdLabel;
    @FXML private Label regNameLabel;
    @FXML private Label regDobLabel;
    @FXML private Label regIncomeLabel;
    @FXML private Label regEmploymentLabel;

    @FXML private TextField regIdField;
    @FXML private TextField regNameField;
    @FXML private TextField regDobField;
    @FXML private TextField regAddressField;
    @FXML private TextField regEmailField;
    @FXML private TextField regPostalField;
    @FXML private TextField regIncomeField;
    @FXML private TextField regEmploymentField;
    @FXML private ComboBox<String> regAccountTypeCombo;
    @FXML private TextField regPhoneField;
    @FXML private TextArea regCompanyProfileArea;

    @FXML private TextField depositAmountField;
    @FXML private TextField withdrawAmountField;
    @FXML private Label balanceDisplayLabel;
    @FXML private TextArea historyTextArea;

    @FXML private Label detailProfileTypeLabel;
    @FXML private Label detailIdLabel;
    @FXML private Label detailNameLabel;
    @FXML private Label detailDobLabel;
    @FXML private Label detailAddressLabel;
    @FXML private Label detailEmailLabel;
    @FXML private Label detailPostalLabel;
    @FXML private Label detailIncomeLabel;
    @FXML private Label detailEmploymentLabel;
    @FXML private Label detailAccountTypeLabel;
    @FXML private Label detailPhoneLabel;

    public void setApp(Main app) {
        this.app = app;
        populateActiveView();
    }

    private void populateActiveView() {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }

        if (balanceDisplayLabel != null) {
            balanceDisplayLabel.setText("Current Balance: P " + String.format("%.2f", user.getBalance()));
        }

        if (historyTextArea != null) {
            StringBuilder sb = new StringBuilder();
            for (String tx : user.getTransactionHistory()) {
                sb.append("• ").append(tx).append("\n");
            }
            historyTextArea.setText(sb.length() == 0 ? "No transactions found." : sb.toString());
        }

        if (detailNameLabel != null) {
            boolean isBusiness = regCompanyProfileArea != null
                    || (user.getEmployment() != null && user.getEmployment().startsWith("[Business]"));
            setLabel(detailProfileTypeLabel, "Account Category: " + (isBusiness ? "Company / Business" : "Individual"));
            setLabel(detailIdLabel, "ID Number / Registration: " + safe(user.getIdNumber()));
            setLabel(detailNameLabel, "Full Name / Company Name: " + safe(user.getFullName()));
            setLabel(detailDobLabel, "Date of Birth / Incorporation: " + safe(user.getDateOfBirth()));
            setLabel(detailAddressLabel, "Physical Address: " + safe(user.getAddress()));
            setLabel(detailEmailLabel, "Email Address: " + safe(user.getEmail()));
            setLabel(detailPostalLabel, "Postal Address: " + safe(user.getPostal()));
            setLabel(detailIncomeLabel, "Source of Income / Turnover: " + safe(user.getIncome()));
            setLabel(detailEmploymentLabel, "Employment / Shareholder Details: " + safe(user.getEmployment()));
            setLabel(detailAccountTypeLabel, "Account Type: " + safe(user.getAccountType()));
            setLabel(detailPhoneLabel, "Cellphone Number: " + safe(user.getPhone()));
        }
    }

    @FXML
    private void loginAction(ActionEvent event) {
        if (app != null) {
            app.switchScene("login_form.fxml", "Apple Bank - Login");
        }
    }

    @FXML
    private void submitAction(ActionEvent event) {
        submitLoginAction(event);
    }

    @FXML
    private void submitLoginAction(ActionEvent event) {
        if (app == null) {
            return;
        }

        String accNum = firstNonEmpty(
                textOf(loginAccountField),
                loginAccountField == null ? findAccountText(event) : ""
        );
        String password = loginPasswordField != null && loginPasswordField.getText() != null
                ? loginPasswordField.getText()
                : findPasswordText(event);

        if (accNum.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Credentials",
                    "Please enter both your account number and password.");
            return;
        }

        UserAccount user = loginController.login(accNum, password);
        if (user == null) {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid account number or password.");
            return;
        }

        app.setCurrentUser(user);
        app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
    }

    @FXML
    private void resetAction(ActionEvent event) {
        if (loginAccountField != null) {
            loginAccountField.clear();
        }
        if (loginPasswordField != null) {
            loginPasswordField.clear();
        }
        if (event != null && event.getSource() instanceof javafx.scene.Node node && node.getScene() != null) {
            node.getScene().getRoot().lookupAll(".text-field").forEach(n -> {
                if (n instanceof TextField tf) tf.clear();
            });
            node.getScene().getRoot().lookupAll(".password-field").forEach(n -> {
                if (n instanceof PasswordField pf) pf.clear();
            });
        }
    }

    @FXML
    private void registerAction(ActionEvent event) {
        if (app == null) {
            return;
        }

        String personalOption = "Personal (Individual)";
        String businessOption = "Business (Company)";

        ChoiceDialog<String> choiceDialog = new ChoiceDialog<>(
                personalOption,
                personalOption,
                businessOption
        );
        choiceDialog.setTitle("Choose Registration Type");
        choiceDialog.setHeaderText("Choose Registration Type");
        choiceDialog.setContentText("Select whether you are registering a Personal or Business account:");

        Optional<String> result = choiceDialog.showAndWait();
        if (!result.isPresent()) {
            return;
        }

        if (businessOption.equals(result.get())) {
            app.switchScene("register_business.fxml", "Apple Bank - Business Registration");
        } else {
            app.switchScene("register_individual.fxml", "Apple Bank - Personal Registration");
        }
    }

    @FXML
    private void closeAction(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void continueAction(ActionEvent event) {
        if (app == null) {
            return;
        }

        String id = textOf(regIdField);
        String name = textOf(regNameField);
        String dob = textOf(regDobField);
        String address = textOf(regAddressField);
        String email = textOf(regEmailField);
        String postal = textOf(regPostalField);
        String income = textOf(regIncomeField);
        String employment = textOf(regEmploymentField);
        String phone = textOf(regPhoneField);
        String accType = regAccountTypeCombo != null ? regAccountTypeCombo.getValue() : null;

        if (id.isEmpty() || name.isEmpty() || accType == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Information",
                    "Please fill in required fields and select an account type.");
            return;
        }

        if (regCompanyProfileArea != null) {
            String profile = regCompanyProfileArea.getText() != null
                    ? regCompanyProfileArea.getText().trim()
                    : "";
            employment = "[Business] Profile: " + profile + " | Shareholders/Details: " + employment;
        }

        String password = promptNewPassword();
        if (password == null) {
            return;
        }

        double initialBalance;
        if ("Investment Account".equalsIgnoreCase(accType)) {
            Optional<Double> dep = promptAmount("Opening Deposit",
                    "Enter opening deposit for Investment Account (min P500.00):");
            if (!dep.isPresent()) {
                return;
            }
            initialBalance = dep.get();
        } else if ("Cheque Account".equalsIgnoreCase(accType)) {
            initialBalance = 1000.0;
        } else {
            initialBalance = 500.0;
        }

        String accNum = generateNineDigitAccountNumber();
        String today = LocalDate.now().toString();

        Customer customer = new Customer(id, name, dob, address, email, postal, income, employment, phone);
        UserAccount user = new UserAccount(
                accNum, password, id, name, dob, address, email, postal,
                income, employment, accType, phone, today, initialBalance, new ArrayList<>()
        );

        boolean created = loginController.register(customer, user);
        if (!created) {
            showAlert(Alert.AlertType.ERROR, "Registration Failed",
                    "Could not create account. Check password (min 4 chars) and Investment minimum (P500.00).");
            return;
        }

        app.setCurrentUser(user);
        showAlert(Alert.AlertType.INFORMATION, "Account Created",
                "Account Number: " + accNum + "\nBalance: P" + String.format("%.2f", user.getBalance()));
        app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
    }

    @FXML
    private void cancelAction(ActionEvent event) {
        if (app != null) {
            app.switchScene("login_view.fxml", "Apple Banking System");
        }
    }

    @FXML
    private void openDeposit(ActionEvent event) {
        if (app != null) {
            app.switchScene("deposit.fxml", "Apple Bank - Deposit Funds");
        }
    }

    @FXML
    private void openWithdraw(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }
        if (verifyCurrentPassword(user)) {
            app.switchScene("withdraw.fxml", "Apple Bank - Withdraw Funds");
        }
    }

    @FXML
    private void openBalance(ActionEvent event) {
        openViewBalance(event);
    }

    @FXML
    private void openViewBalance(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }
        if (verifyCurrentPassword(user)) {
            app.switchScene("view_balance.fxml", "Apple Bank - Account Balance");
        }
    }

    @FXML
    private void openAccountDetails(ActionEvent event) {
        openViewAccountDetails(event);
    }

    @FXML
    private void openViewAccountDetails(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }
        if (verifyCurrentPassword(user)) {
            app.switchScene("view_account_details.fxml", "Apple Bank - Account Details");
        }
    }

    @FXML
    private void openTransactionHistory(ActionEvent event) {
        openViewHistory(event);
    }

    @FXML
    private void openViewHistory(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }
        if (verifyCurrentPassword(user)) {
            app.switchScene("view_history.fxml", "Apple Bank - Transaction History");
        }
    }

    @FXML
    private void openTransfer(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null || !verifyCurrentPassword(user)) {
            return;
        }

        TextInputDialog targetDialog = new TextInputDialog();
        targetDialog.setTitle("Transfer");
        targetDialog.setHeaderText("Enter recipient 9-digit Account Number:");
        Optional<String> targetOpt = targetDialog.showAndWait();
        if (!targetOpt.isPresent()) {
            return;
        }

        Optional<Double> amtOpt = promptAmount("Transfer", "Enter transfer amount (P):");
        if (!amtOpt.isPresent()) {
            return;
        }

        boolean ok = accountController.transfer(user, targetOpt.get().trim(), amtOpt.get());
        showAlert(ok ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                ok ? "Transfer Complete" : "Transfer Failed",
                ok ? "Balance: P" + String.format("%.2f", user.getBalance())
                        : "Check recipient account number, balance, or withdrawal rules.");
        if (ok) {
            app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
        }
    }

    @FXML
    private void logoutAction(ActionEvent event) {
        if (app != null) {
            app.setCurrentUser(null);
            app.switchScene("login_view.fxml", "Apple Banking System");
        }
    }

    @FXML
    private void processDeposit(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }

        String rawAmount = depositAmountField != null ? depositAmountField.getText() : findFirstTextFieldText(event);
        double amount = parsePositiveDouble(rawAmount);
        if (amount <= 0) {
            showAlert(Alert.AlertType.WARNING, "Invalid Amount", "Enter a valid deposit amount greater than 0.");
            return;
        }

        if (accountController.deposit(user, amount)) {
            showAlert(Alert.AlertType.INFORMATION, "Deposit Successful",
                    "New Balance: P" + String.format("%.2f", user.getBalance()));
            app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
        } else {
            showAlert(Alert.AlertType.ERROR, "Deposit Failed", "Unable to complete deposit.");
        }
    }

    @FXML
    private void processWithdraw(ActionEvent event) {
        UserAccount user = app != null ? app.getCurrentUser() : null;
        if (user == null) {
            return;
        }

        if (!verifyCurrentPassword(user)) {
            return;
        }

        String rawAmount = withdrawAmountField != null ? withdrawAmountField.getText() : findFirstTextFieldText(event);
        double amount = parsePositiveDouble(rawAmount);
        if (amount <= 0) {
            showAlert(Alert.AlertType.WARNING, "Invalid Amount", "Enter a valid withdrawal amount greater than 0.");
            return;
        }

        if (accountController.withdraw(user, amount)) {
            showAlert(Alert.AlertType.INFORMATION, "Withdrawal Successful",
                    "New Balance: P" + String.format("%.2f", user.getBalance()));
            app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
        } else {
            showAlert(Alert.AlertType.ERROR, "Withdrawal Denied",
                    "Check available balance, lock-in period (Savings: 2 yrs, Investment: 6 mos), or minimum balance rules.");
        }
    }

    @FXML
    private void cancelTransaction(ActionEvent event) {
        if (app == null) {
            return;
        }
        if (app.getCurrentUser() != null) {
            app.switchScene("MAINMENU.fxml", "Apple Bank - Main Menu");
        } else {
            app.switchScene("login_view.fxml", "Apple Banking System");
        }
    }

    private String findAccountText(ActionEvent event) {
        if (event == null || !(event.getSource() instanceof javafx.scene.Node node) || node.getScene() == null) {
            return "";
        }
        for (javafx.scene.Node n : node.getScene().getRoot().lookupAll(".text-field")) {
            if (n instanceof TextField tf && tf.getText() != null && !tf.getText().trim().isEmpty()) {
                return tf.getText().trim();
            }
        }
        return "";
    }

    private String findPasswordText(ActionEvent event) {
        if (event == null || !(event.getSource() instanceof javafx.scene.Node node) || node.getScene() == null) {
            return "";
        }
        for (javafx.scene.Node n : node.getScene().getRoot().lookupAll(".password-field")) {
            if (n instanceof PasswordField pf && pf.getText() != null) {
                return pf.getText();
            }
        }
        return "";
    }

    private String findFirstTextFieldText(ActionEvent event) {
        if (event == null || !(event.getSource() instanceof javafx.scene.Node node) || node.getScene() == null) {
            return "";
        }
        for (javafx.scene.Node n : node.getScene().getRoot().lookupAll(".text-field")) {
            if (n instanceof TextField tf && tf.getText() != null) {
                return tf.getText();
            }
        }
        return "";
    }

    private String firstNonEmpty(String primary, String fallback) {
        return (primary != null && !primary.isEmpty()) ? primary : (fallback != null ? fallback : "");
    }

    private String promptNewPassword() {
        Dialog<String> d = new Dialog<>();
        d.setTitle("Set Password");
        d.setHeaderText("Set a password (minimum 4 characters):");
        PasswordField p1 = new PasswordField();
        p1.setPromptText("Password");
        PasswordField p2 = new PasswordField();
        p2.setPromptText("Confirm Password");
        VBox box = new VBox(8, p1, p2);
        d.getDialogPane().setContent(box);
        ButtonType ok = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        d.getDialogPane().getButtonTypes().addAll(ok, ButtonType.CANCEL);
        d.setResultConverter(b -> b == ok ? p1.getText() + "\n" + p2.getText() : null);

        Optional<String> res = d.showAndWait();
        if (!res.isPresent()) {
            return null;
        }
        String[] parts = res.get().split("\n", -1);
        if (parts[0].length() < 4 || !parts[0].equals(parts[1])) {
            showAlert(Alert.AlertType.WARNING, "Password Error",
                    "Passwords must match and be at least 4 characters.");
            return null;
        }
        return parts[0];
    }

    private boolean verifyCurrentPassword(UserAccount user) {
        Dialog<String> d = new Dialog<>();
        d.setTitle("Password Verification");
        d.setHeaderText("Enter your password to continue:");
        PasswordField pf = new PasswordField();
        d.getDialogPane().setContent(pf);
        ButtonType ok = new ButtonType("Confirm", ButtonBar.ButtonData.OK_DONE);
        d.getDialogPane().getButtonTypes().addAll(ok, ButtonType.CANCEL);
        d.setResultConverter(b -> b == ok ? pf.getText() : null);

        Optional<String> res = d.showAndWait();
        if (!res.isPresent()) {
            return false;
        }
        if (res.get().equals(user.getPassword())) {
            return true;
        }
        showAlert(Alert.AlertType.ERROR, "Access Denied", "Incorrect password.");
        return false;
    }

    private Optional<Double> promptAmount(String title, String header) {
        TextInputDialog d = new TextInputDialog();
        d.setTitle(title);
        d.setHeaderText(header);
        Optional<String> res = d.showAndWait();
        if (!res.isPresent()) {
            return Optional.empty();
        }
        double val = parsePositiveDouble(res.get());
        if (val <= 0) {
            showAlert(Alert.AlertType.WARNING, "Invalid Amount", "Enter a positive number.");
            return Optional.empty();
        }
        return Optional.of(val);
    }

    private double parsePositiveDouble(String raw) {
        if (raw == null) {
            return -1;
        }
        try {
            return Double.parseDouble(raw.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private void setLabel(Label label, String text) {
        if (label != null) {
            label.setText(text);
        }
    }

    private String textOf(TextField field) {
        return field != null && field.getText() != null ? field.getText().trim() : "";
    }

    private String safe(String val) {
        return val != null ? val : "";
    }

    private String generateNineDigitAccountNumber() {
        Random rnd = new Random();
        long num = 100_000_000L + (long) (rnd.nextDouble() * 900_000_000L);
        return String.valueOf(num);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
