package com.reactnativecommunity.webview;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25195a;

    static {
        int[] iArr = new int[RNCWebViewModuleImpl$MimeType.values().length];
        f25195a = iArr;
        try {
            iArr[RNCWebViewModuleImpl$MimeType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f25195a[RNCWebViewModuleImpl$MimeType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
