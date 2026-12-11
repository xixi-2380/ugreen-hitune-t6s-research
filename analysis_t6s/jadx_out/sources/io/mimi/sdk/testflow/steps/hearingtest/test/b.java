package io.mimi.sdk.testflow.steps.hearingtest.test;

import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.testflow.shared.MenuOption;
import io.mimi.sdk.testflow.steps.hearingtest.HteStepState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f32320b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[TestType.values().length];
        try {
            iArr[TestType.MT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TestType.PTT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f32319a = iArr;
        int[] iArr2 = new int[HteStepState.values().length];
        try {
            iArr2[HteStepState.INTERRUPTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[HteStepState.USER_PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[HteStepState.EXIT_CONFIRMATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[HteStepState.HTE_FAILURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[HteStepState.START_PROMPT.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[HteStepState.ALL_REVERSALS_DONE.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        f32320b = iArr2;
        int[] iArr3 = new int[MenuOption.values().length];
        try {
            iArr3[MenuOption.PRACTICE_AGAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[MenuOption.RESTART_TEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[MenuOption.SKIP_EAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[MenuOption.EXIT.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[MenuOption.RESUME.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        c = iArr3;
    }
}
