package com.example.demo.dao;

import com.example.demo.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public Users findBy(int id) {
    String sql = "select * from \"USERS\" where id=:id";
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        return namedParameterJdbcTemplate.queryForObject(sql,params, new BeanPropertyRowMapper<>(Users.class));
    }

    @Override
    public int update(Users user) {
        String sql ="update \"USERS\" set name=:name, mail=:mail where id=:id";
        BeanPropertySqlParameterSource bs = new BeanPropertySqlParameterSource(user);
        return namedParameterJdbcTemplate.update(sql, bs);
    }


    @Override
    public int deleteById(int id) {
        String sql = "delete from \"USERS\" where id=:id";
        Map<String, Object> ref = new HashMap<>();
        ref.put("id", 1);
        return  namedParameterJdbcTemplate.update(sql,ref);

    }

    @Override
    public int save(Users user) {
        String sql = "insert into \"USERS\" (id, name, mail) values (:id, :name, :mail) ";
        BeanPropertySqlParameterSource property = new BeanPropertySqlParameterSource(user);
        return namedParameterJdbcTemplate.update(sql , property);
    }

    @Override
    public int saveAll(List<Users> users) {

        String sql = "insert into \"USERS\" (id, name, mail) values (:id, :name, :mail) ";
        BeanPropertySqlParameterSource property = new BeanPropertySqlParameterSource(users);
        return  namedParameterJdbcTemplate.update(sql , property);
    }
}
