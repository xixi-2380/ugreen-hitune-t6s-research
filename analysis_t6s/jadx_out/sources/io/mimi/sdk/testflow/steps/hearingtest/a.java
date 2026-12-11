package io.mimi.sdk.testflow.steps.hearingtest;

import io.mimi.hte.TestStatusType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f32273b;

    static {
        int[] iArr = new int[HteStepState.values().length];
        try {
            iArr[HteStepState.UNINITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HteStepState.BUTTON_PRESSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HteStepState.START_PROMPT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[HteStepState.USER_PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[HteStepState.EXIT_CONFIRMATION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[HteStepState.INTERRUPTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[HteStepState.BUTTON_RELEASED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[HteStepState.ALL_REVERSALS_DONE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[HteStepState.INTERRUPTION_PAUSED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[HteStepState.HTE_FAILURE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        f32272a = iArr;
        int[] iArr2 = new int[TestStatusType.values().length];
        try {
            iArr2[TestStatusType.RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[TestStatusType.TOO_FAST.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[TestStatusType.FINISHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[TestStatusType.INACTIVE_SOFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        f32273b = iArr2;
    }
}
