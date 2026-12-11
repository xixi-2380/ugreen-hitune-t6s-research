package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ConnectionStatusData;", "", "Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "bleConnectState", "btConnectState", "<init>", "(Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;)V", "component1", "()Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "component2", "copy", "(Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;)Lcom/ugreen/rnmodule/ear/model/ConnectionStatusData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "getBleConnectState", "getBtConnectState", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConnectionStatusData {
    private final BluetoothConnectionState bleConnectState;
    private final BluetoothConnectionState btConnectState;

    public ConnectionStatusData(BluetoothConnectionState bleConnectState, BluetoothConnectionState btConnectState) {
        h.g(bleConnectState, "bleConnectState");
        h.g(btConnectState, "btConnectState");
        this.bleConnectState = bleConnectState;
        this.btConnectState = btConnectState;
    }

    public static /* synthetic */ ConnectionStatusData copy$default(ConnectionStatusData connectionStatusData, BluetoothConnectionState bluetoothConnectionState, BluetoothConnectionState bluetoothConnectionState2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bluetoothConnectionState = connectionStatusData.bleConnectState;
        }
        if ((i3 & 2) != 0) {
            bluetoothConnectionState2 = connectionStatusData.btConnectState;
        }
        return connectionStatusData.copy(bluetoothConnectionState, bluetoothConnectionState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BluetoothConnectionState getBleConnectState() {
        return this.bleConnectState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BluetoothConnectionState getBtConnectState() {
        return this.btConnectState;
    }

    public final ConnectionStatusData copy(BluetoothConnectionState bleConnectState, BluetoothConnectionState btConnectState) {
        h.g(bleConnectState, "bleConnectState");
        h.g(btConnectState, "btConnectState");
        return new ConnectionStatusData(bleConnectState, btConnectState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionStatusData)) {
            return false;
        }
        ConnectionStatusData connectionStatusData = (ConnectionStatusData) other;
        return this.bleConnectState == connectionStatusData.bleConnectState && this.btConnectState == connectionStatusData.btConnectState;
    }

    public final BluetoothConnectionState getBleConnectState() {
        return this.bleConnectState;
    }

    public final BluetoothConnectionState getBtConnectState() {
        return this.btConnectState;
    }

    public int hashCode() {
        return this.btConnectState.hashCode() + (this.bleConnectState.hashCode() * 31);
    }

    public String toString() {
        return "ConnectionStatusData(bleConnectState=" + this.bleConnectState + ", btConnectState=" + this.btConnectState + ")";
    }
}
