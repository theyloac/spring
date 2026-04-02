package com.fidzulu.account.mapper.typehandler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import java.sql.*;

/**
 * MyBatis TypeHandler for mapping boolean <-> 'Y'/'N' for Oracle CHAR(1) columns.
 * Specifically designed for the ACC_ISACTIVE column in the accounts table, which is stored as 'Y' for true and 'N' for false.
 */
public class BooleanToYNTypeHandler extends BaseTypeHandler<Boolean> {
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Boolean parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, parameter ? "Y" : "N");
    }

    @Override
    public Boolean getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String value = rs.getString(columnName);
        return value != null && value.equalsIgnoreCase("Y");
    }

    @Override
    public Boolean getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String value = rs.getString(columnIndex);
        return value != null && value.equalsIgnoreCase("Y");
    }

    @Override
    public Boolean getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String value = cs.getString(columnIndex);
        return value != null && value.equalsIgnoreCase("Y");
    }
}
