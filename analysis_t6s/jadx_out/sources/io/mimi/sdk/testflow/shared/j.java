package io.mimi.sdk.testflow.shared;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32195a;

    static {
        int[] iArr = new int[Interruption.values().length];
        try {
            iArr[Interruption.VOLUME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Interruption.CONNECTIVITY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Interruption.LOUDNESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Interruption.LOUDNESS_DISABLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Interruption.MIC_IN_USE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Interruption.INACTIVITY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f32195a = iArr;
    }
}
