package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ErrorCode;", "", "", "<init>", "(Ljava/lang/String;I)V", "PHONE_BLUETOOTH_NOT_ENABLED", "BLUETOOTH_CONNECT_FAILED", "BLUETOOTH_TIMEOUT", "BLUETOOTH_DISCONNECTED", "BLUETOOTH_UNANTHIROZED", "OTA_DOWNLOAD_FAILED", "OTA_INSTALL_FAILED", "OTA_CANCELLED", "AI_PERMISSION_DENIED", "AI_RECORDING_FAILED", "AI_TRANSLATE_FAILED", "UNKNOWN_ERROR", "INVALID_PARAMS", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ErrorCode {
    PHONE_BLUETOOTH_NOT_ENABLED,
    BLUETOOTH_CONNECT_FAILED,
    BLUETOOTH_TIMEOUT,
    BLUETOOTH_DISCONNECTED,
    BLUETOOTH_UNANTHIROZED,
    OTA_DOWNLOAD_FAILED,
    OTA_INSTALL_FAILED,
    OTA_CANCELLED,
    AI_PERMISSION_DENIED,
    AI_RECORDING_FAILED,
    AI_TRANSLATE_FAILED,
    UNKNOWN_ERROR,
    INVALID_PARAMS;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
