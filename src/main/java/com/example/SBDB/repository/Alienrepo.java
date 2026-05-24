package com.example.SBDB.repository;

import com.example.SBDB.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class Alienrepo  {

    private JdbcTemplate template;

    @Autowired
    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    public void save(Alien alien) {
        String sql = "INSERT INTO alien(id, name, tech) VALUES (?, ?, ?)";
        int rows = template.update(sql, alien.getId(), alien.getName(), alien.getTech());
        System.out.println(rows + " rows affected");
    }

    public List<Alien> findAll() {
        String sql = "SELECT * FROM alien";
        return template.query(sql, new RowMapper<Alien>() {
            @Override
            public Alien mapRow(ResultSet rs, int rowNum) throws SQLException {
                Alien alien = new Alien();
                alien.setId(rs.getInt("id"));
                alien.setName(rs.getString("name"));
                alien.setTech(rs.getString("tech"));
                return alien;
            }
        });
    }
}
