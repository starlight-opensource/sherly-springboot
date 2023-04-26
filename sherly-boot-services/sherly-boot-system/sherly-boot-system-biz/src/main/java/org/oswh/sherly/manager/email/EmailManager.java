package org.oswh.sherly.manager.email;

import cn.hutool.extra.mail.Mail;
import cn.hutool.extra.mail.MailAccount;
import org.oswh.sherly.common.modules.exception.BizException;
import org.oswh.sherly.controller.email.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.email.dto.EmailConfigRespDTO;
import org.oswh.sherly.controller.email.dto.EmailSendReqDTO;
import org.oswh.sherly.mapper.email.EmailConfigMapper;
import org.oswh.sherly.model.EmailConfigDO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.common.modules.exception.enums.AdminErrorEnum.NO_EMAIL_CONFIG;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Service
public class EmailManager {

    @Resource
    private EmailConfigMapper emailConfigMapper;

    /**
     * 邮箱配置查询
     * @return
     */
    public EmailConfigRespDTO getOne() {
        EmailConfigDO emailConfigDO = emailConfigMapper.selectOne();
        EmailConfigRespDTO emailConfigRespDTO = new EmailConfigRespDTO();
        if (emailConfigDO == null) {
            return emailConfigRespDTO;
        }
        BeanUtils.copyProperties(emailConfigDO, emailConfigRespDTO);
        return emailConfigRespDTO;
    }

    /**
     * 邮箱配置保存或修改
     * @param dto
     */
    public void saveOrUpdate(EmailConfigReqDTO dto) {
        EmailConfigDO emailConfigDO = new EmailConfigDO();
        BeanUtils.copyProperties(dto, emailConfigDO);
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
