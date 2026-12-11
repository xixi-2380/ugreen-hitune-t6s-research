package io.mimi.sdk.testflow.shared;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32125a;

    static {
        int[] iArr = new int[InterruptState.values().length];
        try {
            iArr[InterruptState.AUTO_VOLUME_ADJUSTMENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InterruptState.CONNECTIVITY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InterruptState.ENVIRONMENT_METER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32125a = iArr;
    }
}
