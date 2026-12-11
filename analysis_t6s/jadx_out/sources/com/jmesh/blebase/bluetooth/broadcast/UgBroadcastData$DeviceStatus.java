package com.jmesh.blebase.bluetooth.broadcast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/jmesh/blebase/bluetooth/broadcast/UgBroadcastData$DeviceStatus", "", "Lcom/jmesh/blebase/bluetooth/broadcast/UgBroadcastData$DeviceStatus;", "<init>", "(Ljava/lang/String;I)V", "CLASSIC_BT_DISCONNECTED", "CLASSIC_BT_CONNECTED", "RESERVED", "bluetooth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UgBroadcastData$DeviceStatus {
    CLASSIC_BT_DISCONNECTED,
    CLASSIC_BT_CONNECTED,
    RESERVED;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
