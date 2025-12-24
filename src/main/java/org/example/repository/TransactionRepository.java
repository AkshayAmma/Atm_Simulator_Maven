package org.example.repository;

import org.example.model.Transaction;
import org.example.model.TransactionType;
import org.example.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository
{
    public void saveTransaction(Transaction transaction)
    {
        String sql="INSERT INTO transaction(transactionId,accNo,transactionType,amount,dateTime) VALUES (?,?,?,?,?)";

        try(Connection connection= DatabaseUtil.getConnection();
            PreparedStatement preparedStatement=connection.prepareStatement(sql))
        {
            preparedStatement.setString(1,transaction.getTransactionId());
            preparedStatement.setString(2,transaction.getAccNo());
            preparedStatement.setString(3, transaction.getTransactionType().name());
            preparedStatement.setBigDecimal(4,transaction.getAmount());
            preparedStatement.setTimestamp(5, Timestamp.valueOf(transaction.getDateTime()));

            preparedStatement.executeUpdate();

        }catch (SQLException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<Transaction> getAllTransaction(String accNo)
    {
        List<Transaction> history=new ArrayList<>();

        String sql="SELECT * FROM transaction WHERE accNo=? ORDER BY dateTime DESC";

        try(Connection connection=DatabaseUtil.getConnection();
        PreparedStatement preparedStatement=connection.prepareStatement(sql))
        {
            preparedStatement.setString(1,accNo);
            ResultSet resultSet= preparedStatement.executeQuery();

            while (resultSet.next())
            {
                Transaction transaction=new Transaction();
                transaction.setTransactionId(resultSet.getString("transactionId"));
                transaction.setAccNo(resultSet.getString("accNo"));
                transaction.setTransactionType(TransactionType.valueOf(resultSet.getString("transactionType")));
                transaction.setAmount(resultSet.getBigDecimal("amount"));
                transaction.setDateTime(resultSet.getTimestamp("dateTime").toLocalDateTime());

                history.add(transaction);
            }

        }catch (SQLException e)
        {
            throw new RuntimeException(e.getMessage());
        }
        return  history;
    }
}
