package com.realsil.sdk.bbpro.model;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RwsInfo {
    public int caseBatteryValue;
    public boolean isRws;
    public int leftBatteryValue;
    public boolean leftConnected;
    public int rightBatteryValue;
    public boolean rightConnected;
    public int activeBud = 1;
    public byte leftActiveChannel = 0;
    public byte rightActiveChannel = 0;
    public boolean caseBatterySupported = false;

    public int getActiveBatteryValue() {
        if (this.isRws) {
            return this.activeBud == 1 ? this.leftBatteryValue : this.rightBatteryValue;
        }
        return this.leftBatteryValue;
    }

    public boolean isRwsEngaged() {
        return this.isRws && this.leftConnected && this.rightConnected;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RwsInfo {");
        Locale locale = Locale.US;
        sb2.append("isRws=" + this.isRws + ", activeBud=" + this.activeBud);
        if (this.isRws) {
            boolean z10 = this.leftConnected;
            byte b10 = this.leftActiveChannel;
            int i3 = this.leftBatteryValue;
            boolean z11 = this.rightConnected;
            byte b11 = this.rightActiveChannel;
            sb2.append("\n\tL: connected=" + z10 + ", channel=" + ((int) b10) + ", battery=" + i3 + "\n\tR: connected=" + z11 + ", channel=" + ((int) b11) + ", battery=" + this.rightBatteryValue);
        } else {
            boolean z12 = this.leftConnected;
            byte b12 = this.leftActiveChannel;
            sb2.append("\n\tconnected=" + z12 + ", channel=" + ((int) b12) + ", battery=" + this.leftBatteryValue);
        }
        if (this.caseBatterySupported) {
            sb2.append("\n\tcaseBatteryValue=" + this.caseBatteryValue);
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
