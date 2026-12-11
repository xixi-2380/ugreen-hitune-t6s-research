package U2;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.producers.AbstractC1080d;
import com.facebook.imagepipeline.producers.C1078b;
import com.facebook.imagepipeline.producers.C1083g;
import com.facebook.imagepipeline.producers.C1084h;
import com.facebook.imagepipeline.producers.C1086j;
import com.facebook.imagepipeline.producers.C1089m;
import com.facebook.imagepipeline.producers.C1094s;
import com.facebook.imagepipeline.producers.C1097v;
import com.facebook.imagepipeline.producers.G;
import com.facebook.imagepipeline.producers.H;
import com.facebook.imagepipeline.producers.I;
import com.facebook.imagepipeline.producers.K;
import com.facebook.imagepipeline.producers.M;
import com.facebook.imagepipeline.producers.O;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.imagepipeline.producers.U;
import com.facebook.imagepipeline.producers.Z;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.f0;
import com.facebook.imagepipeline.producers.h0;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Lazy f5161A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Lazy f5162B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f5163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f5164b;
    public final AbstractC1080d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f5166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DownsampleMode f5167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p072f3.b f5169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f5170i;
    public final LinkedHashMap j;
    public final Lazy k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f5171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f5172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f5173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f5174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lazy f5175p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Lazy f5176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f5177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Lazy f5178s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Lazy f5179t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Lazy f5180u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Lazy f5181v;
    public final Lazy w;
    public final Lazy x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Lazy f5182y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Lazy f5183z;

    public n(ContentResolver contentResolver, l producerFactory, AbstractC1080d networkFetcher, boolean z10, Q threadHandoffProducerQueue, DownsampleMode downsampleMode, boolean z11, p072f3.d imageTranscoderFactory, Set set) {
        kotlin.jvm.internal.h.g(contentResolver, "contentResolver");
        kotlin.jvm.internal.h.g(producerFactory, "producerFactory");
        kotlin.jvm.internal.h.g(networkFetcher, "networkFetcher");
        kotlin.jvm.internal.h.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.h.g(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.h.g(imageTranscoderFactory, "imageTranscoderFactory");
        this.f5163a = contentResolver;
        this.f5164b = producerFactory;
        this.c = networkFetcher;
        this.f5165d = z10;
        this.f5166e = threadHandoffProducerQueue;
        this.f5167f = downsampleMode;
        this.f5168g = z11;
        this.f5169h = imageTranscoderFactory;
        this.f5170i = set;
        this.j = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        final int i3 = 0;
        this.k = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i3) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i10 = 17;
        this.f5171l = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i10) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i11 = 1;
        this.f5172m = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i11) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i12 = 2;
        this.f5173n = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i12) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i13 = 3;
        this.f5174o = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i13) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i14 = 4;
        this.f5175p = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i14) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i15 = 5;
        this.f5176q = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i15) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i16 = 6;
        this.f5177r = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i16) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i17 = 7;
        this.f5178s = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i17) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i18 = 8;
        this.f5179t = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i18) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i19 = 9;
        this.f5180u = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i19) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i20 = 10;
        this.f5181v = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i20) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i21 = 11;
        this.w = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i21) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i22 = 12;
        this.x = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i22) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i23 = 13;
        this.f5182y = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i23) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i24 = 14;
        this.f5183z = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i24) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i25 = 15;
        this.f5161A = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i25) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
        final int i26 = 16;
        this.f5162B = kotlin.d.b(new p051dc.a(this) { // from class: U2.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f5160b;

            {
                this.f5160b = this;
            }

            @Override // p051dc.a
            public final Object invoke() throws Throwable {
                Z zA;
                boolean z12 = false;
                switch (i26) {
                    case 0:
                        n nVar = this.f5160b;
                        p058e3.a.s();
                        Object value = nVar.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value, "getValue(...)");
                        return new C1078b((U) value, 1);
                    case 1:
                        n nVar2 = this.f5160b;
                        p058e3.a.s();
                        Object value2 = nVar2.f5179t.getValue();
                        kotlin.jvm.internal.h.f(value2, "getValue(...)");
                        return new C1078b((U) value2, 1);
                    case 2:
                        n nVar3 = this.f5160b;
                        p058e3.a.s();
                        return nVar3.e((U) nVar3.f5176q.getValue());
                    case 3:
                        n nVar4 = this.f5160b;
                        p058e3.a.s();
                        l lVar = nVar4.f5164b;
                        U u3 = (U) nVar4.f5176q.getValue();
                        Q q3 = nVar4.f5166e;
                        lVar.getClass();
                        return new c0(u3, q3);
                    case 4:
                        n nVar5 = this.f5160b;
                        p058e3.a.s();
                        l lVar2 = nVar5.f5164b;
                        Object value3 = nVar5.f5174o.getValue();
                        kotlin.jvm.internal.h.f(value3, "getValue(...)");
                        lVar2.getClass();
                        return new C1078b((U) value3, 2);
                    case 5:
                        n nVar6 = this.f5160b;
                        p058e3.a.s();
                        AbstractC1080d networkFetcher2 = nVar6.c;
                        synchronized (nVar6) {
                            try {
                                kotlin.jvm.internal.h.g(networkFetcher2, "networkFetcher");
                                p058e3.a.s();
                                l lVar3 = nVar6.f5164b;
                                C1078b c1078b = new C1078b(nVar6.g(new C1097v(lVar3.j, lVar3.f5147d, networkFetcher2, 2)), 0);
                                l lVar4 = nVar6.f5164b;
                                if (nVar6.f5165d && nVar6.f5167f != DownsampleMode.NEVER) {
                                    z12 = true;
                                }
                                zA = lVar4.a(c1078b, z12, nVar6.f5169h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return zA;
                    case 6:
                        n nVar7 = this.f5160b;
                        p058e3.a.s();
                        l lVar5 = nVar7.f5164b;
                        Object value4 = nVar7.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value4, "getValue(...)");
                        lVar5.getClass();
                        return new C1078b((U) value4, 2);
                    case 7:
                        n nVar8 = this.f5160b;
                        p058e3.a.s();
                        l lVar6 = nVar8.f5164b;
                        ExecutorService executor = (ExecutorService) lVar6.f5152i.f5075b;
                        X1.b pooledByteBufferFactory = lVar6.j;
                        kotlin.jvm.internal.h.g(executor, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                        return new c0(nVar8.g(new C1089m(executor, pooledByteBufferFactory, 1)), nVar8.f5166e);
                    case 8:
                        n nVar9 = this.f5160b;
                        p058e3.a.s();
                        l lVar7 = nVar9.f5164b;
                        return new c0(nVar9.g(new H((ExecutorService) lVar7.f5152i.f5075b, lVar7.j, lVar7.f5145a, 0)), nVar9.f5166e);
                    case 9:
                        n nVar10 = this.f5160b;
                        l lVar8 = nVar10.f5164b;
                        ExecutorService executor2 = (ExecutorService) lVar8.f5152i.f5075b;
                        X1.b pooledByteBufferFactory2 = lVar8.j;
                        kotlin.jvm.internal.h.g(executor2, "executor");
                        kotlin.jvm.internal.h.g(pooledByteBufferFactory2, "pooledByteBufferFactory");
                        return nVar10.f(new C1089m(executor2, pooledByteBufferFactory2, 1), new h0[]{new K((ExecutorService) lVar8.f5152i.f5075b, lVar8.j, lVar8.f5145a)});
                    case 10:
                        n nVar11 = this.f5160b;
                        l lVar9 = nVar11.f5164b;
                        return nVar11.d(new O((ExecutorService) lVar9.f5152i.f5075b, lVar9.f5145a, 1));
                    case 11:
                        n nVar12 = this.f5160b;
                        l lVar10 = nVar12.f5164b;
                        ExecutorService executorService = (ExecutorService) lVar10.f5152i.f5075b;
                        X1.b bVar = lVar10.j;
                        ContentResolver contentResolver2 = lVar10.f5145a;
                        H h10 = new H(executorService, bVar, contentResolver2, 0);
                        a aVar = lVar10.f5152i;
                        return nVar12.f(h10, new h0[]{new I((ExecutorService) aVar.f5075b, bVar, contentResolver2), new K((ExecutorService) aVar.f5075b, bVar, contentResolver2)});
                    case 12:
                        n nVar13 = this.f5160b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        l lVar11 = nVar13.f5164b;
                        return nVar13.d(new O((ExecutorService) lVar11.f5152i.f5076d, lVar11.f5145a, 0));
                    case 13:
                        n nVar14 = this.f5160b;
                        l lVar12 = nVar14.f5164b;
                        return nVar14.f(new H((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a, 1), new h0[]{new K((ExecutorService) lVar12.f5152i.f5075b, lVar12.j, lVar12.f5145a)});
                    case 14:
                        n nVar15 = this.f5160b;
                        l lVar13 = nVar15.f5164b;
                        return nVar15.f(new G((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5146b), new h0[]{new K((ExecutorService) lVar13.f5152i.f5075b, lVar13.j, lVar13.f5145a)});
                    case 15:
                        n nVar16 = this.f5160b;
                        l lVar14 = nVar16.f5164b;
                        return nVar16.f(new G((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.c), new h0[]{new K((ExecutorService) lVar14.f5152i.f5075b, lVar14.j, lVar14.f5145a)});
                    case 16:
                        n nVar17 = this.f5160b;
                        l lVar15 = nVar17.f5164b;
                        return nVar17.e(lVar15.a(new C1078b(new C1089m(p219r2.a.f37502a, lVar15.j, 0), 0), true, nVar17.f5169h));
                    default:
                        n nVar18 = this.f5160b;
                        p058e3.a.s();
                        Object value5 = nVar18.f5178s.getValue();
                        kotlin.jvm.internal.h.f(value5, "getValue(...)");
                        return new C1078b((U) value5, 1);
                }
            }
        });
    }

    public final U a(com.facebook.imagepipeline.request.b bVar) {
        p058e3.a.s();
        Uri sourceUri = bVar.getSourceUri();
        kotlin.jvm.internal.h.f(sourceUri, "getSourceUri(...)");
        int sourceUriType = bVar.getSourceUriType();
        if (sourceUriType == 0) {
            return (U) this.f5173n.getValue();
        }
        Lazy lazy = this.f5181v;
        Lazy lazy2 = this.x;
        switch (sourceUriType) {
            case 2:
                return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? (U) lazy2.getValue() : (U) lazy.getValue();
            case 3:
                return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? (U) lazy2.getValue() : (U) this.f5180u.getValue();
            case 4:
                if (bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                    return (U) lazy2.getValue();
                }
                String type = this.f5163a.getType(sourceUri);
                Object obj = p260v2.a.f37930a;
                return type != null ? x.v0(type, "video/", false) : false ? (U) lazy.getValue() : (U) this.w.getValue();
            case 5:
                return (U) this.f5161A.getValue();
            case 6:
                return (U) this.f5183z.getValue();
            case 7:
                return (U) this.f5162B.getValue();
            case 8:
                return (U) this.f5182y.getValue();
            default:
                Set set = this.f5170i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        throw AbstractC1141j.j(it);
                    }
                }
                throw new IllegalArgumentException(D0.c.k("Unsupported uri scheme! Uri is: ", com.facebook.imagepipeline.cache.m.d(sourceUri)));
        }
    }

    public final U b(com.facebook.imagepipeline.request.b bVar) {
        if (!(bVar.getLowestPermittedRequestLevel().getValue() <= ImageRequest$RequestLevel.ENCODED_MEMORY_CACHE.getValue())) {
            throw new IllegalArgumentException();
        }
        int sourceUriType = bVar.getSourceUriType();
        if (sourceUriType == 0) {
            Object value = this.f5175p.getValue();
            kotlin.jvm.internal.h.f(value, "getValue(...)");
            return (U) value;
        }
        if (sourceUriType == 2 || sourceUriType == 3) {
            Object value2 = this.f5177r.getValue();
            kotlin.jvm.internal.h.f(value2, "getValue(...)");
            return (U) value2;
        }
        Uri sourceUri = bVar.getSourceUri();
        kotlin.jvm.internal.h.f(sourceUri, "getSourceUri(...)");
        throw new IllegalArgumentException(D0.c.k("Unsupported uri scheme for encoded image fetch! Uri is: ", com.facebook.imagepipeline.cache.m.d(sourceUri)));
    }

    public final synchronized U c(U u3) {
        U u5;
        u5 = (U) this.j.get(u3);
        if (u5 == null) {
            l lVar = this.f5164b;
            C1097v c1097v = new C1097v(u3, lVar.f5156o, (ExecutorService) lVar.f5152i.f5076d);
            l lVar2 = this.f5164b;
            C1097v c1097v2 = new C1097v(lVar2.f5154m, lVar2.f5155n, c1097v, 3);
            this.j.put(u3, c1097v2);
            u5 = c1097v2;
        }
        return u5;
    }

    public final U d(U u3) {
        l lVar = this.f5164b;
        y yVar = lVar.f5154m;
        com.facebook.imagepipeline.cache.g cacheKeyFactory = lVar.f5155n;
        c0 c0Var = new c0(new C1084h(cacheKeyFactory, new C1086j(yVar, cacheKeyFactory, u3, 0)), this.f5166e);
        y memoryCache = lVar.f5154m;
        kotlin.jvm.internal.h.g(memoryCache, "memoryCache");
        kotlin.jvm.internal.h.g(cacheKeyFactory, "cacheKeyFactory");
        return new C1083g(memoryCache, cacheKeyFactory, c0Var, 0);
    }

    public final U e(U inputProducer) {
        kotlin.jvm.internal.h.g(inputProducer, "inputProducer");
        p058e3.a.s();
        l lVar = this.f5164b;
        return d(new C1094s(lVar.f5147d, (ExecutorService) lVar.f5152i.c, lVar.f5148e, lVar.f5149f, lVar.f5150g, lVar.f5151h, inputProducer, lVar.f5158q, lVar.f5157p));
    }

    public final U f(M m2, h0[] h0VarArr) {
        C1078b c1078b = new C1078b(g(m2), 0);
        l lVar = this.f5164b;
        p072f3.b bVar = this.f5169h;
        return e(new c0(lVar.a(new C1078b(h0VarArr), true, bVar), new f0((ExecutorService) lVar.f5152i.f5077e, lVar.a(c1078b, true, bVar))));
    }

    public final C1084h g(U u3) {
        boolean z10 = this.f5168g;
        l lVar = this.f5164b;
        if (z10) {
            p058e3.a.s();
            p242t2.f fVar = lVar.k;
            com.facebook.imagepipeline.cache.g gVar = lVar.f5155n;
            u3 = new C1097v(fVar, gVar, new C1097v(fVar, gVar, u3, 1), 0);
        }
        y yVar = lVar.f5153l;
        com.facebook.imagepipeline.cache.g gVar2 = lVar.f5155n;
        return new C1084h(gVar2, (U) new C1086j(yVar, gVar2, u3, 1));
    }
}
