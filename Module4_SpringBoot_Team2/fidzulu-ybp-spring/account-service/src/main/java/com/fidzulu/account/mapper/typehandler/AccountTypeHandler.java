package com.fidzulu.account.mapper.typehandler;

import com.fidzulu.common.enums.AccountType;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.*;

/**
 * MyBatis TypeHandler for mapping AccountType enum to an integer in the database.
 * Assumes the database stores 1 for BUSINESS and 2 for PERSONAL.
 */
public class AccountTypeHandler extends BaseTypeHandler<AccountType> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, AccountType parameter, JdbcType jdbcType) throws SQLException {
        // Use explicit code for mapping
        ps.setInt(i, parameter.getCode());
    }

    @Override
    public AccountType getNullableResult(ResultSet rs, String columnName) throws SQLException {
        int code = rs.getInt(columnName);
        return rs.wasNull() ? null : AccountType.fromCode(code);
    }

    @Override
    public AccountType getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        int code = rs.getInt(columnIndex);
        return rs.wasNull() ? null : AccountType.fromCode(code);
    }

    @Override
    public AccountType getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        int code = cs.getInt(columnIndex);
        return cs.wasNull() ? null : AccountType.fromCode(code);
    }
}
