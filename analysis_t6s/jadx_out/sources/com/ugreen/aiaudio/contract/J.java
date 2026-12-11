package com.ugreen.aiaudio.contract;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26992b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26993d;

    public J(String nodeCode, String nodeName, List templates, int i3) {
        kotlin.jvm.internal.h.g(nodeCode, "nodeCode");
        kotlin.jvm.internal.h.g(nodeName, "nodeName");
        kotlin.jvm.internal.h.g(templates, "templates");
        this.f26991a = nodeCode;
        this.f26992b = nodeName;
        this.c = templates;
        this.f26993d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j = (J) obj;
        return kotlin.jvm.internal.h.b(this.f26991a, j.f26991a) && kotlin.jvm.internal.h.b(this.f26992b, j.f26992b) && kotlin.jvm.internal.h.b(this.c, j.c) && this.f26993d == j.f26993d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26993d) + androidx.compose.foundation.text.o.e(this.c, androidx.compose.foundation.text.o.d(this.f26991a.hashCode() * 31, 31, this.f26992b), 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AiSummaryTemplateGroup(nodeCode=", this.f26991a, ", nodeName=", this.f26992b, ", templates=");
        sbO.append(this.c);
        sbO.append(", type=");
        sbO.append(this.f26993d);
        sbO.append(")");
        return sbO.toString();
    }
}
