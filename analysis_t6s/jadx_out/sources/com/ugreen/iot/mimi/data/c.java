package com.ugreen.iot.mimi.data;

import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28411a;

    static {
        int[] iArr = new int[MimiRnFirmwareOperation.values().length];
        try {
            iArr[MimiRnFirmwareOperation.SET_PRESET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiRnFirmwareOperation.SET_ENABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MimiRnFirmwareOperation.SET_INTENSITY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MimiRnFirmwareOperation.START_HEARING_TEST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[MimiRnFirmwareOperation.END_HEARING_TEST.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[MimiRnFirmwareOperation.CLEAR_USER_DATA.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f28411a = iArr;
    }
}
