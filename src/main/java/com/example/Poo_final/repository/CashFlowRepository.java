package com.example.Poo_final.repository;

import com.example.Poo_final.model.CashFlow;
import com.example.Poo_final.model.Expense;
import com.example.Poo_final.model.ExpenseFrequency;
import com.example.Poo_final.model.CashFlow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Repository
public class CashFlowRepository {

    private final JdbcTemplate jdbcTemplate;

    public CashFlowRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Mapper pour convertir les résultats SQL en Record Java
    private final RowMapper<CashFlow> cashFlowRowMapper = (rs, rowNum) -> new CashFlow(
            rs.getString("id"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getBigDecimal("amount"),
            rs.getString("user_id"),
            rs.getString("type"),
            rs.getString("comment"),
            rs.getString("reason"),
            rs.getString("frequency") != null ? ExpenseFrequency.valueOf(rs.getString("frequency")) : null
    );

    // 1. Récupérer par type (donation ou expense)
    public List<CashFlow> findByType(String type) {
        String sql = "SELECT * FROM cash_flow WHERE type = ?";
        return jdbcTemplate.query(sql, cashFlowRowMapper, type);
    }

    // 2. Récupérer par identifiant utilisateur
    public List<CashFlow> findByUserId(String userId) {
        String sql = "SELECT * FROM cash_flow WHERE user_id = ?";
        return jdbcTemplate.query(sql, cashFlowRowMapper, userId);
    }

    // 3. Sauvegarder une nouvelle dépense (avec le cast ::expense_frequency pour PostgreSQL)
    public Expense saveExpense(Expense expense) {
        String id = UUID.randomUUID().toString();

        String sql = "INSERT INTO cash_flow (id, created_at, amount, user_id, type, reason, frequency) " +
                "VALUES (?, ?, ?, ?, 'expense', ?, ?::expense_frequency)";

        jdbcTemplate.update(
                sql,
                id,
                Timestamp.from(expense.createdAt()),
                expense.amount(),
                expense.userId(),
                expense.reason(),
                expense.frequency().name()
        );

        return new Expense(
                id,
                expense.createdAt(),
                expense.amount(),
                expense.userId(),
                expense.reason(),
                expense.frequency()
        );
    }

    // 4. Calculer le solde (Donations - Dépenses)
    public BigDecimal calculateBalance() {
        String sql = "SELECT COALESCE(SUM(CASE WHEN type = 'donation' THEN amount ELSE -amount END), 0) FROM cash_flow";
        return jdbcTemplate.queryForObject(sql, BigDecimal.class);
    }
}