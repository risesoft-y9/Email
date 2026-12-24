package net.risesoft.service;

import java.io.IOException;

import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartFile;

import net.risesoft.controller.dto.EmailAttachmentDTO;

public interface EmailAttachmentService {

    /**
     * 按解码后的文件名查找邮件附件，并将附件内容写入 HTTP 下载响应。
     *
     * @param folderName 邮件所在文件夹名称
     * @param messageId 邮件头中的 {@code Message-ID}
     * @param name 解码后的附件文件名
     * @param response 用于输出附件的 HTTP 响应
     * @param request 保留的 HTTP 请求参数
     * @throws IOException 读取附件或写入下载响应失败时抛出
     * @throws MessagingException 访问邮箱或读取邮件失败时抛出
     */
    void download(String folderName, String messageId, String name, HttpServletResponse response,
        HttpServletRequest request) throws IOException, MessagingException;

    /**
     * 将一封邮件的附件打包成 ZIP 文件，并直接写入 HTTP 下载响应。
     *
     * @param folderName 邮件所在文件夹名称
     * @param messageId 邮件头中的 {@code Message-ID}
     * @param request 保留的 HTTP 请求参数
     * @param response 用于输出 ZIP 文件的 HTTP 响应
     */
    void batchDownload(String folderName, String messageId, HttpServletRequest request, HttpServletResponse response);

    /**
     * 为草稿添加附件，遇到同名附件时为新附件生成带序号的文件名。
     *
     * @param folder 保留的文件夹参数，附件写入草稿箱中的邮件
     * @param messageId 草稿的 {@code Message-ID}
     * @param file 待添加的附件文件
     * @return 新附件的信息，包含实际保存的文件名
     * @throws MessagingException 读取或更新草稿失败时抛出
     * @throws IOException 读取附件文件或邮件内容失败时抛出
     */
    EmailAttachmentDTO addAttachment(String folder, String messageId, MultipartFile file)
        throws MessagingException, IOException;

    /**
     * 从草稿中移除指定文件名的附件。
     *
     * @param folder 保留的文件夹参数，附件从草稿箱中的邮件移除
     * @param messageId 草稿的 {@code Message-ID}
     * @param filename 草稿中保存的附件文件名
     * @throws MessagingException 读取或更新草稿失败时抛出
     * @throws IOException 读取邮件内容失败时抛出
     */
    void removeAttachment(String folder, String messageId, String filename) throws MessagingException, IOException;
}
