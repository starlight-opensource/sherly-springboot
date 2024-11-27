package cn.starlightsoftware.sherly.constants;

/**
 * SecurityUtil中context需要的用到的变量名称
 *
 * @author 谷子毅
 */
public class SecurityConstants {

    /*
     * 注意：登录用户其他信息 (LoginUser.info) map 存储域的 key 必须以 "INFO_" 开头;
     *      上下文信息 (LoginUser.context) map 存储域的 key 必须以 "CONTEXT_" 开头。
     */

    /*********************** COMMON *********************/
    public static final String INFO_PHONE = "phone";

    /************************ APP ***********************/
    public static final String INFO_OPEN_ID = "openId";

    /*********************** ADMIN **********************/
    public static final String INFO_USER_NAME = "userName";

}
