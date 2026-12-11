package Cb;

import io.mimi.sdk.core.model.host.MimiAbsoluteVolumeSupportStatus;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f709a;

    static {
        int[] iArr = new int[MimiAbsoluteVolumeSupportStatus.values().length];
        try {
            iArr[MimiAbsoluteVolumeSupportStatus.SUPPORTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiAbsoluteVolumeSupportStatus.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MimiAbsoluteVolumeSupportStatus.NOT_SUPPORTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f709a = iArr;
    }
}
