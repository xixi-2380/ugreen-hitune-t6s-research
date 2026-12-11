package io.mimi.sdk.testflow.activity.usecase;

import io.mimi.sdk.core.model.tests.MimiTestType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32059a;

    static {
        int[] iArr = new int[MimiTestType.values().length];
        try {
            iArr[MimiTestType.PTT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiTestType.MT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f32059a = iArr;
    }
}
