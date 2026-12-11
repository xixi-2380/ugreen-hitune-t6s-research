package com.ugreen.common.dbmigr;

import androidx.compose.foundation.text.o;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27591b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f27592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f27593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27596h;

    public k(String str, String str2, String str3, File file, File file2) {
        this.f27590a = str;
        this.f27591b = str2;
        this.c = str3;
        this.f27592d = file;
        this.f27593e = file2;
        this.f27594f = D0.c.l(str3, "_", str2, "_data_manager.db");
        this.f27595g = str3.concat("_device_manager.db");
        String name = file != null ? file.getName() : null;
        String name2 = file2 != null ? file2.getName() : null;
        StringBuilder sbO = androidx.media3.common.d.o("sourceUser=", str, ",targetUser=", str2, ",country=");
        D0.c.C(sbO, str3, ",data=", name, ",device=");
        sbO.append(name2);
        this.f27596h = sbO.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f27590a, kVar.f27590a) && kotlin.jvm.internal.h.b(this.f27591b, kVar.f27591b) && kotlin.jvm.internal.h.b(this.c, kVar.c) && kotlin.jvm.internal.h.b(this.f27592d, kVar.f27592d) && kotlin.jvm.internal.h.b(this.f27593e, kVar.f27593e);
    }

    public final int hashCode() {
        int iD = o.d(o.d(this.f27590a.hashCode() * 31, 31, this.f27591b), 31, this.c);
        File file = this.f27592d;
        int iHashCode = (iD + (file == null ? 0 : file.hashCode())) * 31;
        File file2 = this.f27593e;
        return iHashCode + (file2 != null ? file2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("RepairJob(sourceUserId=", this.f27590a, ", targetUserId=", this.f27591b, ", countryId=");
        sbO.append(this.c);
        sbO.append(", wrongDataFile=");
        sbO.append(this.f27592d);
        sbO.append(", wrongDeviceFile=");
        sbO.append(this.f27593e);
        sbO.append(")");
        return sbO.toString();
    }
}
