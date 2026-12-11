package coil.request;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.widget.ImageView;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import coil.p039size.Precision;
import coil.p039size.Scale;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.AbstractC2133w;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f14363b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p205q1.a f14364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f14365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p191p1.b f14366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public coil.decode.h f14368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f14369i;
    public p228s1.d j;
    public Headers.Builder k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f14370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f14371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f14372n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f14373o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0.e f14374p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p191p1.b f14375q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f14376r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f14377s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f14378t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f14379u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public coil.p039size.g f14380v;
    public AbstractC0960s w;
    public coil.p039size.g x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Scale f14381y;

    public h(Context context) {
        this.f14362a = context;
        this.f14363b = coil.util.h.f14460a;
        this.c = null;
        this.f14364d = null;
        this.f14365e = null;
        this.f14366f = null;
        this.f14367g = null;
        this.f14368h = null;
        this.f14369i = EmptyList.INSTANCE;
        this.j = null;
        this.k = null;
        this.f14370l = null;
        this.f14371m = true;
        this.f14372n = null;
        this.f14373o = true;
        this.f14374p = null;
        this.f14375q = null;
        this.f14376r = null;
        this.f14377s = null;
        this.f14378t = null;
        this.f14379u = null;
        this.f14380v = null;
        this.w = null;
        this.x = null;
        this.f14381y = null;
    }

    public final j a() {
        AbstractC2133w abstractC2133w;
        Object obj;
        KeyEvent.Callback callback;
        coil.p039size.g eVar;
        Object obj2 = this.c;
        if (obj2 == null) {
            obj2 = l.f14412b;
        }
        Object obj3 = obj2;
        p205q1.a aVar = this.f14364d;
        i iVar = this.f14365e;
        p191p1.b bVar = this.f14366f;
        String str = this.f14367g;
        b bVar2 = this.f14363b;
        Bitmap.Config config = bVar2.f14354g;
        Precision precision = bVar2.f14353f;
        coil.decode.h hVar = this.f14368h;
        List list = this.f14369i;
        p228s1.d dVar = this.j;
        if (dVar == null) {
            dVar = bVar2.f14352e;
        }
        p228s1.d dVar2 = dVar;
        Headers.Builder builder = this.k;
        Headers headersBuild = builder != null ? builder.build() : null;
        if (headersBuild == null) {
            headersBuild = coil.util.k.c;
        } else {
            Bitmap.Config[] configArr = coil.util.k.f14464a;
        }
        Headers headers = headersBuild;
        LinkedHashMap linkedHashMap = this.f14370l;
        q qVar = linkedHashMap != null ? new q(coil.util.f.e(linkedHashMap)) : null;
        if (qVar == null) {
            qVar = q.f14434b;
        }
        q qVar2 = qVar;
        Boolean bool = this.f14372n;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f14363b.f14355h;
        this.f14363b.getClass();
        b bVar3 = this.f14363b;
        CachePolicy cachePolicy = bVar3.f14356i;
        CachePolicy cachePolicy2 = bVar3.j;
        CachePolicy cachePolicy3 = bVar3.k;
        AbstractC2133w abstractC2133w2 = bVar3.f14349a;
        AbstractC2133w abstractC2133w3 = bVar3.f14350b;
        AbstractC2133w abstractC2133w4 = bVar3.c;
        AbstractC2133w abstractC2133w5 = bVar3.f14351d;
        AbstractC0960s lifecycle = this.w;
        Context context = this.f14362a;
        if (lifecycle == null) {
            p205q1.a aVar2 = this.f14364d;
            abstractC2133w = abstractC2133w4;
            Object context2 = aVar2 instanceof p205q1.a ? aVar2.f37355b.getContext() : context;
            while (true) {
                if (context2 instanceof C) {
                    lifecycle = ((C) context2).getLifecycle();
                    break;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = g.f14361b;
            }
        } else {
            abstractC2133w = abstractC2133w4;
        }
        AbstractC0960s abstractC0960s = lifecycle;
        coil.p039size.g cVar = this.f14380v;
        if (cVar == null && (cVar = this.x) == null) {
            p205q1.a aVar3 = this.f14364d;
            if (aVar3 instanceof p205q1.a) {
                ImageView imageView = aVar3.f37355b;
                if (imageView != null) {
                    ImageView.ScaleType scaleType = imageView.getScaleType();
                    obj = obj3;
                    if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX) {
                        eVar = new coil.p039size.d(coil.p039size.f.c);
                    }
                    cVar = eVar;
                } else {
                    obj = obj3;
                }
                eVar = new coil.p039size.e(imageView);
                cVar = eVar;
            } else {
                obj = obj3;
                cVar = new coil.p039size.c(context);
            }
        } else {
            obj = obj3;
        }
        coil.p039size.g gVar = cVar;
        Scale scale = this.f14381y;
        if (scale == null) {
            coil.p039size.g gVar2 = this.f14380v;
            coil.p039size.i iVar2 = gVar2 instanceof coil.p039size.i ? (coil.p039size.i) gVar2 : null;
            if (iVar2 == null || (callback = ((coil.p039size.e) iVar2).f14448a) == null) {
                p205q1.a aVar4 = this.f14364d;
                if (!(aVar4 instanceof p205q1.a)) {
                    aVar4 = null;
                }
                callback = aVar4 != null ? aVar4.f37355b : null;
            }
            if (callback instanceof ImageView) {
                Bitmap.Config[] configArr2 = coil.util.k.f14464a;
                ImageView.ScaleType scaleType2 = ((ImageView) callback).getScaleType();
                int i3 = scaleType2 == null ? -1 : coil.util.j.f14462a[scaleType2.ordinal()];
                scale = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? Scale.FIT : Scale.FILL;
            } else {
                scale = Scale.FIT;
            }
        }
        Scale scale2 = scale;
        C0.e eVar2 = this.f14374p;
        n nVar = eVar2 != null ? new n(coil.util.f.e(eVar2.f524a)) : null;
        if (nVar == null) {
            nVar = n.f14426b;
        }
        return new j(context, obj, aVar, iVar, bVar, str, config, precision, hVar, list, dVar2, headers, qVar2, this.f14371m, zBooleanValue, false, this.f14373o, cachePolicy, cachePolicy2, cachePolicy3, abstractC2133w2, abstractC2133w3, abstractC2133w, abstractC2133w5, abstractC0960s, gVar, scale2, nVar, this.f14375q, this.f14376r, this.f14377s, this.f14378t, this.f14379u, new c(this.f14380v, this.j, this.f14372n), this.f14363b);
    }

    public final void b(ImageView imageView) {
        this.f14364d = new p205q1.a(imageView);
        this.w = null;
        this.x = null;
        this.f14381y = null;
    }

    public h(j jVar, Context context) {
        this.f14362a = context;
        this.f14363b = jVar.f14390I;
        this.c = jVar.f14392b;
        this.f14364d = jVar.c;
        this.f14365e = jVar.f14393d;
        this.f14366f = jVar.f14394e;
        this.f14367g = jVar.f14395f;
        c cVar = jVar.f14389H;
        this.f14368h = jVar.f14398i;
        this.f14369i = jVar.j;
        this.j = cVar.f14358b;
        this.k = jVar.f14399l.newBuilder();
        this.f14370l = E.U(jVar.f14400m.f14435a);
        this.f14371m = jVar.f14401n;
        this.f14372n = cVar.c;
        this.f14373o = jVar.f14404q;
        n nVar = jVar.f14383B;
        nVar.getClass();
        this.f14374p = new C0.e(nVar);
        this.f14375q = jVar.f14384C;
        this.f14376r = jVar.f14385D;
        this.f14377s = jVar.f14386E;
        this.f14378t = jVar.f14387F;
        this.f14379u = jVar.f14388G;
        this.f14380v = cVar.f14357a;
        if (jVar.f14391a == context) {
            this.w = jVar.f14410y;
            this.x = jVar.f14411z;
            this.f14381y = jVar.f14382A;
        } else {
            this.w = null;
            this.x = null;
            this.f14381y = null;
        }
    }
}
