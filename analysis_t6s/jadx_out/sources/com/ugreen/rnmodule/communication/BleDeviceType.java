package com.ugreen.rnmodule.communication;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/ugreen/rnmodule/communication/BleDeviceType;", "", "", "uuidService", "uuidWrite", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getUuidService", "()Ljava/lang/String;", "getUuidWrite", "getDescription", "Companion", "com/ugreen/rnmodule/communication/b", "X783_SMART_CHARGER", "ID500_CAMERA", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BleDeviceType {
    X783_SMART_CHARGER("0000FFE0-0000-1000-8000-00805F9B34FB", "0000FFE1-0000-1000-8000-00805F9B34FB", "X783 智能充电器"),
    ID500_CAMERA("0000181C-0000-1000-8000-00805F9B34FB", "00002A8A-0000-1000-8000-00805F9B34FB", "ID500 摄像头");

    private final String description;
    private final String uuidService;
    private final String uuidWrite;
    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    public static final b Companion = new b();

    BleDeviceType(String str, String str2, String str3) {
        this.uuidService = str;
        this.uuidWrite = str2;
        this.description = str3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getUuidService() {
        return this.uuidService;
    }

    public final String getUuidWrite() {
        return this.uuidWrite;
    }
}
