package p132k1;

import p071f2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f33714b = new a();
    public static final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33715d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f33716a = new e(3);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        c = iAvailableProcessors + 1;
        f33715d = (iAvailableProcessors * 2) + 1;
    }
}
