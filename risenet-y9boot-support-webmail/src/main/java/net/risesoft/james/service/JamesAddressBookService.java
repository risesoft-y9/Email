package net.risesoft.james.service;

import java.util.List;

import net.risesoft.james.entity.JamesAddressBook;

public interface JamesAddressBookService {

    /**
     * 保存或更新联系人记录，并将记录归属设为当前登录人员。
     * 联系人 ID 为空时，根据当前人员 ID 和联系人邮箱地址生成。
     *
     * @param jamesAddressBook 待保存的联系人记录
     * @return 保存后的联系人记录
     */
    JamesAddressBook saveOrUpdate(JamesAddressBook jamesAddressBook);

    /**
     * 根据联系人 ID 删除通讯录记录，记录不存在时直接返回。
     *
     * @param id 联系人记录 ID
     */
    void delete(String id);

    /**
     * 根据联系人 ID 查询通讯录记录。
     *
     * @param id 联系人记录 ID
     * @return 联系人记录，查不到时返回 {@code null}
     */
    JamesAddressBook findOne(String id);

    /**
     * 在当前登录人员的通讯录中按联系人姓名或邮箱地址模糊搜索。
     *
     * @param search 搜索关键词
     * @return 按联系人姓名升序排列的匹配记录
     */
    List<JamesAddressBook> findSearch(String search);

    /**
     * 查询当前登录人员的全部通讯录联系人。
     *
     * @return 按联系人姓名升序排列的联系人列表
     */
    List<JamesAddressBook> findAll();

}
