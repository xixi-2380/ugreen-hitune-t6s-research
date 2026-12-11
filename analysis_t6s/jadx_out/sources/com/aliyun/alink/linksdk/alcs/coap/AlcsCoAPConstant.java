package com.aliyun.alink.linksdk.alcs.coap;

import D0.c;
import com.aliyun.alink.linksdk.tools.ALog;
import java.nio.charset.Charset;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AlcsCoAPConstant {
    public static final int COAP_RECV_RESP_TIMEOUT = 1;
    public static final int COAP_REQUEST_SUCCESS = 0;
    public static final String COAP_SECURE_TCP_URI_SCHEME = "coaps+tcp";
    public static final String COAP_SECURE_URI_SCHEME = "coaps";
    public static final String COAP_TCP_URI_SCHEME = "coap+tcp";
    public static final String COAP_URI_SCHEME = "coap";
    public static final int DEFAULT_COAP_PORT = 5683;
    public static final int DEFAULT_COAP_SECURE_PORT = 5684;
    private static final String TAG = "AlcsCoAPConstant";
    public static final Charset UTF8_CHARSET = Charset.forName("UTF-8");
    public static final int VERSION = 1;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Code {
        GET(1),
        POST(2),
        PUT(3),
        DELETE(4);

        public final int value;

        Code(int i3) {
            this.value = i3;
        }

        public static Code valueOf(int i3) {
            int codeClass = AlcsCoAPConstant.getCodeClass(i3);
            int codeDetail = AlcsCoAPConstant.getCodeDetail(i3);
            if (codeClass > 0) {
                ALog.e(AlcsCoAPConstant.TAG, "Not a CoAP request code: %s", AlcsCoAPConstant.formatCode(codeClass, codeDetail));
                return null;
            }
            if (codeDetail == 1) {
                return GET;
            }
            if (codeDetail == 2) {
                return POST;
            }
            if (codeDetail == 3) {
                return PUT;
            }
            if (codeDetail == 4) {
                return DELETE;
            }
            throw new MessageFormatException(c.k("Unknown CoAP request code: ", AlcsCoAPConstant.formatCode(codeClass, codeDetail)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum CodeClass {
        REQUEST(0),
        SUCCESS_RESPONSE(2),
        ERROR_RESPONSE(4),
        SERVER_ERROR_RESPONSE(5),
        SIGNAL(7);

        public final int value;

        CodeClass(int i3) {
            this.value = i3;
        }

        public static CodeClass valueOf(int i3) {
            if (i3 == 0) {
                return REQUEST;
            }
            if (i3 == 2) {
                return SUCCESS_RESPONSE;
            }
            if (i3 == 7) {
                return SIGNAL;
            }
            if (i3 == 4) {
                return ERROR_RESPONSE;
            }
            if (i3 == 5) {
                return SERVER_ERROR_RESPONSE;
            }
            throw new MessageFormatException(String.format("Unknown CoAP class code: %d", Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class MessageFormat {
        public static final int CODE_BITS = 8;
        public static final int EMPTY_CODE = 0;
        public static final int LENGTH_NIBBLE_BITS = 4;
        public static final int MESSAGE_ID_BITS = 16;
        public static final int OPTION_DELTA_BITS = 4;
        public static final int OPTION_LENGTH_BITS = 4;
        public static final byte PAYLOAD_MARKER = -1;
        public static final int REQUEST_CODE_LOWER_BOUND = 1;
        public static final int REQUEST_CODE_UPPER_BOUND = 31;
        public static final int RESPONSE_CODE_LOWER_BOUND = 64;
        public static final int RESPONSE_CODE_UPPER_BOUND = 191;
        public static final int TOKEN_LENGTH_BITS = 4;
        public static final int TYPE_BITS = 2;
        public static final int VERSION = 1;
        public static final int VERSION_BITS = 2;

        private MessageFormat() {
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field '_UNKNOWN_SUCCESS_CODE' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ResponseCode {
        private static final /* synthetic */ ResponseCode[] $VALUES;
        public static final ResponseCode BAD_GATEWAY;
        public static final ResponseCode BAD_OPTION;
        public static final ResponseCode BAD_REQUEST;
        public static final ResponseCode CHANGED;
        public static final ResponseCode CONTENT;
        public static final ResponseCode CONTINUE;
        public static final ResponseCode CREATED;
        public static final ResponseCode DELETED;
        public static final ResponseCode FORBIDDEN;
        public static final ResponseCode GATEWAY_TIMEOUT;
        public static final ResponseCode INTERNAL_SERVER_ERROR;
        public static final ResponseCode METHOD_NOT_ALLOWED;
        public static final ResponseCode NOT_ACCEPTABLE;
        public static final ResponseCode NOT_FOUND;
        public static final ResponseCode NOT_IMPLEMENTED;
        public static final ResponseCode PRECONDITION_FAILED;
        public static final ResponseCode PROXY_NOT_SUPPORTED;
        public static final ResponseCode REQUEST_ENTITY_INCOMPLETE;
        public static final ResponseCode REQUEST_ENTITY_TOO_LARGE;
        public static final ResponseCode SERVICE_UNAVAILABLE;
        public static final ResponseCode UNAUTHORIZED;
        public static final ResponseCode UNSUPPORTED_CONTENT_FORMAT;
        public static final ResponseCode VALID;
        public static final ResponseCode _UNKNOWN_SUCCESS_CODE;
        public final int codeClass;
        public final int codeDetail;
        public final int value;

        static {
            CodeClass codeClass = CodeClass.SUCCESS_RESPONSE;
            ResponseCode responseCode = new ResponseCode("_UNKNOWN_SUCCESS_CODE", 0, codeClass, 0);
            _UNKNOWN_SUCCESS_CODE = responseCode;
            ResponseCode responseCode2 = new ResponseCode("CREATED", 1, codeClass, 1);
            CREATED = responseCode2;
            ResponseCode responseCode3 = new ResponseCode("DELETED", 2, codeClass, 2);
            DELETED = responseCode3;
            ResponseCode responseCode4 = new ResponseCode("VALID", 3, codeClass, 3);
            VALID = responseCode4;
            ResponseCode responseCode5 = new ResponseCode("CHANGED", 4, codeClass, 4);
            CHANGED = responseCode5;
            ResponseCode responseCode6 = new ResponseCode("CONTENT", 5, codeClass, 5);
            CONTENT = responseCode6;
            ResponseCode responseCode7 = new ResponseCode("CONTINUE", 6, codeClass, 31);
            CONTINUE = responseCode7;
            CodeClass codeClass2 = CodeClass.ERROR_RESPONSE;
            ResponseCode responseCode8 = new ResponseCode("BAD_REQUEST", 7, codeClass2, 0);
            BAD_REQUEST = responseCode8;
            ResponseCode responseCode9 = new ResponseCode("UNAUTHORIZED", 8, codeClass2, 1);
            UNAUTHORIZED = responseCode9;
            ResponseCode responseCode10 = new ResponseCode("BAD_OPTION", 9, codeClass2, 2);
            BAD_OPTION = responseCode10;
            ResponseCode responseCode11 = new ResponseCode("FORBIDDEN", 10, codeClass2, 3);
            FORBIDDEN = responseCode11;
            ResponseCode responseCode12 = new ResponseCode("NOT_FOUND", 11, codeClass2, 4);
            NOT_FOUND = responseCode12;
            ResponseCode responseCode13 = new ResponseCode("METHOD_NOT_ALLOWED", 12, codeClass2, 5);
            METHOD_NOT_ALLOWED = responseCode13;
            ResponseCode responseCode14 = new ResponseCode("NOT_ACCEPTABLE", 13, codeClass2, 6);
            NOT_ACCEPTABLE = responseCode14;
            ResponseCode responseCode15 = new ResponseCode("REQUEST_ENTITY_INCOMPLETE", 14, codeClass2, 8);
            REQUEST_ENTITY_INCOMPLETE = responseCode15;
            ResponseCode responseCode16 = new ResponseCode("PRECONDITION_FAILED", 15, codeClass2, 12);
            PRECONDITION_FAILED = responseCode16;
            ResponseCode responseCode17 = new ResponseCode("REQUEST_ENTITY_TOO_LARGE", 16, codeClass2, 13);
            REQUEST_ENTITY_TOO_LARGE = responseCode17;
            ResponseCode responseCode18 = new ResponseCode("UNSUPPORTED_CONTENT_FORMAT", 17, codeClass2, 15);
            UNSUPPORTED_CONTENT_FORMAT = responseCode18;
            CodeClass codeClass3 = CodeClass.SERVER_ERROR_RESPONSE;
            ResponseCode responseCode19 = new ResponseCode("INTERNAL_SERVER_ERROR", 18, codeClass3, 0);
            INTERNAL_SERVER_ERROR = responseCode19;
            ResponseCode responseCode20 = new ResponseCode("NOT_IMPLEMENTED", 19, codeClass3, 1);
            NOT_IMPLEMENTED = responseCode20;
            ResponseCode responseCode21 = new ResponseCode("BAD_GATEWAY", 20, codeClass3, 2);
            BAD_GATEWAY = responseCode21;
            ResponseCode responseCode22 = new ResponseCode("SERVICE_UNAVAILABLE", 21, codeClass3, 3);
            SERVICE_UNAVAILABLE = responseCode22;
            ResponseCode responseCode23 = new ResponseCode("GATEWAY_TIMEOUT", 22, codeClass3, 4);
            GATEWAY_TIMEOUT = responseCode23;
            ResponseCode responseCode24 = new ResponseCode("PROXY_NOT_SUPPORTED", 23, codeClass3, 5);
            PROXY_NOT_SUPPORTED = responseCode24;
            $VALUES = new ResponseCode[]{responseCode, responseCode2, responseCode3, responseCode4, responseCode5, responseCode6, responseCode7, responseCode8, responseCode9, responseCode10, responseCode11, responseCode12, responseCode13, responseCode14, responseCode15, responseCode16, responseCode17, responseCode18, responseCode19, responseCode20, responseCode21, responseCode22, responseCode23, responseCode24};
        }

        private ResponseCode(String str, int i3, CodeClass codeClass, int i10) {
            super(str, i3);
            int i11 = codeClass.value;
            this.codeClass = i11;
            this.codeDetail = i10;
            this.value = (i11 << 5) | i10;
        }

        public static boolean isClientError(ResponseCode responseCode) {
            if (responseCode != null) {
                return responseCode.codeClass == CodeClass.ERROR_RESPONSE.value;
            }
            throw new NullPointerException("ResponseCode must not be null!");
        }

        public static boolean isServerError(ResponseCode responseCode) {
            if (responseCode != null) {
                return responseCode.codeClass == CodeClass.SERVER_ERROR_RESPONSE.value;
            }
            throw new NullPointerException("ResponseCode must not be null!");
        }

        public static boolean isSuccess(ResponseCode responseCode) {
            if (responseCode != null) {
                return responseCode.codeClass == CodeClass.SUCCESS_RESPONSE.value;
            }
            ALog.e(AlcsCoAPConstant.TAG, "ResponseCode must not be null!");
            return false;
        }

        public static ResponseCode valueOf(String str) {
            return (ResponseCode) Enum.valueOf(ResponseCode.class, str);
        }

        private static ResponseCode valueOfClientErrorCode(int i3) {
            if (i3 == 8) {
                return REQUEST_ENTITY_INCOMPLETE;
            }
            if (i3 == 15) {
                return UNSUPPORTED_CONTENT_FORMAT;
            }
            if (i3 == 12) {
                return PRECONDITION_FAILED;
            }
            if (i3 == 13) {
                return REQUEST_ENTITY_TOO_LARGE;
            }
            switch (i3) {
                case 0:
                    return BAD_REQUEST;
                case 1:
                    return UNAUTHORIZED;
                case 2:
                    return BAD_OPTION;
                case 3:
                    return FORBIDDEN;
                case 4:
                    return NOT_FOUND;
                case 5:
                    return METHOD_NOT_ALLOWED;
                case 6:
                    return NOT_ACCEPTABLE;
                default:
                    return BAD_REQUEST;
            }
        }

        private static ResponseCode valueOfServerErrorCode(int i3) {
            if (i3 == 0) {
                return INTERNAL_SERVER_ERROR;
            }
            if (i3 == 1) {
                return NOT_IMPLEMENTED;
            }
            if (i3 == 2) {
                return BAD_GATEWAY;
            }
            if (i3 == 3) {
                return SERVICE_UNAVAILABLE;
            }
            if (i3 != 4) {
                return i3 != 5 ? INTERNAL_SERVER_ERROR : PROXY_NOT_SUPPORTED;
            }
            return GATEWAY_TIMEOUT;
        }

        private static ResponseCode valueOfSuccessCode(int i3) {
            if (i3 == 1) {
                return CREATED;
            }
            if (i3 == 2) {
                return DELETED;
            }
            if (i3 == 3) {
                return VALID;
            }
            if (i3 == 4) {
                return CHANGED;
            }
            if (i3 != 5) {
                return i3 != 31 ? _UNKNOWN_SUCCESS_CODE : CONTINUE;
            }
            return CONTENT;
        }

        public static ResponseCode[] values() {
            return (ResponseCode[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return AlcsCoAPConstant.formatCode(this.codeClass, this.codeDetail);
        }

        public static ResponseCode valueOf(int i3) {
            int codeClass = AlcsCoAPConstant.getCodeClass(i3);
            int codeDetail = AlcsCoAPConstant.getCodeDetail(i3);
            if (codeClass == 2) {
                return valueOfSuccessCode(codeDetail);
            }
            if (codeClass == 4) {
                return valueOfClientErrorCode(codeDetail);
            }
            if (codeClass == 5) {
                return valueOfServerErrorCode(codeDetail);
            }
            ALog.e(AlcsCoAPConstant.TAG, "Not a CoAP response code:" + AlcsCoAPConstant.formatCode(codeClass, codeDetail));
            return valueOfServerErrorCode(codeDetail);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Type {
        CON(0),
        NON(1),
        ACK(2),
        RST(3);

        public final int value;

        Type(int i3) {
            this.value = i3;
        }

        public static Type valueOf(int i3) {
            if (i3 == 0) {
                return CON;
            }
            if (i3 == 1) {
                return NON;
            }
            if (i3 == 2) {
                return ACK;
            }
            if (i3 == 3) {
                return RST;
            }
            throw new IllegalArgumentException(B.b(i3, "Unknown CoAP type "));
        }
    }

    private AlcsCoAPConstant() {
    }

    public static String formatCode(int i3) {
        return formatCode(getCodeClass(i3), getCodeDetail(i3));
    }

    public static int getCodeClass(int i3) {
        return (i3 & 224) >> 5;
    }

    public static int getCodeDetail(int i3) {
        return i3 & 31;
    }

    public static int getDefaultPort(String str) {
        if ("coap".equalsIgnoreCase(str)) {
            return 5683;
        }
        if ("coaps".equalsIgnoreCase(str)) {
            return 5684;
        }
        if (COAP_TCP_URI_SCHEME.equalsIgnoreCase(str)) {
            return 5683;
        }
        return COAP_SECURE_TCP_URI_SCHEME.equalsIgnoreCase(str) ? 5684 : 0;
    }

    public static boolean isEmptyMessage(int i3) {
        return i3 == 0;
    }

    public static boolean isRequest(int i3) {
        return i3 >= 1 && i3 <= 31;
    }

    public static boolean isResponse(int i3) {
        return i3 >= 64 && i3 <= 191;
    }

    public static boolean isSecureScheme(String str) {
        return "coaps".equalsIgnoreCase(str) || COAP_SECURE_TCP_URI_SCHEME.equalsIgnoreCase(str);
    }

    public static boolean isSupportedScheme(String str) {
        return "coap".equalsIgnoreCase(str) || COAP_TCP_URI_SCHEME.equalsIgnoreCase(str) || "coaps".equalsIgnoreCase(str) || COAP_SECURE_TCP_URI_SCHEME.equalsIgnoreCase(str);
    }

    public static boolean isTcpScheme(String str) {
        return COAP_TCP_URI_SCHEME.equalsIgnoreCase(str) || COAP_SECURE_TCP_URI_SCHEME.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatCode(int i3, int i10) {
        return String.format("%d.%02d", Integer.valueOf(i3), Integer.valueOf(i10));
    }
}
