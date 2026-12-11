package com.baidu.sec.privacy.d;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e implements Comparator<d.c> {
    public e(d dVar) {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(d.c cVar, d.c cVar2) {
        int i3 = cVar2.c - cVar.c;
        if (i3 == 0) {
            boolean z10 = cVar.f19159b;
            if (z10 && cVar2.f19159b) {
                return 0;
            }
            if (z10) {
                return -1;
            }
            if (cVar2.f19159b) {
                return 1;
            }
        }
        return i3;
    }
}
