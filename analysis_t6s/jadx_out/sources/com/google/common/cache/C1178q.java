package com.google.common.cache;

import java.util.AbstractQueue;

/* JADX INFO: renamed from: com.google.common.cache.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1178q extends com.google.common.collect.I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21606b;
    public final /* synthetic */ AbstractQueue c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1178q(AbstractQueue abstractQueue, S s10, int i3) {
        super(s10);
        this.f21606b = i3;
        this.c = abstractQueue;
    }

    @Override // com.google.common.collect.I
    public final Object a(Object obj) {
        switch (this.f21606b) {
            case 0:
                S nextInAccessQueue = ((S) obj).getNextInAccessQueue();
                if (nextInAccessQueue == ((C1177p) ((r) this.c).f21608b)) {
                    return null;
                }
                return nextInAccessQueue;
            default:
                S nextInWriteQueue = ((S) obj).getNextInWriteQueue();
                if (nextInWriteQueue == ((C1177p) ((r) this.c).f21608b)) {
                    return null;
                }
                return nextInWriteQueue;
        }
    }
}
