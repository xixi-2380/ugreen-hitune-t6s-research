package com.jieli.jl_bt_ota.model;

import D0.c;
import android.bluetooth.BluetoothAdapter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReConnectDevMsg {
    public static final int STATE_CONNECTING = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SCANNING = 1;
    private String address;
    private boolean isUseADV;
    private int state;
    private int way;

    public ReConnectDevMsg(int i3, String str) {
        this(i3, str, false);
    }

    public boolean checkIsValid() {
        return BluetoothAdapter.checkBluetoothAddress(this.address);
    }

    public ReConnectDevMsg cloneObject() {
        return new ReConnectDevMsg(this.way, this.address, this.isUseADV).setState(this.state);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ReConnectDevMsg reConnectDevMsg = (ReConnectDevMsg) obj;
            if (this.way == reConnectDevMsg.way && Objects.equals(this.address, reConnectDevMsg.address)) {
                return true;
            }
        }
        return false;
    }

    public String getAddress() {
        return this.address;
    }

    public int getState() {
        return this.state;
    }

    public int getWay() {
        return this.way;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.way), this.address);
    }

    public boolean isUseADV() {
        return this.isUseADV;
    }

    public ReConnectDevMsg setAddress(String str) {
        this.address = str;
        return this;
    }

    public ReConnectDevMsg setState(int i3) {
        this.state = i3;
        return this;
    }

    public ReConnectDevMsg setUseADV(boolean z10) {
        this.isUseADV = z10;
        return this;
    }

    public ReConnectDevMsg setWay(int i3) {
        this.way = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReConnectDevMsg{way=");
        sb2.append(this.way);
        sb2.append(", address='");
        sb2.append(this.address);
        sb2.append("', isUseADV=");
        sb2.append(this.isUseADV);
        sb2.append(", state=");
        return c.m(sb2, this.state, '}');
    }

    public ReConnectDevMsg(int i3, String str, boolean z10) {
        setWay(i3).setAddress(str).setUseADV(z10);
    }
}
