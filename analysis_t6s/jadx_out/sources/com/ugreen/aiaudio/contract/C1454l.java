package com.ugreen.aiaudio.contract;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1454l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiDiagnosticLevel f27076b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27081h;

    public C1454l(String str, AiDiagnosticLevel level, String str2, String str3, String str4, String str5, String str6, String str7) {
        kotlin.jvm.internal.h.g(level, "level");
        this.f27075a = str;
        this.f27076b = level;
        this.c = str2;
        this.f27077d = str3;
        this.f27078e = str4;
        this.f27079f = str5;
        this.f27080g = str6;
        this.f27081h = str7;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    /* JADX WARN: Code duplicated, block: B:31:0x0049  */
    public final boolean equals(Object obj) {
        boolean zB;
        boolean zB2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1454l)) {
            return false;
        }
        C1454l c1454l = (C1454l) obj;
        if (!kotlin.jvm.internal.h.b(this.f27075a, c1454l.f27075a) || this.f27076b != c1454l.f27076b) {
            return false;
        }
        String str = c1454l.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str == null) {
                zB = true;
            } else {
                zB = false;
            }
        } else if (str == null) {
            zB = false;
        } else {
            zB = kotlin.jvm.internal.h.b(str2, str);
        }
        if (!zB || !kotlin.jvm.internal.h.b(this.f27077d, c1454l.f27077d)) {
            return false;
        }
        String str3 = c1454l.f27078e;
        String str4 = this.f27078e;
        if (str4 == null) {
            if (str3 == null) {
                zB2 = true;
            } else {
                zB2 = false;
            }
        } else if (str3 == null) {
            zB2 = false;
        } else {
            zB2 = kotlin.jvm.internal.h.b(str4, str3);
        }
        return zB2 && kotlin.jvm.internal.h.b(this.f27079f, c1454l.f27079f) && kotlin.jvm.internal.h.b(this.f27080g, c1454l.f27080g) && kotlin.jvm.internal.h.b(this.f27081h, c1454l.f27081h);
    }

    public final int hashCode() {
        int iHashCode = (this.f27076b.hashCode() + (this.f27075a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27077d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27078e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27079f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f27080g;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f27081h;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String strA = TmpConstant.GROUP_ROLE_UNKNOWN;
        String str = this.c;
        String strB = str == null ? TmpConstant.GROUP_ROLE_UNKNOWN : N.b(str);
        String str2 = this.f27078e;
        if (str2 != null) {
            strA = B.a(str2);
        }
        StringBuilder sb2 = new StringBuilder("AiDiagnosticRecord(code=");
        sb2.append(this.f27075a);
        sb2.append(", level=");
        sb2.append(this.f27076b);
        sb2.append(", aiType=");
        D0.c.C(sb2, strB, ", capability=", this.f27077d, ", operationId=");
        D0.c.C(sb2, strA, ", errorType=", this.f27079f, ", vendorCode=");
        return androidx.media3.common.d.k(sb2, this.f27080g, ", detail=", this.f27081h, ")");
    }

    public /* synthetic */ C1454l(String str, AiDiagnosticLevel aiDiagnosticLevel, String str2, String str3, String str4, String str5, String str6, String str7, int i3) {
        this(str, aiDiagnosticLevel, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : str6, (i3 & 128) != 0 ? null : str7);
    }
}
