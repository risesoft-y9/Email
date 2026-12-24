package net.risesoft.service;

import java.util.List;

import javax.mail.MessagingException;

import net.risesoft.controller.dto.EmailFolderDTO;

public interface EmailFolderService {

    /**
     * 列出“我的文件夹”下的自定义文件夹，父文件夹不存在时尝试创建。
     *
     * @return 自定义文件夹列表，包含文件夹名称及 IMAP 完整名称
     * @throws MessagingException 建立或关闭邮箱连接失败时抛出
     */
    List<EmailFolderDTO> list() throws MessagingException;

    /**
     * 查询收件箱、草稿箱、已发送和回收站，并按需创建缺失的默认文件夹。
     *
     * @return 默认文件夹列表，包含 IMAP 名称和中文显示名称
     * @throws MessagingException 连接邮箱、获取文件夹或关闭连接失败时抛出
     * @throws RuntimeException 检查或创建默认文件夹失败时抛出
     */
    List<EmailFolderDTO> getDefaultFolderList() throws MessagingException;

    /**
     * 在“我的文件夹”下创建或重命名自定义文件夹。
     *
     * @param originFolderName 原文件夹名称，留空表示新建
     * @param newFolderName 新文件夹名称
     * @throws MessagingException 建立或关闭邮箱连接失败时抛出
     */
    void save(String originFolderName, String newFolderName) throws MessagingException;

    /**
     * 递归删除“我的文件夹”下指定的自定义文件夹。
     *
     * @param id 自定义文件夹名称
     * @throws MessagingException 建立或关闭邮箱连接失败时抛出
     */
    void delete(String id) throws MessagingException;
}
