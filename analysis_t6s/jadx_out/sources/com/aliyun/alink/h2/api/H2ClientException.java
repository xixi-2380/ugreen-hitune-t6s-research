package com.aliyun.alink.h2.api;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.h2.entity.Http2Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class H2ClientException extends RuntimeException {
    private static final String FORMAT = "%s, code: %s, request id: %s, content: %s";
    private String content;
    private String errorCode;
    private String requestId;

    public H2ClientException(String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", code: ");
        sb2.append(str3);
        sb2.append(", request id: ");
        sb2.append(str2);
        super(d1.p(", content: ", str4, sb2));
    }

    public H2ClientException(String str) {
        super(str);
    }

    public H2ClientException(String str, Throwable th) {
        super(str, th);
    }

    public H2ClientException(Throwable th) {
        super(th);
    }

    public H2ClientException(String str, Http2Response http2Response) {
        this(str, http2Response.getRequestId(), String.valueOf(http2Response.getStatus().code()), new String(http2Response.getContent()));
    }
}
