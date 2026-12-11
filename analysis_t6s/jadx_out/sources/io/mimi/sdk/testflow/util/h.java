package io.mimi.sdk.testflow.util;

import io.mimi.sdk.core.model.tests.MimiTestType;
import io.mimi.sdk.testflow.activity.TestType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f32551b;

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
        f32550a = iArr;
        int[] iArr2 = new int[MimiTestType.values().length];
        try {
            iArr2[MimiTestType.MT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[MimiTestType.PTT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f32551b = iArr2;
    }
}
