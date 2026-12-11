package com.google.common.collect;

import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1223h3 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f21875b;

    public /* synthetic */ C1223h3(Map.Entry entry, int i3) {
        this.f21874a = i3;
        this.f21875b = entry;
    }

    @Override // com.google.common.collect.H0
    public final Map.Entry a() {
        switch (this.f21874a) {
            case 0:
                break;
        }
        return this.f21875b;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        switch (this.f21874a) {
            case 0:
                break;
        }
        return this.f21875b;
    }

    @Override // com.google.common.collect.H0, java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f21874a) {
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (com.google.common.base.y.u(getKey(), entry.getKey()) && com.google.common.base.y.u(getValue(), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // com.google.common.collect.H0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.f21874a) {
            case 0:
                MutableClassToInstanceMap.cast((Class) getKey(), obj);
                break;
            default:
                obj.getClass();
                break;
        }
        return super.setValue(obj);
    }
}
