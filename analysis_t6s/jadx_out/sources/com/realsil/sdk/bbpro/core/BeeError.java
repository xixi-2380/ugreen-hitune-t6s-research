package com.realsil.sdk.bbpro.core;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class BeeError {
    public static final int ERROR = 1;
    public static final int ERR_CMD_NOT_SUPPORTED = 49;
    public static final int ERR_DEVICE_CONNECT_FAILED = 33;
    public static final int ERR_DEVICE_DISCONNECTED = 32;
    public static final int ERR_DEVICE_NOT_VERIFIED = 34;
    public static final int ERR_OPERATION_FAILED = 17;
    public static final int ERR_PARAMETER_INVALID = 48;
    public static final int ERR_SERVICE_NOT_INITIALIZED = 16;
    public static final int ERR_TRANSPORT_RETRAINS_EXCEED_MAX_TIMES = 64;
    public static final int SUCCESS = 0;
    public int code;
    public String message;

    public BeeError(int i3) {
        this.code = i3;
        this.message = parseError(i3);
    }

    public static String parseError(int i3) {
        if (i3 == 0) {
            return "Success";
        }
        if (i3 == 1) {
            return "Error";
        }
        if (i3 == 16) {
            return "Service not initialized";
        }
        if (i3 == 17) {
            return "operation failed";
        }
        if (i3 == 32) {
            return "Device disconnected";
        }
        if (i3 == 33) {
            return "Connect device failed";
        }
        if (i3 == 48) {
            return "Parameter invalid";
        }
        if (i3 != 49) {
            return i3 != 64 ? "Unknown" : "retrans exceed max times";
        }
        return "CMD_NOT_SUPPORTED";
    }

    public String toString() {
        Locale locale = Locale.US;
        return this.code + "--" + this.message;
    }

    public BeeError(int i3, String str) {
        this.code = i3;
        this.message = str;
    }
}
