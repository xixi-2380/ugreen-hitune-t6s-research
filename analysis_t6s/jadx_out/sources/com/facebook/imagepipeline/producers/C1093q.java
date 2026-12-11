package com.facebook.imagepipeline.producers;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1093q extends AbstractC1082f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20183b;

    public /* synthetic */ C1093q(Object obj, int i3) {
        this.f20182a = i3;
        this.f20183b = obj;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public final void a() {
        switch (this.f20182a) {
            case 0:
                break;
            case 1:
                ((AtomicBoolean) this.f20183b).set(true);
                break;
            case 2:
                ((J) this.f20183b).a();
                break;
            case 3:
                ((L) this.f20183b).a();
                break;
            case 4:
                ((N) this.f20183b).a();
                break;
            case 5:
                ((L) this.f20183b).a();
                break;
            default:
                T t3 = (T) this.f20183b;
                if (t3.n()) {
                    ((AbstractC1079c) t3.f20198b).c();
                }
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public void b() {
        switch (this.f20182a) {
            case 0:
                r rVar = (r) this.f20183b;
                if (((C1081e) rVar.c).f()) {
                    rVar.f20188h.c();
                }
                break;
        }
    }

    private final void e() {
    }
}
