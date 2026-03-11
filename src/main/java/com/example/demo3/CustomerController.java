package com.example.demo3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerController {

    /* =========================
            UI COMPONENT
       ========================= */

    @FXML
    private TextField idField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField birthDateField;

    @FXML
    private TableView<Customer> customerTable;

    @FXML
    private TableColumn<Customer,Integer> idColumn;

    @FXML
    private TableColumn<Customer,String> firstNameColumn;

    @FXML
    private TableColumn<Customer,String> lastNameColumn;

    @FXML
    private TableColumn<Customer,String> birthDateColumn;


    /* =========================
            DATABASE
       ========================= */

    ConnectJDBC connect = new ConnectJDBC();


    /* =========================
            INITIALIZE
       ========================= */

    @FXML
    public void initialize(){

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        birthDateColumn.setCellValueFactory(new PropertyValueFactory<>("birthDate"));

        loadCustomer();
    }


    /* =========================
            LOAD DATA
       ========================= */

    public void loadCustomer(){

        ObservableList<Customer> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM customer";

        try{

            Connection conn = connect.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Customer c = new Customer(

                        rs.getInt("id"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("birthDate")

                );

                list.add(c);
            }

            customerTable.setItems(list);

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }


    /* =========================
            ADD CUSTOMER
       ========================= */

    @FXML
    public void addCustomer(){

        String sql = "INSERT INTO customer(firstName,lastName,birthDate) VALUES(?,?,?)";

        try{

            Connection conn = connect.connect();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,firstNameField.getText());
            ps.setString(2,lastNameField.getText());
            ps.setString(3,birthDateField.getText());

            ps.executeUpdate();

            System.out.println("Add thành công");

            loadCustomer();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }


    /* =========================
            UPDATE CUSTOMER
       ========================= */

    @FXML
    public void updateCustomer(){

        String sql = "UPDATE customer SET firstName=?, lastName=?, birthDate=? WHERE id=?";

        try{

            Connection conn = connect.connect();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,firstNameField.getText());
            ps.setString(2,lastNameField.getText());
            ps.setString(3,birthDateField.getText());
            ps.setInt(4,Integer.parseInt(idField.getText()));

            ps.executeUpdate();

            System.out.println("Update thành công");

            loadCustomer();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }


    /* =========================
            DELETE CUSTOMER
       ========================= */

    @FXML
    public void deleteCustomer(){

        String sql = "DELETE FROM customer WHERE id=?";

        try{

            Connection conn = connect.connect();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,Integer.parseInt(idField.getText()));

            ps.executeUpdate();

            System.out.println("Delete thành công");

            loadCustomer();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}