package com.ra2.Act1.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ra2.Act1.model.Customer;

@Repository
public class CustomerRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	private final class CustomerRowMapper implements RowMapper<Customer> {
		@Override
		public Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
			Customer customer = new Customer();
			customer.setId(rs.getLong("id"));
			customer.setFirstName(rs.getString("f_name"));
			customer.setLastName(rs.getString("l_name"));
			customer.setAge(rs.getInt("age"));
			customer.setCicle(rs.getString("cicle"));
			customer.setYear(rs.getInt("year"));
			return customer;
		}
	}
	
	public void createTableCustomers() {
	    jdbcTemplate.execute("DROP TABLE IF EXISTS customers");
	    jdbcTemplate.execute("CREATE TABLE customers (id SERIAL PRIMARY KEY,f_name VARCHAR(255),l_name VARCHAR(255),age INTEGER,cicle VARCHAR(255),year INTEGER)dataCreated TIMESTAMP,dataUpdated TIMESTAMP)");
	}
	public void insertSampleData() {
	    jdbcTemplate.update("INSERT INTO customers (f_name, l_name, age, cicle, year) VALUES (?, ?, ?, ?, ?)","John", "Doe", 20, "DAW", 2);
	    jdbcTemplate.update("INSERT INTO customers (f_name, l_name, age, cicle, year) VALUES (?, ?, ?, ?, ?)", "Jane", "Smith", 21, "DAM", 1);
	    jdbcTemplate.update("INSERT INTO customers (f_name, l_name, age, cicle, year) VALUES (?, ?, ?, ?, ?)", "Bob", "Johnson", 22, "ASIR", 2);
	}
	public List<Customer> findAll(){
		return jdbcTemplate.query("SELECT id, f_name, l_name, age, cicle, year FROM customers", new CustomerRowMapper());
	}
	public void save(Customer customer) {
	    String sql = "INSERT INTO customers (f_name, l_name, age, cicle, year, dataCreated, dataUpdated) VALUES (?, ?, ?, ?, ?, ?, ?)";
	    jdbcTemplate.update(sql,
	        customer.getFirstName(),
	        customer.getLastName(),
	        customer.getAge(),
	        customer.getCicle(),
	        customer.getYear(),
	        Timestamp.valueOf(customer.getDataCreated()),
			Timestamp.valueOf(customer.getDataUpdated())
	    );
	}
	public Customer findById(long id) {
		 String sql = "SELECT id, f_name, l_name, age, cicle, year, dataCreated, dataUpdated FROM customers WHERE id = ?";
		 List<Customer> results = jdbcTemplate.query(sql,
			 ps -> ps.setLong(1, id), // 👈 Nova forma segura
			 (rs, rowNum) -> {
		        Customer c = new Customer();
		        c.setId(rs.getLong("id"));
		        c.setFirstName(rs.getString("f_name"));
		        c.setLastName(rs.getString("l_name"));
		        c.setAge(rs.getInt("age"));
		        c.setCicle(rs.getString("cicle"));
		        c.setYear(rs.getInt("year"));
		        if (rs.getTimestamp("dataCreated") != null)
		            c.setDataCreated(rs.getTimestamp("dataCreated").toLocalDateTime());
		        if (rs.getTimestamp("dataUpdated") != null)
		            c.setDataUpdated(rs.getTimestamp("dataUpdated").toLocalDateTime());
		        return c;
		    });

		    // Si no hi ha resultats, retornem null
		    return results.isEmpty() ? null : results.get(0);
		}
	public void update(Customer customer) {
		String sql = """
		        UPDATE customers
		        SET f_name = ?, l_name = ?, age = ?, cicle = ?, year = ?, dataUpdated = ?
		        WHERE id = ?
		    """;

		    jdbcTemplate.update(sql,
		        customer.getFirstName(),
		        customer.getLastName(),
		        customer.getAge(),
		        customer.getCicle(),
		        customer.getYear(),
		        java.sql.Timestamp.valueOf(customer.getDataUpdated()),
		        customer.getId()
		    );
	}
	public void updateAge(long id, int age) {
	    String sql = "UPDATE customers SET age = ?, dataUpdated = ? WHERE id = ?";
	    jdbcTemplate.update(sql, age, Timestamp.valueOf(java.time.LocalDateTime.now()), id);
	}
	
	public boolean deleteById(long id) {
	    String sql = "DELETE FROM customers WHERE id = ?";
	    int rowsAffected = jdbcTemplate.update(sql, id);
	    return rowsAffected > 0;
	}
}
