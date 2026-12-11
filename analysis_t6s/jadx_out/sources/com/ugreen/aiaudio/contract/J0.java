package com.ugreen.aiaudio.contract;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26995b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26998f;

    public J0(String recordId, String text, String language, String templateId, String str, String str2) {
        kotlin.jvm.internal.h.g(recordId, "recordId");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(language, "language");
        kotlin.jvm.internal.h.g(templateId, "templateId");
        this.f26994a = recordId;
        this.f26995b = text;
        this.c = language;
        this.f26996d = templateId;
        this.f26997e = str;
        this.f26998f = str2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    public final boolean equals(Object obj) {
        boolean zB;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j2 = (J0) obj;
        if (!kotlin.jvm.internal.h.b(this.f26994a, j2.f26994a) || !kotlin.jvm.internal.h.b(this.f26995b, j2.f26995b) || !kotlin.jvm.internal.h.b(this.c, j2.c) || !kotlin.jvm.internal.h.b(this.f26996d, j2.f26996d) || !kotlin.jvm.internal.h.b(this.f26997e, j2.f26997e)) {
            return false;
        }
        String str = j2.f26998f;
        String str2 = this.f26998f;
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
        return zB;
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f26994a.hashCode() * 31, 31, this.f26995b), 31, this.c), 31, this.f26996d);
        String str = this.f26997e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26998f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f26998f;
        String strB = str == null ? TmpConstant.GROUP_ROLE_UNKNOWN : N.b(str);
        StringBuilder sbO = androidx.media3.common.d.o("SummaryRequest(recordId=", this.f26994a, ", text=", this.f26995b, ", language=");
        D0.c.C(sbO, this.c, ", templateId=", this.f26996d, ", targetLanguage=");
        return androidx.media3.common.d.k(sbO, this.f26997e, ", aiType=", strB, ")");
    }
}
