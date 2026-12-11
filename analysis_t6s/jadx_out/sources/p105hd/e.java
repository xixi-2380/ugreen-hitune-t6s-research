package p105hd;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30838a = new a(StringUtil.COMMA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30839b = new a(StringUtil.DOUBLE_QUOTE);
    public static final c c = new c(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f30840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f30841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f30842f;

    static {
        Arrays.sort((char[]) "'\"".toCharArray().clone());
        f30840d = new b(" \t\n\r\f".toCharArray());
        f30841e = new a('\t');
        f30842f = new c(1);
    }
}
