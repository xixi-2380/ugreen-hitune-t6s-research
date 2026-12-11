package io.mimi.sdk.testflow.steps.explanation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32251a;

    static {
        int[] iArr = new int[TestExplanationStep$TestExplanationStepState.values().length];
        try {
            iArr[TestExplanationStep$TestExplanationStepState.PLAY_TONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TestExplanationStep$TestExplanationStepState.PLAY_NOISE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TestExplanationStep$TestExplanationStepState.PLAY_BOTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32251a = iArr;
    }
}
