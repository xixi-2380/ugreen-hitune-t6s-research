package com.ugreen.mimi.api;

import androidx.appcompat.widget.d1;
import com.ugreen.iot.mimi.data.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f29330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f29331b;

    public g(i iVar, p051dc.a aVar) {
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.iot.mimi.data.d.f28412a;
        this.f29330a = iVar;
        this.f29331b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!this.f29330a.equals(gVar.f29330a) || !this.f29331b.equals(gVar.f29331b)) {
            return false;
        }
        Object obj2 = com.ugreen.iot.mimi.data.d.f28412a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return com.ugreen.iot.mimi.data.d.f28412a.hashCode() + ((this.f29331b.hashCode() + ((this.f29330a.hashCode() + d1.e(d1.e(1582467644, 31, false), 31, false)) * 31)) * 31);
    }

    public final String toString() {
        return "MimiFeatureConfig(clientId=api-client-ugreen-android, clientSecret=91f0290521cd1914b20dfdf4d7982a8270367ce8529a7051a14ff7dadd75e38f, loggingEnabled=false, usageDataCollectionEnabled=false, identityDataSource=" + this.f29330a + ", onExclusiveAudioRequired=" + this.f29331b + ", processorTransport=" + com.ugreen.iot.mimi.data.d.f28412a + ")";
    }
}
