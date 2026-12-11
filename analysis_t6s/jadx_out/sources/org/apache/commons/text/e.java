package org.apache.commons.text;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f36507a = new b(StringUtil.COMMA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f36508b = new b('\t');
    public static final c c = new c(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f36509d = new d(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f36510e = new b(StringUtil.DOUBLE_QUOTE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f36511f;

    static {
        new c("'\"".toCharArray());
        f36511f = new d(0);
    }

    public abstract int a(char[] cArr, int i3);
}
