package net.risesoft.james.service;

import java.util.List;

import net.risesoft.james.entity.JamesUser;
import net.risesoft.model.platform.org.Person;

public interface JamesUserService {

    /**
     * 根据 James 用户主键查询邮箱账号。
     *
     * @param id James 用户主键，取值为邮箱地址
     * @return 邮箱账号，查不到时返回 {@code null}
     */
    JamesUser findById(String id);

    /**
     * 根据邮箱地址查询邮箱账号。
     *
     * @param emailAddress 邮箱地址
     * @return 邮箱账号，查不到时返回 {@code null}
     */
    JamesUser findByEmailAddress(String emailAddress);

    /**
     * 根据多个邮箱地址批量查询已注册的邮箱账号。
     *
     * @param emailAddressList 待查询的邮箱地址列表
     * @return 匹配的邮箱账号列表
     */
    List<JamesUser> findByEmailAddressIn(List<String> emailAddressList);

    /**
     * 为尚未关联邮箱账号的人员创建账号，根据登录名生成唯一的邮箱地址。
     *
     * @param personId 平台人员 ID
     * @param loginName 平台登录名
     */
    void add(String personId, String loginName);

    /**
     * 修改指定邮箱账号的密码并递增账号版本。
     *
     * @param id 已存在的 James 用户主键，取值为邮箱地址
     * @param plainText 新密码的明文
     */
    void modifyPassword(String id, String plainText);

    /**
     * 根据人员 ID 查询关联邮箱账号的明文密码。
     *
     * @param personId 平台人员 ID
     * @return 邮箱密码明文，人员未关联邮箱账号时返回空字符串
     */
    String getPlainTextByPersonId(String personId);

    /**
     * 根据人员 ID 查询关联的邮箱地址。
     *
     * @param personId 平台人员 ID
     * @return 邮箱地址，人员未关联邮箱账号时返回 {@code null}
     */
    String getEmailAddressByPersonId(String personId);

    /**
     * 批量查询人员关联的邮箱地址。
     *
     * @param personIds 平台人员 ID 列表
     * @return 已关联的邮箱地址列表，顺序由查询结果决定
     */
    List<String> getIdByPersonIDs(List<String> personIds);

    /**
     * 删除指定平台人员关联的邮箱账号。
     *
     * @param person 平台人员，按其人员 ID 定位邮箱账号
     */
    void delete(Person person);
}
