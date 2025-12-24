package org.example.repository;

import org.example.model.ATM;
import org.example.util.DatabaseUtil;

import java.math.BigDecimal;
import java.sql.*;

public class ATMRepository {

    public void createATM(ATM atm)
    {
        String sql="Insert Into atm (atmId,location,active,availableCash) VALUES (?,?,?,?)";

        try(Connection connection=DatabaseUtil.getConnection();
        PreparedStatement preparedStatement=connection.prepareStatement(sql))
        {
            preparedStatement.setString(1,atm.getAtmId());
            preparedStatement.setString(2, atm.getLocation());
            preparedStatement.setBoolean(3,atm.isActive());
            preparedStatement.setBigDecimal(4,atm.getAvailableCash());

            preparedStatement.executeUpdate();

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }



    public ATM getATMDetails(String atmId) {
        String sql = " SELECT atmId, location, active, availableCash FROM atm WHERE atmId = ? ";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, atmId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new ATM(
                            resultSet.getString("atmId"),
                            resultSet.getString("location"),
                            resultSet.getBoolean("active"),
                            resultSet.getBigDecimal("availableCash")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch ATM details", e);
        }

        return null;
    }


    public void updateAvailableCash(String atmId, BigDecimal newAmount) {
        String sql = "UPDATE atm SET availableCash = ? WHERE atmId = ?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setBigDecimal(1, newAmount);
            preparedStatement.setString(2, atmId);

            int rows = preparedStatement.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("ATM not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update ATM cash", e);
        }
    }
}
