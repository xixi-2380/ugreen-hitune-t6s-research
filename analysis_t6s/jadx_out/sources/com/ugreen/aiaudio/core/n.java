package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.OperationCloseReason;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27140a;

    static {
        int[] iArr = new int[OperationCloseReason.values().length];
        try {
            iArr[OperationCloseReason.CANCELLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OperationCloseReason.REPLACED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OperationCloseReason.MANAGER_RELEASE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OperationCloseReason.FORCE_STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27140a = iArr;
    }
}
