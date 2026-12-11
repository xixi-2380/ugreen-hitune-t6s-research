package io.netty.handler.codec.http.cookie;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface Cookie extends Comparable<Cookie> {
    public static final long UNDEFINED_MAX_AGE = Long.MIN_VALUE;

    String domain();

    boolean isHttpOnly();

    boolean isSecure();

    long maxAge();

    String name();

    String path();

    void setDomain(String str);

    void setHttpOnly(boolean z10);

    void setMaxAge(long j);

    void setPath(String str);

    void setSecure(boolean z10);

    void setValue(String str);

    void setWrap(boolean z10);

    String value();

    boolean wrap();
}
