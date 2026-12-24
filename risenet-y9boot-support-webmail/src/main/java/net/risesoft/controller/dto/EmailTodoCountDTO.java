package net.risesoft.controller.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 默认邮件文件夹的计数。JSON 使用 IMAP 文件夹名，并省略计数为 0 的字段。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_DEFAULT)
public class EmailTodoCountDTO {

    /** 草稿箱邮件总数 */
    @JsonProperty("Drafts")
    private int draftCount;

    /** 收件箱未读邮件数 */
    @JsonProperty("INBOX")
    private int inboxUnreadCount;

    /** 已发送邮件总数 */
    @JsonProperty("Sent")
    private int sentCount;

    /** 回收站邮件总数 */
    @JsonProperty("Trash")
    private int trashCount;
}
