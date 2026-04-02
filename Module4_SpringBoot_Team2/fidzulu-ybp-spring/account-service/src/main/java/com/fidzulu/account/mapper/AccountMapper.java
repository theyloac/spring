package com.fidzulu.account.mapper;

import com.fidzulu.account.model.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * MyBatis mapper interface for Account data access.
 * Defines methods for CRUD operations on accounts, which are implemented by MyBatis based on the corresponding XML mappings.
 */
@Mapper
public interface AccountMapper {
    void insertAccount(Account account);
    List<Account> getAllAccounts();
    Account getAccountById(@Param("accId") Integer accId);
    List<Account> getAccountsByUserId(@Param("userId") Integer userId);
    Account getAccountByUserIdAndType(@Param("userId") Integer userId, @Param("type") Integer typeId);
    void updateAccountActiveStatus(@Param("accId") Integer accId, @Param("active") Boolean active);
}
