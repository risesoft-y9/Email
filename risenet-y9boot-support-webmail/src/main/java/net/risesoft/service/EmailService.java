package net.risesoft.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.risesoft.controller.dto.EmailContactDTO;
import net.risesoft.controller.dto.EmailDTO;
import net.risesoft.controller.dto.EmailDetailDTO;
import net.risesoft.controller.dto.EmailListDTO;
import net.risesoft.controller.dto.EmailSearchDTO;
import net.risesoft.controller.dto.EmailTodoCountDTO;
import net.risesoft.pojo.Y9Page;

public interface EmailService {

    /**
     * 批量将邮件移入回收站。
     *
     * @param folderName 源文件夹名称
     * @param uids 邮件在源文件夹内的 IMAP UID 数组
     * @throws MessagingException 访问邮箱或移动邮件失败时抛出
     */
    void delete(String folderName, long[] uids) throws MessagingException;

    /**
     * 在指定文件夹内将邮件标记为删除，并清除该文件夹中已标记删除的邮件。
     *
     * @param folderName 邮件所在文件夹的 IMAP 完整名称
     * @param uids 待永久删除邮件的 IMAP UID 数组
     * @throws MessagingException 访问邮箱或删除邮件失败时抛出
     */
    void deletePermanently(String folderName, long[] uids) throws MessagingException;

    /**
     * 读取邮件详情并将邮件标记为已读，同时填充同一文件夹内相邻邮件的 UID。
     *
     * @param folder 邮件所在文件夹名称
     * @param uid 邮件在该文件夹内的 IMAP UID
     * @return 邮件详情，文件夹不存在时返回 {@code null}
     * @throws Exception 邮件不存在，或读取、解析邮件及更新已读状态失败时抛出
     */
    EmailDetailDTO detail(String folder, long uid) throws Exception;

    /**
     * 将邮件以 EML 文件写入 HTTP 下载响应，文件名使用邮件主题。
     *
     * @param folderName 邮件所在文件夹的 IMAP 完整名称
     * @param uid 邮件在该文件夹内的 IMAP UID
     * @param response 用于输出 EML 文件的 HTTP 响应
     * @param request 保留的 HTTP 请求参数
     * @throws IOException 读取邮件或写入下载响应失败时抛出
     * @throws MessagingException 访问邮箱或读取邮件失败时抛出
     */
    void exportEml(String folderName, long uid, HttpServletResponse response, HttpServletRequest request)
        throws IOException, MessagingException;

    /**
     * 根据文件夹和 IMAP UID 以只读方式查询邮件内容。
     *
     * @param folderName 邮件所在文件夹名称
     * @param uid 邮件在该文件夹内的 IMAP UID
     * @return 邮件内容，文件夹不存在时返回 {@code null}
     * @throws Exception 邮件不存在，或读取、解析邮件失败时抛出
     */
    EmailDTO findByFolderAndUid(String folderName, long uid) throws Exception;

    /**
     * 批量设置或取消邮件标记，文件夹不存在时直接返回。
     *
     * @param folderName 邮件所在文件夹的 IMAP 完整名称
     * @param uids 待更新邮件的 IMAP UID 数组
     * @param flagged {@code true} 表示设置标记，{@code false} 表示取消标记
     * @throws MessagingException 访问邮箱或更新邮件标记失败时抛出
     */
    void flag(String folderName, long[] uids, boolean flagged) throws MessagingException;

    /**
     * 生成用于编辑转发邮件的内容，包含原邮件正文和附件信息。
     *
     * @param folderName 原邮件所在文件夹名称
     * @param uid 原邮件在该文件夹内的 IMAP UID
     * @return 待编辑的转发邮件，包含原邮件的 {@code Message-ID}
     * @throws Exception 读取或解析原邮件失败时抛出
     */
    EmailDTO forward(String folderName, long uid) throws Exception;

    /**
     * 统计指定文件夹中的邮件数量，文件夹不存在时尝试创建。
     *
     * @param type 待统计文件夹的 IMAP 完整名称
     * @param unRead {@code true} 表示仅统计未读邮件，{@code false} 表示统计全部邮件
     * @return 符合条件的邮件数量
     * @throws MessagingException 访问邮箱、创建文件夹或统计邮件失败时抛出
     */
    int getCountByFolder(String type, boolean unRead) throws MessagingException;

    /**
     * 统计当前邮箱收件箱的未读邮件数，以及草稿箱、已发送和回收站的邮件总数。
     *
     * @param personId 保留的人员 ID 参数，统计范围由当前邮箱上下文决定
     * @return 默认文件夹的邮件数统计
     * @throws MessagingException 读取文件夹邮件数量失败时抛出
     */
    EmailTodoCountDTO getTodoCount(String personId) throws MessagingException;

    /**
     * 按 IMAP 邮件序号倒序分页读取邮件摘要。
     * 除已发送文件夹外，每页按未读优先、邮件时间倒序排列。
     *
     * @param folderName 待查询的文件夹名称
     * @param page 页码，从 1 开始
     * @param rows 每页邮件数
     * @return 邮件摘要分页结果
     * @throws Exception 访问邮箱、读取或解析邮件失败时抛出
     */
    Y9Page<EmailListDTO> listByFolder(String folderName, int page, int rows) throws Exception;

    /**
     * 将源文件夹中的指定邮件批量移入目标文件夹，目标文件夹不存在时尝试创建。
     *
     * @param uids 邮件在源文件夹内的 IMAP UID 数组
     * @param originFolderName 源文件夹名称
     * @param toFolderName 目标文件夹的 IMAP 完整名称
     * @throws MessagingException 访问邮箱、创建文件夹或移动邮件失败时抛出
     */
    void move(long[] uids, String originFolderName, String toFolderName) throws MessagingException;

    /**
     * 将回复内容添加到原邮件引用之前，保存为草稿后立即发送给原发件人。
     *
     * @param folderName 原邮件所在文件夹名称
     * @param uid 原邮件在该文件夹内的 IMAP UID
     * @param richText 回复的富文本正文
     * @throws Exception 读取原邮件、保存草稿或发送回复失败时抛出
     */
    void quickReply(String folderName, Long uid, String richText) throws Exception;

    /**
     * 批量更新邮件的已读状态，文件夹不存在时直接返回。
     *
     * @param folderName 邮件所在文件夹的 IMAP 完整名称
     * @param uids 待更新邮件的 IMAP UID 数组
     * @param isRead {@code true} 表示标记为已读，{@code false} 表示标记为未读，须提供布尔值
     * @throws Exception 访问邮箱或更新已读状态失败时抛出
     */
    void read(String folderName, long[] uids, Boolean isRead) throws Exception;

    /**
     * 生成回复原发件人所需的编辑内容。
     *
     * @param folderName 原邮件所在文件夹名称
     * @param uid 原邮件在该文件夹内的 IMAP UID
     * @return 待编辑的回复邮件，包含原邮件的 {@code Message-ID}
     * @throws Exception 读取或解析原邮件失败时抛出
     */
    EmailDTO reply(String folderName, Long uid) throws Exception;

    /**
     * 生成回复全部的编辑内容，收件人取自原发件人、收件人及抄送人，并剔除当前邮箱地址。
     *
     * @param folderName 原邮件所在文件夹名称
     * @param uid 原邮件在该文件夹内的 IMAP UID
     * @return 待编辑的回复全部邮件，包含原邮件的 {@code Message-ID}
     * @throws Exception 读取或解析原邮件失败时抛出
     */
    EmailDTO replyAll(String folderName, Long uid) throws Exception;

    /**
     * 在草稿箱中保存新建、回复或转发邮件，或者更新已有草稿。
     *
     * @param email 待保存的邮件内容，更新时需提供草稿的 {@code Message-ID}
     * @return 保存后的草稿 {@code Message-ID}，可用于管理附件或发送
     * @throws Exception 读取原邮件或草稿、构造邮件或保存草稿失败时抛出
     */
    String save(EmailDTO email) throws Exception;

    /**
     * 按邮件条件组合搜索并分页，结果按未读优先、时间倒序排列。
     *
     * @param searchDTO 搜索条件，文件夹为空时搜索所有可存放邮件的文件夹
     * @param page 页码，从 1 开始
     * @param size 每页邮件数
     * @return 匹配邮件的摘要分页结果
     * @throws Exception 访问邮箱、搜索或解析邮件失败时抛出
     */
    Y9Page<EmailListDTO> search(EmailSearchDTO searchDTO, int page, int size) throws Exception;

    /**
     * 统计指定文件夹的未读邮件数量。
     *
     * @param folder 待统计文件夹的 IMAP 完整名称
     * @return 未读邮件数量，文件夹不存在时返回 0
     * @throws MessagingException 连接邮箱、获取文件夹或关闭连接失败时抛出
     * @throws RuntimeException 检查或打开文件夹、搜索未读邮件失败时抛出
     */
    int todoCount(String folder) throws MessagingException;

    /**
     * 通过 SMTP 发送草稿，发送成功后从草稿箱移除该邮件。
     *
     * @param messageId 待发送草稿的 {@code Message-ID}
     * @throws MessagingException 读取草稿、发送邮件或更新草稿箱失败时抛出
     * @throws IOException 读取邮件内容或内嵌资源失败时抛出
     */
    void send(String messageId) throws MessagingException, IOException;

    /**
     * 从已发送文件夹和收件箱各取最多 20 封邮件，提取往来联系人。
     *
     * @return 从收发邮件中提取的联系人列表
     * @throws Exception 读取或解析邮件、提取联系人失败时抛出
     */
    List<EmailContactDTO> contactPerson() throws Exception;

    /**
     * 根据关键词查询收件人候选地址。
     *
     * @param search 联系人搜索关键词
     * @return 按 {@code business}、{@code personal} 和 {@code recently} 键返回的组织人员、个人通讯录和往来联系人列表
     * @throws RuntimeException 查询往来联系人失败时抛出
     */
    Map<String, Object> addressRelevancy(String search);

    /**
     * 初始化待编辑的新邮件，并在富文本正文中填入当前用户的邮件签名。
     *
     * @return 含签名的新邮件编辑数据
     */
    EmailDTO newEmail();

}
