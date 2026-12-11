package io.mimi.sdk.testflow.steps.setup.testtype;

import io.mimi.sdk.testflow.activity.TestType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32465a;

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
        f32465a = iArr;
    }
}
