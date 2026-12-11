package com.ugreen.care.repo.languagepack;

import java.util.Comparator;
import kotlin.jvm.internal.h;
import p281x9.x;
import p281x9.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i3;
        x xVar = x.f38459e;
        x xVar2 = x.f38458d;
        x xVar3 = x.f38457b;
        y yVar = ((w9.b) obj).f38210d;
        x xVar4 = x.c;
        int i10 = 4;
        if (h.b(yVar, xVar4)) {
            i3 = 0;
        } else if (h.b(yVar, xVar3)) {
            i3 = 1;
        } else if (h.b(yVar, xVar2)) {
            i3 = 2;
        } else {
            i3 = h.b(yVar, xVar) ? 3 : 4;
        }
        Integer numValueOf = Integer.valueOf(i3);
        y yVar2 = ((w9.b) obj2).f38210d;
        if (h.b(yVar2, xVar4)) {
            i10 = 0;
        } else if (h.b(yVar2, xVar3)) {
            i10 = 1;
        } else if (h.b(yVar2, xVar2)) {
            i10 = 2;
        } else if (h.b(yVar2, xVar)) {
            i10 = 3;
        }
        return R5.a.l(numValueOf, Integer.valueOf(i10));
    }
}
