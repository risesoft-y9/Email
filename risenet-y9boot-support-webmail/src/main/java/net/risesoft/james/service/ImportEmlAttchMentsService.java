package net.risesoft.james.service;

import java.io.InputStream;
import java.util.List;

import net.risesoft.james.entity.ImportEmlAttchMents;

public interface ImportEmlAttchMentsService {

    /**
     * 上传附件并保存与历史邮件关联的附件记录。保存失败时记录错误日志。
     *
     * @param importEmlId 历史邮件记录 ID
     * @param fileName 附件文件名
     * @param fileSize 附件大小，单位为字节
     * @param file 附件内容输入流
     */
    void saveAttachments(String importEmlId, String fileName, Long fileSize, InputStream file);

    /**
     * 查询指定历史邮件关联的附件记录。
     *
     * @param importEmlId 历史邮件记录 ID
     * @return 附件记录列表
     */
    List<ImportEmlAttchMents> listByImportEmlId(String importEmlId);

    /**
     * 根据附件记录 ID 查询附件信息。
     *
     * @param id 附件记录 ID
     * @return 附件记录，查不到时返回 {@code null}
     */
    ImportEmlAttchMents getById(String id);
}
