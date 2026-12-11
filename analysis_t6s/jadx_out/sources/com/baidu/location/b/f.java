package com.baidu.location.b;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class f implements Comparator<e.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f16222a;

    public f(e eVar) {
        this.f16222a = eVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(e.d dVar, e.d dVar2) {
        int i3 = dVar.f16216b;
        int i10 = dVar2.f16216b;
        if (i3 > i10) {
            return -1;
        }
        return i3 == i10 ? 0 : 1;
    }
}
