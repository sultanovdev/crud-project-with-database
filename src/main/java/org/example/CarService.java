package org.example;

import lombok.SneakyThrows;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.example.DataBase.*;

public class CarService {


    public void createCar() {
        System.out.println("Enter car name:");
        String carName = scannerStr.nextLine();
        System.out.println("Enter car color:");
        String carColor = scannerStr.nextLine();
        System.out.println("Enter car price:");
        double carPrice = scannerInt.nextDouble();
        System.out.println("Enter car year:");
        int carYear = scannerInt.nextInt();

        String sql = "insert into cars(name,color,price,year) values (?, ?, ?, ?)";

        try (Connection connn = DBConnection.getConnection();
             PreparedStatement ps = connn.prepareStatement(sql)
        ) {
            ps.setString(1, carName);
            ps.setString(2, carColor);
            ps.setDouble(3, carPrice);
            ps.setInt(4, carYear);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Car has been created successfully");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void updateCar() {
        showCars();
        System.out.println("Enter car id ");
        int id = scannerInt.nextInt();
        System.out.println("Enter car  new name:");
        String carName = scannerStr.nextLine();
        System.out.println("Enter car color:");
        String carColor = scannerStr.nextLine();
        System.out.println("Enter car price:");
        double carPrice = scannerInt.nextDouble();
        System.out.println("Enter car year:");
        int carYear = scannerInt.nextInt();
        String sql = "update cars set name=?,color=?,price=? where id=?";

        try (Connection connn = DBConnection.getConnection();
             PreparedStatement ps = connn.prepareStatement(sql)) {
            ps.setString(1, carName);
            ps.setString(2, carColor);
            ps.setDouble(3, carPrice);
            ps.setInt(4,id );
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Car has been updated successfully");
            } else {
                System.out.println("Car has been updated failed xxx");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCar() {
        showCars();
        System.out.println("Enter car id ");
        int id = scannerInt.nextInt();
        String sql = "delete from cars where id=?";
        try(Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1, id);
            int rows = preparedStatement.executeUpdate();
            if (rows > 0) {
                System.out.println("Car has been deleted successfully");
            }else {
                System.out.println("Failed to delete car");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void showCars() {
        String sql = "select * from cars";
        List<Car> cars = new ArrayList<>();

        try(Connection connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)
        ) {
            while (resultSet.next()) {
                Car car = new Car(
                        String.valueOf(resultSet.getInt("id")),
                        resultSet.getString("name"),
                        resultSet.getString("color"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("year")
                );
                cars.add(car);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (cars.isEmpty()) {
            System.out.println("No cars found");
        }else {
            for (Car car : cars) {
                System.out.println(car);
            }
        }
    }
}
