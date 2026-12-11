package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/PermissionChangedPayload;", "", "", "type", "", "granted", "showAlert", "<init>", "(Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZZ)Lcom/ugreen/rnmodule/ear/model/PermissionChangedPayload;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Z", "getGranted", "getShowAlert", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PermissionChangedPayload {
    private final boolean granted;
    private final boolean showAlert;
    private final String type;

    public PermissionChangedPayload(String type, boolean z10, boolean z11) {
        h.g(type, "type");
        this.type = type;
        this.granted = z10;
        this.showAlert = z11;
    }

    public static /* synthetic */ PermissionChangedPayload copy$default(PermissionChangedPayload permissionChangedPayload, String str, boolean z10, boolean z11, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = permissionChangedPayload.type;
        }
        if ((i3 & 2) != 0) {
            z10 = permissionChangedPayload.granted;
        }
        if ((i3 & 4) != 0) {
            z11 = permissionChangedPayload.showAlert;
        }
        return permissionChangedPayload.copy(str, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getGranted() {
        return this.granted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowAlert() {
        return this.showAlert;
    }

    public final PermissionChangedPayload copy(String type, boolean granted, boolean showAlert) {
        h.g(type, "type");
        return new PermissionChangedPayload(type, granted, showAlert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionChangedPayload)) {
            return false;
        }
        PermissionChangedPayload permissionChangedPayload = (PermissionChangedPayload) other;
        return h.b(this.type, permissionChangedPayload.type) && this.granted == permissionChangedPayload.granted && this.showAlert == permissionChangedPayload.showAlert;
    }

    public final boolean getGranted() {
        return this.granted;
    }

    public final boolean getShowAlert() {
        return this.showAlert;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showAlert) + d1.e(this.type.hashCode() * 31, 31, this.granted);
    }

    public String toString() {
        String str = this.type;
        boolean z10 = this.granted;
        return AbstractC1141j.q(d.p("PermissionChangedPayload(type=", str, ", granted=", z10, ", showAlert="), this.showAlert, ")");
    }
}
