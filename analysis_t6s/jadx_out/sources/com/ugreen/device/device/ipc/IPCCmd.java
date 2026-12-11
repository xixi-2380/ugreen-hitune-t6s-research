package com.ugreen.device.device.ipc;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/ugreen/device/device/ipc/IPCCmd;", "", "Lkotlin/h;", "cmd", "<init>", "(Ljava/lang/String;IB)V", "", "toString", "()Ljava/lang/String;", "B", "getCmd-w2LRezQ", "()B", "Test", "GetWifiList", "PostWifi", "PostBindToken", "GetLicenseState", "PostLicense", "PostZoneOffset", "PostCountry", "PostUserId", "device_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum IPCCmd {
    Test((byte) 1),
    GetWifiList((byte) 5),
    PostWifi(BinaryMemcacheOpcodes.QUITQ),
    PostBindToken((byte) 11),
    GetLicenseState((byte) 12),
    PostLicense((byte) 10),
    PostZoneOffset((byte) 14),
    PostCountry((byte) 15),
    PostUserId((byte) 16);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final byte cmd;

    IPCCmd(byte b10) {
        this.cmd = b10;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getCmd-w2LRezQ, reason: not valid java name and from getter */
    public final byte getCmd() {
        return this.cmd;
    }

    @Override // java.lang.Enum
    public String toString() {
        return D0.c.l(name(), "(", h.a(this.cmd), ")");
    }
}
