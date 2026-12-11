package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ToStringStyle f36424d = ToStringStyle.DEFAULT_STYLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuffer f36425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36426b;
    public final ToStringStyle c;

    public c(Object obj, ToStringStyle toStringStyle) {
        toStringStyle = toStringStyle == null ? f36424d : toStringStyle;
        StringBuffer stringBuffer = new StringBuffer(512);
        this.f36425a = stringBuffer;
        this.c = toStringStyle;
        this.f36426b = obj;
        toStringStyle.appendStart(stringBuffer, obj);
    }

    public String toString() {
        ToStringStyle toStringStyle = this.c;
        StringBuffer stringBuffer = this.f36425a;
        Object obj = this.f36426b;
        if (obj == null) {
            stringBuffer.append(toStringStyle.getNullText());
        } else {
            toStringStyle.appendEnd(stringBuffer, obj);
        }
        return stringBuffer.toString();
    }
}
