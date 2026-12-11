package com.baidu.bbalbscesium;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class d implements Comparator<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f15876a;

    public d(c cVar) {
        this.f15876a = cVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        int i3 = bVar2.f15761b - bVar.f15761b;
        if (i3 == 0) {
            boolean z10 = bVar.f15762d;
            if (z10 && bVar2.f15762d) {
                return 0;
            }
            if (z10) {
                return -1;
            }
            if (bVar2.f15762d) {
                return 1;
            }
        }
        return i3;
    }
}
