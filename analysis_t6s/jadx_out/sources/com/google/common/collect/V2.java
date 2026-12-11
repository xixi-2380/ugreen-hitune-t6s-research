package com.google.common.collect;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class V2 extends AbstractC1187a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1253n3 f21764b;

    public V2(AbstractC1253n3 abstractC1253n3) {
        this.f21764b = abstractC1253n3;
    }

    @Override // com.google.common.collect.AbstractC1187a2
    public final Map w() {
        return new TreeMap(this.f21764b);
    }
}
