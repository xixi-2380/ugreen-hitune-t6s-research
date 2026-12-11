package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29494a;

    static {
        int[] iArr = new int[AiDiagnosticLevel.values().length];
        try {
            iArr[AiDiagnosticLevel.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiDiagnosticLevel.WARN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiDiagnosticLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiDiagnosticLevel.DEBUG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f29494a = iArr;
    }
}
