package io.netty.handler.codec.http;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class HttpResponseStatus implements Comparable<HttpResponseStatus> {
    private final byte[] bytes;
    private final int code;
    private final AsciiString codeAsText;
    private HttpStatusClass codeClass;
    private final String reasonPhrase;
    public static final HttpResponseStatus CONTINUE = newStatus(100, "Continue");
    public static final HttpResponseStatus SWITCHING_PROTOCOLS = newStatus(101, "Switching Protocols");
    public static final HttpResponseStatus PROCESSING = newStatus(102, "Processing");
    public static final HttpResponseStatus OK = newStatus(200, "OK");
    public static final HttpResponseStatus CREATED = newStatus(HttpStatusCodesKt.HTTP_CREATED, "Created");
    public static final HttpResponseStatus ACCEPTED = newStatus(HttpStatusCodesKt.HTTP_ACCEPTED, "Accepted");
    public static final HttpResponseStatus NON_AUTHORITATIVE_INFORMATION = newStatus(HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, "Non-Authoritative Information");
    public static final HttpResponseStatus NO_CONTENT = newStatus(204, "No Content");
    public static final HttpResponseStatus RESET_CONTENT = newStatus(HttpStatusCodesKt.HTTP_RESET_CONTENT, "Reset Content");
    public static final HttpResponseStatus PARTIAL_CONTENT = newStatus(HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, "Partial Content");
    public static final HttpResponseStatus MULTI_STATUS = newStatus(HttpStatusCodesKt.HTTP_MULTI_STATUS, "Multi-Status");
    public static final HttpResponseStatus MULTIPLE_CHOICES = newStatus(300, "Multiple Choices");
    public static final HttpResponseStatus MOVED_PERMANENTLY = newStatus(301, "Moved Permanently");
    public static final HttpResponseStatus FOUND = newStatus(302, "Found");
    public static final HttpResponseStatus SEE_OTHER = newStatus(303, "See Other");
    public static final HttpResponseStatus NOT_MODIFIED = newStatus(304, "Not Modified");
    public static final HttpResponseStatus USE_PROXY = newStatus(305, "Use Proxy");
    public static final HttpResponseStatus TEMPORARY_REDIRECT = newStatus(HttpStatusCodesKt.HTTP_TEMP_REDIRECT, "Temporary Redirect");
    public static final HttpResponseStatus PERMANENT_REDIRECT = newStatus(HttpStatusCodesKt.HTTP_PERM_REDIRECT, "Permanent Redirect");
    public static final HttpResponseStatus BAD_REQUEST = newStatus(400, "Bad Request");
    public static final HttpResponseStatus UNAUTHORIZED = newStatus(401, "Unauthorized");
    public static final HttpResponseStatus PAYMENT_REQUIRED = newStatus(402, "Payment Required");
    public static final HttpResponseStatus FORBIDDEN = newStatus(HttpStatusCodesKt.HTTP_FORBIDDEN, "Forbidden");
    public static final HttpResponseStatus NOT_FOUND = newStatus(404, "Not Found");
    public static final HttpResponseStatus METHOD_NOT_ALLOWED = newStatus(HttpStatusCodesKt.HTTP_BAD_METHOD, "Method Not Allowed");
    public static final HttpResponseStatus NOT_ACCEPTABLE = newStatus(HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE, "Not Acceptable");
    public static final HttpResponseStatus PROXY_AUTHENTICATION_REQUIRED = newStatus(HttpStatusCodesKt.HTTP_PROXY_AUTH, "Proxy Authentication Required");
    public static final HttpResponseStatus REQUEST_TIMEOUT = newStatus(408, "Request Timeout");
    public static final HttpResponseStatus CONFLICT = newStatus(HttpStatusCodesKt.HTTP_CONFLICT, "Conflict");
    public static final HttpResponseStatus GONE = newStatus(410, "Gone");
    public static final HttpResponseStatus LENGTH_REQUIRED = newStatus(HttpStatusCodesKt.HTTP_LENGTH_REQUIRED, "Length Required");
    public static final HttpResponseStatus PRECONDITION_FAILED = newStatus(HttpStatusCodesKt.HTTP_PRECONDITION_FAILED, "Precondition Failed");
    public static final HttpResponseStatus REQUEST_ENTITY_TOO_LARGE = newStatus(HttpStatusCodesKt.HTTP_REQUEST_TOO_LONG, "Request Entity Too Large");
    public static final HttpResponseStatus REQUEST_URI_TOO_LONG = newStatus(HttpStatusCodesKt.HTTP_REQ_TOO_LONG, "Request-URI Too Long");
    public static final HttpResponseStatus UNSUPPORTED_MEDIA_TYPE = newStatus(HttpStatusCodesKt.HTTP_UNSUPPORTED_MEDIA_TYPE, "Unsupported Media Type");
    public static final HttpResponseStatus REQUESTED_RANGE_NOT_SATISFIABLE = newStatus(HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE, "Requested Range Not Satisfiable");
    public static final HttpResponseStatus EXPECTATION_FAILED = newStatus(HttpStatusCodesKt.HTTP_EXPECTATION_FAILED, "Expectation Failed");
    public static final HttpResponseStatus MISDIRECTED_REQUEST = newStatus(HttpStatusCodesKt.HTTP_MISDIRECTED_REQUEST, "Misdirected Request");
    public static final HttpResponseStatus UNPROCESSABLE_ENTITY = newStatus(HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY, "Unprocessable Entity");
    public static final HttpResponseStatus LOCKED = newStatus(HttpStatusCodesKt.HTTP_LOCKED, "Locked");
    public static final HttpResponseStatus FAILED_DEPENDENCY = newStatus(HttpStatusCodesKt.HTTP_FAILED_DEPENDENCY, "Failed Dependency");
    public static final HttpResponseStatus UNORDERED_COLLECTION = newStatus(HttpStatusCodesKt.HTTP_TOO_EARLY, "Unordered Collection");
    public static final HttpResponseStatus UPGRADE_REQUIRED = newStatus(HttpStatusCodesKt.HTTP_UPGRADE_REQUIRED, "Upgrade Required");
    public static final HttpResponseStatus PRECONDITION_REQUIRED = newStatus(HttpStatusCodesKt.HTTP_PRECONDITION_REQUIRED, "Precondition Required");
    public static final HttpResponseStatus TOO_MANY_REQUESTS = newStatus(HttpStatusCodesKt.HTTP_TOO_MANY_REQUESTS, "Too Many Requests");
    public static final HttpResponseStatus REQUEST_HEADER_FIELDS_TOO_LARGE = newStatus(HttpStatusCodesKt.HTTP_REQUEST_HEADER_FIELDS_TOO_LARGE, "Request Header Fields Too Large");
    public static final HttpResponseStatus INTERNAL_SERVER_ERROR = newStatus(500, "Internal Server Error");
    public static final HttpResponseStatus NOT_IMPLEMENTED = newStatus(501, "Not Implemented");
    public static final HttpResponseStatus BAD_GATEWAY = newStatus(502, "Bad Gateway");
    public static final HttpResponseStatus SERVICE_UNAVAILABLE = newStatus(503, "Service Unavailable");
    public static final HttpResponseStatus GATEWAY_TIMEOUT = newStatus(504, "Gateway Timeout");
    public static final HttpResponseStatus HTTP_VERSION_NOT_SUPPORTED = newStatus(505, "HTTP Version Not Supported");
    public static final HttpResponseStatus VARIANT_ALSO_NEGOTIATES = newStatus(506, "Variant Also Negotiates");
    public static final HttpResponseStatus INSUFFICIENT_STORAGE = newStatus(507, "Insufficient Storage");
    public static final HttpResponseStatus NOT_EXTENDED = newStatus(510, "Not Extended");
    public static final HttpResponseStatus NETWORK_AUTHENTICATION_REQUIRED = newStatus(511, "Network Authentication Required");

    private HttpResponseStatus(int i3) {
        this(i3, ((Object) HttpStatusClass.valueOf(i3).defaultReasonPhrase()) + " (" + i3 + ')', false);
    }

    private static HttpResponseStatus newStatus(int i3, String str) {
        return new HttpResponseStatus(i3, str, true);
    }

    public static HttpResponseStatus parseLine(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? parseLine((AsciiString) charSequence) : parseLine(charSequence.toString());
    }

    public static HttpResponseStatus valueOf(int i3) {
        HttpResponseStatus httpResponseStatusValueOf0 = valueOf0(i3);
        return httpResponseStatusValueOf0 != null ? httpResponseStatusValueOf0 : new HttpResponseStatus(i3);
    }

    private static HttpResponseStatus valueOf0(int i3) {
        if (i3 == 307) {
            return TEMPORARY_REDIRECT;
        }
        if (i3 == 308) {
            return PERMANENT_REDIRECT;
        }
        if (i3 == 428) {
            return PRECONDITION_REQUIRED;
        }
        if (i3 == 429) {
            return TOO_MANY_REQUESTS;
        }
        if (i3 == 431) {
            return REQUEST_HEADER_FIELDS_TOO_LARGE;
        }
        if (i3 == 510) {
            return NOT_EXTENDED;
        }
        if (i3 == 511) {
            return NETWORK_AUTHENTICATION_REQUIRED;
        }
        switch (i3) {
            case 100:
                return CONTINUE;
            case 101:
                return SWITCHING_PROTOCOLS;
            case 102:
                return PROCESSING;
            default:
                switch (i3) {
                    case 200:
                        return OK;
                    case HttpStatusCodesKt.HTTP_CREATED /* 201 */:
                        return CREATED;
                    case HttpStatusCodesKt.HTTP_ACCEPTED /* 202 */:
                        return ACCEPTED;
                    case HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE /* 203 */:
                        return NON_AUTHORITATIVE_INFORMATION;
                    case 204:
                        return NO_CONTENT;
                    case HttpStatusCodesKt.HTTP_RESET_CONTENT /* 205 */:
                        return RESET_CONTENT;
                    case HttpStatusCodesKt.HTTP_PARTIAL_CONTENT /* 206 */:
                        return PARTIAL_CONTENT;
                    case HttpStatusCodesKt.HTTP_MULTI_STATUS /* 207 */:
                        return MULTI_STATUS;
                    default:
                        switch (i3) {
                            case 300:
                                return MULTIPLE_CHOICES;
                            case 301:
                                return MOVED_PERMANENTLY;
                            case 302:
                                return FOUND;
                            case 303:
                                return SEE_OTHER;
                            case 304:
                                return NOT_MODIFIED;
                            case 305:
                                return USE_PROXY;
                            default:
                                switch (i3) {
                                    case 400:
                                        return BAD_REQUEST;
                                    case 401:
                                        return UNAUTHORIZED;
                                    case 402:
                                        return PAYMENT_REQUIRED;
                                    case HttpStatusCodesKt.HTTP_FORBIDDEN /* 403 */:
                                        return FORBIDDEN;
                                    case 404:
                                        return NOT_FOUND;
                                    case HttpStatusCodesKt.HTTP_BAD_METHOD /* 405 */:
                                        return METHOD_NOT_ALLOWED;
                                    case HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE /* 406 */:
                                        return NOT_ACCEPTABLE;
                                    case HttpStatusCodesKt.HTTP_PROXY_AUTH /* 407 */:
                                        return PROXY_AUTHENTICATION_REQUIRED;
                                    case 408:
                                        return REQUEST_TIMEOUT;
                                    case HttpStatusCodesKt.HTTP_CONFLICT /* 409 */:
                                        return CONFLICT;
                                    case 410:
                                        return GONE;
                                    case HttpStatusCodesKt.HTTP_LENGTH_REQUIRED /* 411 */:
                                        return LENGTH_REQUIRED;
                                    case HttpStatusCodesKt.HTTP_PRECONDITION_FAILED /* 412 */:
                                        return PRECONDITION_FAILED;
                                    case HttpStatusCodesKt.HTTP_REQUEST_TOO_LONG /* 413 */:
                                        return REQUEST_ENTITY_TOO_LARGE;
                                    case HttpStatusCodesKt.HTTP_REQ_TOO_LONG /* 414 */:
                                        return REQUEST_URI_TOO_LONG;
                                    case HttpStatusCodesKt.HTTP_UNSUPPORTED_MEDIA_TYPE /* 415 */:
                                        return UNSUPPORTED_MEDIA_TYPE;
                                    case HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE /* 416 */:
                                        return REQUESTED_RANGE_NOT_SATISFIABLE;
                                    case HttpStatusCodesKt.HTTP_EXPECTATION_FAILED /* 417 */:
                                        return EXPECTATION_FAILED;
                                    default:
                                        switch (i3) {
                                            case HttpStatusCodesKt.HTTP_MISDIRECTED_REQUEST /* 421 */:
                                                return MISDIRECTED_REQUEST;
                                            case HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY /* 422 */:
                                                return UNPROCESSABLE_ENTITY;
                                            case HttpStatusCodesKt.HTTP_LOCKED /* 423 */:
                                                return LOCKED;
                                            case HttpStatusCodesKt.HTTP_FAILED_DEPENDENCY /* 424 */:
                                                return FAILED_DEPENDENCY;
                                            case HttpStatusCodesKt.HTTP_TOO_EARLY /* 425 */:
                                                return UNORDERED_COLLECTION;
                                            case HttpStatusCodesKt.HTTP_UPGRADE_REQUIRED /* 426 */:
                                                return UPGRADE_REQUIRED;
                                            default:
                                                switch (i3) {
                                                    case 500:
                                                        return INTERNAL_SERVER_ERROR;
                                                    case 501:
                                                        return NOT_IMPLEMENTED;
                                                    case 502:
                                                        return BAD_GATEWAY;
                                                    case 503:
                                                        return SERVICE_UNAVAILABLE;
                                                    case 504:
                                                        return GATEWAY_TIMEOUT;
                                                    case 505:
                                                        return HTTP_VERSION_NOT_SUPPORTED;
                                                    case 506:
                                                        return VARIANT_ALSO_NEGOTIATES;
                                                    case 507:
                                                        return INSUFFICIENT_STORAGE;
                                                    default:
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public int code() {
        return this.code;
    }

    public AsciiString codeAsText() {
        return this.codeAsText;
    }

    public HttpStatusClass codeClass() {
        HttpStatusClass httpStatusClass = this.codeClass;
        if (httpStatusClass != null) {
            return httpStatusClass;
        }
        HttpStatusClass httpStatusClassValueOf = HttpStatusClass.valueOf(this.code);
        this.codeClass = httpStatusClassValueOf;
        return httpStatusClassValueOf;
    }

    public void encode(ByteBuf byteBuf) {
        byte[] bArr = this.bytes;
        if (bArr != null) {
            byteBuf.writeBytes(bArr);
            return;
        }
        ByteBufUtil.copy(this.codeAsText, byteBuf);
        byteBuf.writeByte(32);
        byteBuf.writeCharSequence(this.reasonPhrase, CharsetUtil.US_ASCII);
    }

    public boolean equals(Object obj) {
        return (obj instanceof HttpResponseStatus) && code() == ((HttpResponseStatus) obj).code();
    }

    public int hashCode() {
        return code();
    }

    public String reasonPhrase() {
        return this.reasonPhrase;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.reasonPhrase.length() + 4);
        sb2.append((CharSequence) this.codeAsText);
        sb2.append(' ');
        sb2.append(this.reasonPhrase);
        return sb2.toString();
    }

    public HttpResponseStatus(int i3, String str) {
        this(i3, str, false);
    }

    public static HttpResponseStatus parseLine(String str) {
        try {
            int iIndexOf = str.indexOf(32);
            return iIndexOf == -1 ? valueOf(Integer.parseInt(str)) : valueOf(Integer.parseInt(str.substring(0, iIndexOf)), str.substring(iIndexOf + 1));
        } catch (Exception e10) {
            throw new IllegalArgumentException(c.k("malformed status line: ", str), e10);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(HttpResponseStatus httpResponseStatus) {
        return code() - httpResponseStatus.code();
    }

    private HttpResponseStatus(int i3, String str, boolean z10) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "code: ", " (expected: 0+)"));
        }
        if (str != null) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\n' || cCharAt == '\r') {
                    throw new IllegalArgumentException("reasonPhrase contains one of the following prohibited characters: \\r\\n: ".concat(str));
                }
            }
            this.code = i3;
            String string = Integer.toString(i3);
            this.codeAsText = new AsciiString(string);
            this.reasonPhrase = str;
            if (z10) {
                this.bytes = o.g(' ', string, str).getBytes(CharsetUtil.US_ASCII);
                return;
            } else {
                this.bytes = null;
                return;
            }
        }
        throw new NullPointerException("reasonPhrase");
    }

    public static HttpResponseStatus valueOf(int i3, String str) {
        HttpResponseStatus httpResponseStatusValueOf0 = valueOf0(i3);
        return (httpResponseStatusValueOf0 == null || !httpResponseStatusValueOf0.reasonPhrase().contentEquals(str)) ? new HttpResponseStatus(i3, str) : httpResponseStatusValueOf0;
    }

    public static HttpResponseStatus parseLine(AsciiString asciiString) {
        try {
            int iForEachByte = asciiString.forEachByte(ByteProcessor.FIND_ASCII_SPACE);
            return iForEachByte == -1 ? valueOf(asciiString.parseInt()) : valueOf(asciiString.parseInt(0, iForEachByte), asciiString.toString(iForEachByte + 1));
        } catch (Exception e10) {
            throw new IllegalArgumentException("malformed status line: " + ((Object) asciiString), e10);
        }
    }
}
