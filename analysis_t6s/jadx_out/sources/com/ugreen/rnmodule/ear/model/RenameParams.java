package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/RenameParams;", "", "name", "", "deviceUniqueCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDeviceUniqueCode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RenameParams {
    private final String deviceUniqueCode;
    private final String name;

    public RenameParams(String name, String str) {
        h.g(name, "name");
        this.name = name;
        this.deviceUniqueCode = str;
    }

    public static /* synthetic */ RenameParams copy$default(RenameParams renameParams, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = renameParams.name;
        }
        if ((i3 & 2) != 0) {
            str2 = renameParams.deviceUniqueCode;
        }
        return renameParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final RenameParams copy(String name, String deviceUniqueCode) {
        h.g(name, "name");
        return new RenameParams(name, deviceUniqueCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenameParams)) {
            return false;
        }
        RenameParams renameParams = (RenameParams) other;
        return h.b(this.name, renameParams.name) && h.b(this.deviceUniqueCode, renameParams.deviceUniqueCode);
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.deviceUniqueCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d.i("RenameParams(name=", this.name, ", deviceUniqueCode=", this.deviceUniqueCode, ")");
    }

    public /* synthetic */ RenameParams(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2);
    }
}
