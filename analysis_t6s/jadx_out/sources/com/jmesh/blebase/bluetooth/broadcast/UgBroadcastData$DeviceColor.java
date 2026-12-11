package com.jmesh.blebase.bluetooth.broadcast;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"com/jmesh/blebase/bluetooth/broadcast/UgBroadcastData$DeviceColor", "", "Lcom/jmesh/blebase/bluetooth/broadcast/UgBroadcastData$DeviceColor;", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "K5/a", "UNKNOWN", "WHITE", "BLACK", "GRAY", "PINK", "RED", "ORANGE", "YELLOW", "GREEN", "CYAN", "BLUE", "PURPLE", "GOLD", "SILVER", "BROWN", "RESERVED", "bluetooth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UgBroadcastData$DeviceColor {
    UNKNOWN(0),
    WHITE(1),
    BLACK(2),
    GRAY(3),
    PINK(4),
    RED(5),
    ORANGE(6),
    YELLOW(7),
    GREEN(8),
    CYAN(9),
    BLUE(10),
    PURPLE(11),
    GOLD(12),
    SILVER(13),
    BROWN(14),
    RESERVED(-1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final K5.a Companion = new K5.a();

    UgBroadcastData$DeviceColor(int i3) {
        this.value = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
