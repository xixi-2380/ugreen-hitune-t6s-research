package com.ugreen.aiaudio.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/ugreen/aiaudio/contract/AiDeviceAuthStage;", "", "<init>", "(Ljava/lang/String;I)V", "SDK_READY", "LOGIN", "HOME_RESOLUTION", "FAMILY_SYNC", "DEVICE_MEMBERSHIP", "DEVICE_ACTIVATION", "MEMBERSHIP_RECHECK", "COMPLETED", "ai-contract"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AiDeviceAuthStage {
    SDK_READY,
    LOGIN,
    HOME_RESOLUTION,
    FAMILY_SYNC,
    DEVICE_MEMBERSHIP,
    DEVICE_ACTIVATION,
    MEMBERSHIP_RECHECK,
    COMPLETED;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
