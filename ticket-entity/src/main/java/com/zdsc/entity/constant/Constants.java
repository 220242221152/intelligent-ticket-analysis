package com.zdsc.entity.constant;

/**
 * 业务常量类
 *
 * @author zdsc
 */
public class Constants {

    /**
     * 状态码
     */
    public static final class StatusCode {
        public static final int SUCCESS = 200;
        public static final int BAD_REQUEST = 400;
        public static final int UNAUTHORIZED = 401;
        public static final int FORBIDDEN = 403;
        public static final int NOT_FOUND = 404;
        public static final int INTERNAL_SERVER_ERROR = 500;
    }

    /**
     * 通用常量
     */
    public static final class Common {
        public static final String SUCCESS = "success";
        public static final String FAIL = "fail";
        public static final Integer YES = 1;
        public static final Integer NO = 0;
    }
}
