package io.mimi.sdk.testflow.steps.volumeadjustment;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32493a;

    static {
        int[] iArr = new int[SetUpUserVolumeAdjustmentStep$VolumeStepState.values().length];
        try {
            iArr[SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SetUpUserVolumeAdjustmentStep$VolumeStepState.VOLUME_TROUBLESHOOT_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SetUpUserVolumeAdjustmentStep$VolumeStepState.SHOW_HELP_BUTTON.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SetUpUserVolumeAdjustmentStep$VolumeStepState.INTERRUPTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f32493a = iArr;
    }
}
