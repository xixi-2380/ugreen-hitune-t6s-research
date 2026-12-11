package io.mimi.sdk.testflow.steps.testcompleted;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32478a;

    static {
        int[] iArr = new int[CompletedStep$TestCompletedState.values().length];
        try {
            iArr[CompletedStep$TestCompletedState.SUBMIT_MEASUREMENTS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.BAD_RESULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.NETWORK_FAILURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.FAILURE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.EDIT_DIALOG.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[CompletedStep$TestCompletedState.INITIAL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f32478a = iArr;
    }
}
