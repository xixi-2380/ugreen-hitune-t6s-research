package kotlin.text;

import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f35000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f35001b;
    public static final Charset c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f35002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f35003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Charset f35004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Charset f35005g;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.h.f(charsetForName, "forName(...)");
        f35000a = charsetForName;
        kotlin.jvm.internal.h.f(Charset.forName(CharEncoding.UTF_16), "forName(...)");
        Charset charsetForName2 = Charset.forName(CharEncoding.UTF_16BE);
        kotlin.jvm.internal.h.f(charsetForName2, "forName(...)");
        f35001b = charsetForName2;
        Charset charsetForName3 = Charset.forName(CharEncoding.UTF_16LE);
        kotlin.jvm.internal.h.f(charsetForName3, "forName(...)");
        c = charsetForName3;
        Charset charsetForName4 = Charset.forName(CharEncoding.US_ASCII);
        kotlin.jvm.internal.h.f(charsetForName4, "forName(...)");
        f35002d = charsetForName4;
        Charset charsetForName5 = Charset.forName(CharEncoding.ISO_8859_1);
        kotlin.jvm.internal.h.f(charsetForName5, "forName(...)");
        f35003e = charsetForName5;
    }
}
