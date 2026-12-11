package org.apache.commons.lang3.text;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f36449a = new d(StringUtil.COMMA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f36450b = new d('\t');
    public static final e c = new e(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f36451d = new f(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f36452e = new d(StringUtil.DOUBLE_QUOTE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f36453f;

    static {
        new e("'\"".toCharArray());
        f36453f = new f(0);
    }

    public abstract int a(char[] cArr, int i3);
}
