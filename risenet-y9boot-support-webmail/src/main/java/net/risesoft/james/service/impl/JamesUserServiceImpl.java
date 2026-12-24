package net.risesoft.james.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import net.risesoft.james.entity.JamesUser;
import net.risesoft.james.repository.JamesUserRepository;
import net.risesoft.james.service.JamesUserService;
import net.risesoft.model.platform.org.Person;
import net.risesoft.util.EmailUtil;
import net.risesoft.y9.configuration.Y9Properties;
import net.risesoft.y9.util.signing.Y9MessageDigestUtil;

@Service(value = "jamesUserService")
@RequiredArgsConstructor
public class JamesUserServiceImpl implements JamesUserService {

    private final Y9Properties y9Properties;
    private final JamesUserRepository jamesUserRepository;

    @Override
    public void add(String personId, String loginName) {
        Optional<JamesUser> jamesUserOptional = jamesUserRepository.findByPersonId(personId);
        if (!jamesUserOptional.isPresent()) {
            String emailAddress = EmailUtil.buildEmailAddress(loginName);
            int i = 1;
            while (jamesUserRepository.existsById(emailAddress)) {
                // 考虑到可能通过james提供的其他方式添加同样的账号 或者登录名转成拼音后可能相同 所以需要保证生成的邮箱不存在
                emailAddress = EmailUtil.buildEmailAddress(String.format("%s%d", loginName, i++));
            }

            String password = y9Properties.getCommon().getDefaultPassword();
            JamesUser jamesUser = new JamesUser();
            jamesUser.setEmailAddress(emailAddress);
            jamesUser.setVersion(1);
            jamesUser.setPasswordHashAlgorithm("MD5");
            jamesUser.setPlainText(password);
            jamesUser.setPersonId(personId);
            jamesUser.setPassword(Y9MessageDigestUtil.md5(password));
            jamesUserRepository.save(jamesUser);
        }
    }

    @Override
    public JamesUser findById(String id) {
        return jamesUserRepository.findById(id).orElse(null);
    }

    @Override
    public JamesUser findByEmailAddress(String emailAddress) {
        return jamesUserRepository.findByEmailAddress(emailAddress).orElse(null);
    }

    @Override
    public List<JamesUser> findByEmailAddressIn(List<String> emailAddressList) {
        return jamesUserRepository.findByEmailAddressIn(emailAddressList);
    }

    @Override
    public void delete(Person person) {
        jamesUserRepository.deleteByPersonId(person.getId());
    }

    @Override
    public String getEmailAddressByPersonId(String personId) {
        return jamesUserRepository.findEmailAddressByPersonId(personId);
    }

    @Override
    public List<String> getIdByPersonIDs(List<String> personIds) {
        return jamesUserRepository.findEmailAddressByPersonIds(personIds);
    }

    @Override
    public String getPlainTextByPersonId(String personId) {
        Optional<JamesUser> jamesUserOptional = jamesUserRepository.findByPersonId(personId);
        if (jamesUserOptional.isPresent()) {
            return jamesUserOptional.get().getPlainText();
        } else {
            return "";
        }
    }

    @Override
    public void modifyPassword(String id, String plainText) {
        JamesUser oldju = this.findById(id);
        Integer version = oldju.getVersion() + 1;
        oldju.setPlainText(plainText);
        plainText = Y9MessageDigestUtil.md5(plainText);
        oldju.setPassword(plainText);
        oldju.setVersion(version);
        jamesUserRepository.save(oldju);
    }
}
