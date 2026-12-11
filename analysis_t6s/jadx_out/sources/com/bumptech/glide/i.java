package com.bumptech.glide;

import Z1.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.collection.C0365a;
import androidx.compose.foundation.text.o;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends com.bumptech.glide.request.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public i f19291A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f19292B = true;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f19293C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f19294D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f19295s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l f19296t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Class f19297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f19298v;
    public a w;
    public Object x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f19299y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i f19300z;

    static {
    }

    public i(b bVar, l lVar, Class cls, Context context) {
        com.bumptech.glide.request.f fVar;
        this.f19296t = lVar;
        this.f19297u = cls;
        this.f19295s = context;
        androidx.collection.f fVar2 = lVar.f19305a.c.f19277f;
        a aVar = (a) fVar2.get(cls);
        if (aVar == null) {
            for (Map.Entry entry : (C0365a) fVar2.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    aVar = (a) entry.getValue();
                }
            }
        }
        this.w = aVar == null ? f.k : aVar;
        this.f19298v = bVar.c;
        Iterator it = lVar.f19312i.iterator();
        while (it.hasNext()) {
            t((com.bumptech.glide.request.e) it.next());
        }
        synchronized (lVar) {
            fVar = lVar.j;
        }
        b(fVar);
    }

    @Override // com.bumptech.glide.request.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return super.equals(iVar) && Objects.equals(this.f19297u, iVar.f19297u) && this.w.equals(iVar.w) && Objects.equals(this.x, iVar.x) && Objects.equals(this.f19299y, iVar.f19299y) && Objects.equals(this.f19300z, iVar.f19300z) && Objects.equals(this.f19291A, iVar.f19291A) && this.f19292B == iVar.f19292B && this.f19293C == iVar.f19293C;
    }

    @Override // com.bumptech.glide.request.a
    public final int hashCode() {
        return n.g(this.f19293C ? 1 : 0, n.g(this.f19292B ? 1 : 0, n.h(n.h(n.h(n.h(n.h(n.h(n.h(super.hashCode(), this.f19297u), this.w), this.x), this.f19299y), this.f19300z), this.f19291A), null)));
    }

    public final i t(com.bumptech.glide.request.e eVar) {
        if (this.f19581p) {
            return clone().t(eVar);
        }
        if (eVar != null) {
            if (this.f19299y == null) {
                this.f19299y = new ArrayList();
            }
            this.f19299y.add(eVar);
        }
        l();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final i b(com.bumptech.glide.request.a aVar) {
        p071f2.f.b(aVar);
        return (i) super.b(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final com.bumptech.glide.request.c v(Object obj, p028c2.e eVar, com.bumptech.glide.request.e eVar2, com.bumptech.glide.request.d dVar, a aVar, Priority priority, int i3, int i10, com.bumptech.glide.request.a aVar2, Executor executor) {
        com.bumptech.glide.request.d dVar2;
        com.bumptech.glide.request.d bVar;
        com.bumptech.glide.request.a aVar3;
        com.bumptech.glide.request.c gVar;
        Priority priority2;
        if (this.f19291A != null) {
            bVar = new com.bumptech.glide.request.b(obj, dVar);
            dVar2 = bVar;
        } else {
            dVar2 = null;
            bVar = dVar;
        }
        i iVar = this.f19300z;
        if (iVar == null) {
            Context context = this.f19295s;
            f fVar = this.f19298v;
            aVar3 = aVar2;
            gVar = new com.bumptech.glide.request.g(context, fVar, obj, this.x, this.f19297u, aVar3, i3, i10, priority, eVar, eVar2, this.f19299y, bVar, fVar.f19278g, aVar.f19251a, executor);
        } else {
            if (this.f19294D) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            a aVar4 = iVar.f19292B ? aVar : iVar.w;
            if (com.bumptech.glide.request.a.g(iVar.f19569a, 8)) {
                priority2 = this.f19300z.c;
            } else {
                int i11 = h.f19290b[priority.ordinal()];
                if (i11 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i11 == 2) {
                    priority2 = Priority.HIGH;
                } else {
                    if (i11 != 3 && i11 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.c);
                    }
                    priority2 = Priority.IMMEDIATE;
                }
            }
            Priority priority3 = priority2;
            i iVar2 = this.f19300z;
            int i12 = iVar2.f19575h;
            int i13 = iVar2.f19574g;
            if (n.j(i3, i10)) {
                i iVar3 = this.f19300z;
                if (!n.j(iVar3.f19575h, iVar3.f19574g)) {
                    i12 = aVar2.f19575h;
                    i13 = aVar2.f19574g;
                }
            }
            int i14 = i13;
            int i15 = i12;
            com.bumptech.glide.request.h hVar = new com.bumptech.glide.request.h(obj, bVar);
            Context context2 = this.f19295s;
            f fVar2 = this.f19298v;
            com.bumptech.glide.request.h hVar2 = hVar;
            com.bumptech.glide.request.g gVar2 = new com.bumptech.glide.request.g(context2, fVar2, obj, this.x, this.f19297u, aVar2, i3, i10, priority, eVar, eVar2, this.f19299y, hVar2, fVar2.f19278g, aVar.f19251a, executor);
            this.f19294D = true;
            i iVar4 = this.f19300z;
            com.bumptech.glide.request.c cVarV = iVar4.v(obj, eVar, eVar2, hVar2, aVar4, priority3, i15, i14, iVar4, executor);
            this.f19294D = false;
            hVar2.c = gVar2;
            hVar2.f19622d = cVarV;
            aVar3 = aVar2;
            gVar = hVar2;
        }
        if (dVar2 == null) {
            return gVar;
        }
        i iVar5 = this.f19291A;
        int i16 = iVar5.f19575h;
        int i17 = iVar5.f19574g;
        if (n.j(i3, i10)) {
            i iVar6 = this.f19291A;
            if (!n.j(iVar6.f19575h, iVar6.f19574g)) {
                i16 = aVar3.f19575h;
                i17 = aVar3.f19574g;
            }
        }
        int i18 = i17;
        i iVar7 = this.f19291A;
        com.bumptech.glide.request.b bVar2 = dVar2;
        com.bumptech.glide.request.c cVarV2 = iVar7.v(obj, eVar, eVar2, bVar2, iVar7.w, iVar7.c, i16, i18, iVar7, executor);
        bVar2.c = gVar;
        bVar2.f19586d = cVarV2;
        return bVar2;
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final i clone() {
        i iVar = (i) super.clone();
        iVar.w = iVar.w.clone();
        if (iVar.f19299y != null) {
            iVar.f19299y = new ArrayList(iVar.f19299y);
        }
        i iVar2 = iVar.f19300z;
        if (iVar2 != null) {
            iVar.f19300z = iVar2.clone();
        }
        i iVar3 = iVar.f19291A;
        if (iVar3 != null) {
            iVar.f19291A = iVar3.clone();
        }
        return iVar;
    }

    public final void x(ImageView imageView) {
        com.bumptech.glide.request.a aVarH;
        p028c2.e aVar;
        n.a();
        p071f2.f.b(imageView);
        if (!com.bumptech.glide.request.a.g(this.f19569a, 2048) && this.k && imageView.getScaleType() != null) {
            switch (h.f19289a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarH = clone().h(m.f19534d, new com.bumptech.glide.load.resource.bitmap.h());
                    break;
                case 2:
                    aVarH = clone().h(m.c, new com.bumptech.glide.load.resource.bitmap.i());
                    aVarH.f19582q = true;
                    break;
                case 3:
                case 4:
                case 5:
                    aVarH = clone().h(m.f19533b, new t());
                    aVarH.f19582q = true;
                    break;
                case 6:
                    aVarH = clone().h(m.c, new com.bumptech.glide.load.resource.bitmap.i());
                    aVarH.f19582q = true;
                    break;
                default:
                    aVarH = this;
                    break;
            }
        } else {
            aVarH = this;
        }
        this.f19298v.c.getClass();
        Class cls = this.f19297u;
        if (Bitmap.class.equals(cls)) {
            aVar = new p028c2.a(imageView, 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(o.n("Unhandled class: ", ", try .as*(Class).transcode(ResourceTranscoder)", cls));
            }
            aVar = new p028c2.a(imageView, 1);
        }
        y(aVar, null, aVarH, p071f2.f.f30295a);
    }

    public final void y(p028c2.e eVar, com.bumptech.glide.request.e eVar2, com.bumptech.glide.request.a aVar, Executor executor) {
        p071f2.f.b(eVar);
        if (!this.f19293C) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.c cVarV = v(new Object(), eVar, eVar2, null, this.w, aVar.c, aVar.f19575h, aVar.f19574g, aVar, executor);
        com.bumptech.glide.request.c request = eVar.getRequest();
        if (cVarV.f(request) && (aVar.f19573f || !request.isComplete())) {
            p071f2.f.c(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.begin();
            return;
        }
        this.f19296t.f(eVar);
        eVar.g(cVarV);
        l lVar = this.f19296t;
        synchronized (lVar) {
            lVar.f19309f.f6476a.add(eVar);
            p pVar = lVar.f19307d;
            ((Set) pVar.c).add(cVarV);
            if (pVar.f6472b) {
                cVarV.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) pVar.f6473d).add(cVarV);
            } else {
                cVarV.begin();
            }
        }
    }

    public final i z(Object obj) {
        if (this.f19581p) {
            return clone().z(obj);
        }
        this.x = obj;
        this.f19293C = true;
        l();
        return this;
    }
}
