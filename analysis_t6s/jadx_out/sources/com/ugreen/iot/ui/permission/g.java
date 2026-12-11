package com.ugreen.iot.ui.permission;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlePermissionState f28839b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28840d;

    public g(boolean z10, BlePermissionState permissionState, boolean z11, boolean z12) {
        h.g(permissionState, "permissionState");
        this.f28838a = z10;
        this.f28839b = permissionState;
        this.c = z11;
        this.f28840d = z12;
    }

    public static g a(g gVar, BlePermissionState permissionState, boolean z10, boolean z11, int i3) {
        boolean z12 = gVar.f28838a;
        if ((i3 & 4) != 0) {
            z10 = gVar.c;
        }
        if ((i3 & 8) != 0) {
            z11 = gVar.f28840d;
        }
        gVar.getClass();
        h.g(permissionState, "permissionState");
        return new g(z12, permissionState, z10, z11);
    }

    public final BleBlockReason b() {
        if (!this.f28838a) {
            return BleBlockReason.UNSUPPORTED;
        }
        BlePermissionState blePermissionState = BlePermissionState.REQUESTING;
        BlePermissionState blePermissionState2 = this.f28839b;
        if (blePermissionState2 == blePermissionState) {
            return BleBlockReason.PERMISSION_REQUESTING;
        }
        if (blePermissionState2 != BlePermissionState.GRANTED) {
            return BleBlockReason.PERMISSION_DENIED;
        }
        if (!this.c) {
            return BleBlockReason.BLUETOOTH_DISABLED;
        }
        if (this.f28840d) {
            return null;
        }
        return BleBlockReason.LOCATION_DISABLED;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28838a == gVar.f28838a && this.f28839b == gVar.f28839b && this.c == gVar.c && this.f28840d == gVar.f28840d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28840d) + d1.e((this.f28839b.hashCode() + (Boolean.hashCode(this.f28838a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "BlePrerequisiteState(isSupportBle=" + this.f28838a + ", permissionState=" + this.f28839b + ", isBluetoothEnabled=" + this.c + ", isLocationEnabled=" + this.f28840d + ")";
    }
}
