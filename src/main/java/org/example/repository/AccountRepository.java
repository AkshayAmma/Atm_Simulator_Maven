package org.example.repository;

import org.example.model.Account;
import org.example.util.DatabaseUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AccountRepository {
    public void addAccount(Account account) {
        String sql = "Insert into account (accNo,accHolderName,pin,balance,blocked) VALUES (?,?,?,?,?)";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, account.getAccNo());
            preparedStatement.setString(2, account.getAccHolderName());
            preparedStatement.setLong(3, account.getPin());
            preparedStatement.setBigDecimal(4, account.getBalance());
            preparedStatement.setBoolean(5, account.isBlocked());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeAccount(String accNo) {
        String sql = "DELETE FROM account WHERE accNo=?";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, accNo);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateAccount(Account account) {
        String sql = "UPDATE account SET balance=? , blocked=? WHERE accNo=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setBigDecimal(1, account.getBalance());
            preparedStatement.setBoolean(2, account.isBlocked());
            preparedStatement.setString(3, account.getAccNo());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Account getAccountDetails(String accNo) {
        String sql = "SELECT * FROM account WHERE accNo=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, accNo);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Account(resultSet.getString("accNo"), resultSet.getString("accHolderName"), resultSet.getLong("pin"), resultSet.getBigDecimal("balance"), resultSet.getBoolean("blocked"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public BigDecimal getAccountBalance(String accNo) {
        String sql = "SELECT balance FROM account WHERE accNo=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, accNo);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getBigDecimal("balance");
                }

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void updateAccountBalance(String accNo, BigDecimal balance) {
        String sql = "UPDATE account SET balance=? WHERE accNo=?";

        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {

            preparedStatement.setBigDecimal(1, balance);
            preparedStatement.setString(2, accNo);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public  void blockAccount(String accNo)
    {
        String sql="UPDATE account SET blocked=? WHERE accNo=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setBoolean(1,true);
            preparedStatement.setString(2,accNo);

            preparedStatement.executeUpdate();

        }catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public  void unBlockAccount(String accNo)
    {
        String sql="UPDATE account SET blocked=? WHERE accNo=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setBoolean(1,false);
            preparedStatement.setString(2,accNo);

            preparedStatement.executeUpdate();

        }catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
