package com.ugreen.iot.viewModel;

import androidx.appcompat.widget.d1;
import com.ugreen.data.EnvData;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1638w implements InterfaceC1618g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnvData f29272b;
    public final String c;

    public C1638w(EnvData envData, String keyword, List envList) {
        kotlin.jvm.internal.h.g(envList, "envList");
        kotlin.jvm.internal.h.g(keyword, "keyword");
        this.f29271a = envList;
        this.f29272b = envData;
        this.c = keyword;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1638w)) {
            return false;
        }
        C1638w c1638w = (C1638w) obj;
        return kotlin.jvm.internal.h.b(this.f29271a, c1638w.f29271a) && kotlin.jvm.internal.h.b(this.f29272b, c1638w.f29272b) && kotlin.jvm.internal.h.b(this.c, c1638w.c);
    }

    public final int hashCode() {
        int iHashCode = this.f29271a.hashCode() * 31;
        EnvData envData = this.f29272b;
        return this.c.hashCode() + ((iHashCode + (envData == null ? 0 : envData.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EnvUiState(envList=");
        sb2.append(this.f29271a);
        sb2.append(", select=");
        sb2.append(this.f29272b);
        sb2.append(", keyword=");
        return d1.p(this.c, ")", sb2);
    }
}
