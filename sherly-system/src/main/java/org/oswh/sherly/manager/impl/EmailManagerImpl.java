package org.oswh.sherly.manager.impl;

import cn.hutool.extra.mail.Mail;
import cn.hutool.extra.mail.MailAccount;
import org.oswh.sherly.controller.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.dto.EmailConfigRespDTO;
import org.oswh.sherly.controller.dto.EmailSendReqDTO;
import org.oswh.sherly.core.modules.exception.BizException;
import org.oswh.sherly.manager.EmailManager;
import org.oswh.sherly.mapper.EmailConfigMapper;
import org.oswh.sherly.model.EmailConfigDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static org.oswh.sherly.convertor.EmailConfigConvertor.EmailConfigConvertor;
import static org.oswh.sherly.core.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.NO_EMAIL_CONFIG;

/**
 * @author 谷子毅
 * @date 2024/3/6
 */
@Service
public class EmailManagerImpl implements EmailManager {

    @Resource
    private EmailConfigMapper emailConfigMapper;

    /**
     * 邮箱配置查询
     * @return
     */
    @Override
    public EmailConfigRespDTO getOne() {
        EmailConfigDO emailConfigDO = emailConfigMapper.selectOne();
        EmailConfigRespDTO emailConfigRespDTO = new EmailConfigRespDTO();
        if (emailConfigDO == null) {
            return emailConfigRespDTO;
        }
        return EmailConfigConvertor.convertToRespDTO(emailConfigDO);
    }

    /**
     * 邮箱配置保存或修改
     * @param dto
     */
    @Override
    public void saveOrUpdate(EmailConfigReqDTO dto) {
        EmailConfigDO emailConfigDO = EmailConfigConvertor.convertToDO(dto);
        if (emailConfigDO.getId() == null) {
            emailConfigMapper.insert(emailConfigDO);
        } else {
            emailConfigMapper.updateById(emailConfigDO);
        }
    }

    /**
     * 发送邮件
     * @param dto
     */
    @Override
    public void send(EmailSendReqDTO dto) {
        EmailConfigDO emailConfigDO = emailConfigMapper.selectOne();
        if (emailConfigDO == null) {
            throw new BizException(NO_EMAIL_CONFIG);
        }
        // 封装
        MailAccount account = new MailAccount();
        // 设置用户
        String user = emailConfigDO.getSenderEmail().split("@")[0];
        account.setUser(user);
        account.setHost(emailConfigDO.getHost());
        account.setPort(Integer.parseInt(emailConfigDO.getPort()));
        account.setAuth(true);
        account.setPass(emailConfigDO.getPassword());
        account.setFrom(emailConfigDO.getSenderUser() + "<" + emailConfigDO.getSenderEmail() + ">");
        // ssl方式发送
        account.setSslEnable(emailConfigDO.getSslFlag() == ENABLE);
        // 使用STARTTLS安全连接
        account.setStarttlsEnable(emailConfigDO.getStartTlsFlag() == ENABLE);
        String content = dto.getContent();
        // 发送
        int size = dto.getTos().size();
        Mail.create(account)
                .setTos(dto.getTos().toArray(new String[size]))
                .setTitle(dto.getSubject())
                .setContent(content)
                .setHtml(true)
                //关闭session
                .setUseGlobalSession(false)
                .send();
    }

}
