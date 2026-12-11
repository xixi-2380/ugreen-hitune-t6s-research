package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiOperationCommand;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1483a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27404a;

    static {
        int[] iArr = new int[AiOperationCommand.values().length];
        try {
            iArr[AiOperationCommand.STOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiOperationCommand.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiOperationCommand.RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f27404a = iArr;
    }
}
