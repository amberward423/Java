
package currencyconverter;

import currencyconverter.application.CurrencyConverterController;
import currencyconverter.entity.Currency;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class CurrencyConverterView {
    private TextField amountField;
    private Button convertButton;
    private Button addButton;
    private Label convertedamount;
    private Label title;
    private Label instruct1;
    private Label instruct2;
    private Label instruct3;
    private ComboBox<Currency> sourceCurrency;
    private ComboBox<Currency> targetCurrency;
    private CurrencyConverterController controller;

    public CurrencyConverterView(Stage stage) {
        amountField = new TextField();
        convertButton = new Button("Convert");
        addButton = new Button("Add Currency");

        convertedamount = new Label();
        title = new Label();
        instruct1 = new Label();
        instruct2 = new Label();
        instruct3 = new Label();
        controller = new CurrencyConverterController();
        title.setText("Currency Converter");
        instruct1.setText("1.) Enter the amount you want to convert.");
        instruct2.setText("2.) Select the currency you're converting from and the currency you're converting to.");
        instruct3.setText("3.) Click Convert to display the result.");

        ArrayList<Currency> currencies = new ArrayList<>();
        try{
            currencies.addAll(controller.getCurrencies());
        } catch (Exception e) {
            convertedamount.setText("The application couldn't load currencies from the database.");
        }
        sourceCurrency = new ComboBox<>();
        targetCurrency = new ComboBox<>();


        if (!currencies.isEmpty()){
            sourceCurrency.getItems().addAll(currencies);
            targetCurrency.getItems().addAll(currencies);

        }else{
            convertedamount.setText("The application couldn't load the currencies from the database.");
        }



        VBox root = new VBox();
        root.getChildren().add(title);
        root.getChildren().add(instruct1);
        root.getChildren().add(instruct2);
        root.getChildren().add(instruct3);
        root.getChildren().add(amountField);
        root.getChildren().add(sourceCurrency);
        root.getChildren().add(targetCurrency);
        root.getChildren().add(convertButton);
        root.getChildren().add(addButton);
        root.getChildren().add(convertedamount);




        convertButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                double amount;

                if (amountField.getText().isBlank()) {
                    convertedamount.setText("Please enter an amount");
                    return;
                }

                try {
                    amount = Double.parseDouble(amountField.getText());
                } catch (NumberFormatException e) {
                    convertedamount.setText("Please enter a number");
                    return;
                }

                Currency source = sourceCurrency.getValue();
                Currency target = targetCurrency.getValue();

                double meaning = 0;
                try {
                    meaning = controller.convertCurrency(amount, source, target);
                    convertedamount.setText(String.valueOf(meaning));
                } catch (SQLException e) {
                    convertedamount.setText("Database error. Please try again.");                }
            }
        });
        addButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                Stage addCurrencyStage = new Stage();
                VBox root = new VBox();
                TextField abbreviationField = new TextField();
                TextField nameField = new TextField();
                TextField rateField = new TextField();
                Label abbreviationFieldlab = new Label();
                Label nameFieldlab = new Label();
                Label rateFieldlab = new Label();
                abbreviationFieldlab.setText("Currency abbreviation");
                nameFieldlab.setText("Currency name");
                rateFieldlab.setText("Exchange rate");
                Button saveCurrencyButton = new Button("Add Currency");
                saveCurrencyButton.setOnAction(new EventHandler<ActionEvent>() {
                                                   public void handle(ActionEvent event) {
                                                       String abb = abbreviationField.getText();
                                                       String name = nameField.getText();
                                                       double rat;
                                                       try{
                                                           rat = Double.parseDouble(rateField.getText());
                                                       } catch (NumberFormatException e) {
                                                           convertedamount.setText("Please enter a valid exchange rate.");
                                                           return;
                                                       }
                                                       Currency newCurrency = new Currency(abb, name, rat);
                                                       try {
                                                           controller.addCurrency(newCurrency);
                                                       }catch (Exception e){
                                                           convertedamount.setText("Could not save currency. Please try again.");
                                                           return;

                                                       }
                                                       addCurrencyStage.close();
                                                   }
                                               });


                root.getChildren().add(abbreviationFieldlab);
                root.getChildren().add(abbreviationField);
                root.getChildren().add(nameFieldlab);
                root.getChildren().add(nameField);
                root.getChildren().add(rateFieldlab);
                root.getChildren().add(rateField);
                root.getChildren().add(saveCurrencyButton);
                Scene scene = new Scene(root);
                scene.getStylesheets().add("style.css");
                addCurrencyStage.setScene(scene);
                addCurrencyStage.show();



            }
        });

        Scene scene = new Scene(root);
        scene.getStylesheets().add("style.css");
        stage.setScene(scene);
        stage.show();
    }
}
