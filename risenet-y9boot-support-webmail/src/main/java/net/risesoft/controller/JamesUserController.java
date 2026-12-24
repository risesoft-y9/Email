package net.risesoft.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import net.risesoft.james.service.JamesUserService;
import net.risesoft.log.OperationTypeEnum;
import net.risesoft.log.annotation.RiseLog;
import net.risesoft.pojo.Y9Result;

@RestController(value = "standardJamesUserController")
@RequestMapping(value = "/api/standard/jamesUser")
@RequiredArgsConstructor
public class JamesUserController {

    private final JamesUserService jamesUserService;

    /**
     * 修改密码
     * 
     * @param id 人员id
     * @param plainText 密码
     * @return {@code Y9Result<Object>}
     */
    @RiseLog(operationName = "修改用户密码", operationType = OperationTypeEnum.MODIFY)
    @RequestMapping(value = "/modifyPassWord")
    public Y9Result<Object> modifyPassWord(String id, String plainText) {
        jamesUserService.modifyPassword(id, plainText);
        return Y9Result.success();
    }
}
