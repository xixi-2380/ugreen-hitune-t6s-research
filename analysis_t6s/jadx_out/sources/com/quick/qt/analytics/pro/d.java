package com.quick.qt.analytics.pro;

import androidx.appcompat.widget.d1;
import androidx.media3.common.PlaybackException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum d {
    UnKnownCode(5000),
    Timeout(5001),
    NetworkUnavailable(5002),
    SSLException(PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED),
    IOException(PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED),
    UnKnownHostException(5005),
    HttpError(5006),
    EmptyResponse(5007),
    ErrorResponse(5008),
    ErrorMakeRequestBody(5009);

    private final int k;

    d(int i3) {
        this.k = i3;
    }

    private String b() {
        return androidx.compose.foundation.text.o.p(new StringBuilder("错误码："), this.k, " 错误信息：");
    }

    public String a() {
        if (this == UnKnownCode) {
            return d1.p(b(), "--未知错误--", new StringBuilder());
        }
        if (this == Timeout) {
            return d1.p(b(), "--连接超时--", new StringBuilder());
        }
        if (this == NetworkUnavailable) {
            return d1.p(b(), "--网络不可用--", new StringBuilder());
        }
        if (this == SSLException) {
            return d1.p(b(), "--SSL证书认证失败--", new StringBuilder());
        }
        if (this == IOException) {
            return d1.p(b(), "--IO异常--", new StringBuilder());
        }
        if (this == HttpError) {
            return d1.p(b(), "--服务端返回HTTP错误--", new StringBuilder());
        }
        if (this == EmptyResponse) {
            return d1.p(b(), "--服务端返回数据为空--", new StringBuilder());
        }
        if (this == ErrorResponse) {
            return d1.p(b(), "--服务端返回错误数据--", new StringBuilder());
        }
        if (this != ErrorMakeRequestBody) {
            return "unknown";
        }
        return d1.p(b(), "--请求报文构建错误--", new StringBuilder());
    }
}
