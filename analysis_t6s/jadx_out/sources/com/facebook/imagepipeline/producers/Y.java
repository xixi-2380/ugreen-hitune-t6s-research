package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.util.TriState;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Y extends AbstractC1095t {
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p072f3.b f20129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f20130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f20132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z f20133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z10, InterfaceC1088l interfaceC1088l, V v3, boolean z11, p072f3.b bVar) {
        super(interfaceC1088l);
        this.f20133h = z10;
        this.f20131f = false;
        this.f20130e = v3;
        C1081e c1081e = (C1081e) v3;
        Boolean resizingAllowedOverride = c1081e.f20151a.getResizingAllowedOverride();
        this.c = resizingAllowedOverride != null ? resizingAllowedOverride.booleanValue() : z11;
        this.f20129d = bVar;
        this.f20132g = new F(z10.f20134a, new X(this));
        c1081e.a(new R2.c(this, 3, interfaceC1088l, false));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        boolean z10;
        TriState triStateValueOf;
        boolean zContains;
        Z2.g gVarA = (Z2.g) obj;
        if (this.f20131f) {
            return;
        }
        boolean zA = AbstractC1079c.a(i3);
        InterfaceC1088l interfaceC1088l = this.f20198b;
        if (gVarA == null) {
            if (zA) {
                ((AbstractC1079c) interfaceC1088l).g(1, null);
                return;
            }
            return;
        }
        gVarA.C();
        Q2.c cVar = gVarA.f6488b;
        C1081e c1081e = (C1081e) this.f20130e;
        com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
        com.facebook.imagepipeline.request.b bVar2 = c1081e.f20151a;
        p072f3.a aVarCreateImageTranscoder = this.f20129d.createImageTranscoder(cVar, this.c);
        aVarCreateImageTranscoder.getClass();
        gVarA.C();
        if (gVarA.f6488b == Q2.c.c) {
            triStateValueOf = TriState.UNSET;
        } else {
            gVarA.C();
            if (aVarCreateImageTranscoder.c(gVarA.f6488b)) {
                T2.e rotationOptions = bVar.getRotationOptions();
                rotationOptions.getClass();
                if (p072f3.c.b(rotationOptions, gVarA) != 0) {
                    z10 = true;
                } else {
                    if (rotationOptions.f4817a != -2) {
                        ImmutableList immutableList = p072f3.c.f30310a;
                        gVarA.C();
                        zContains = immutableList.contains(Integer.valueOf(gVarA.f6489d));
                    } else {
                        gVarA.f6489d = 0;
                        zContains = false;
                    }
                    if (zContains) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                triStateValueOf = TriState.valueOf(z10 || aVarCreateImageTranscoder.b(gVarA, bVar.getRotationOptions(), bVar.getResizeOptions()));
            } else {
                triStateValueOf = TriState.NO;
            }
        }
        if (zA || triStateValueOf != TriState.UNSET) {
            if (triStateValueOf == TriState.YES) {
                F f10 = this.f20132g;
                if (f10.e(gVarA, i3)) {
                    if (zA || c1081e.f()) {
                        f10.c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (cVar == Q2.b.f4175a || cVar == Q2.b.k) {
                bVar2.getRotationOptions().getClass();
                gVarA.C();
                if (gVarA.c != 0) {
                    gVarA.C();
                    if (gVarA.c != -1 && (gVarA = Z2.g.a(gVarA)) != null) {
                        gVarA.c = 0;
                    }
                }
            } else {
                T2.e rotationOptions2 = bVar2.getRotationOptions();
                boolean zA2 = rotationOptions2.a();
                int i10 = rotationOptions2.f4817a;
                if (!zA2) {
                    if (i10 != -2) {
                        if (rotationOptions2.a()) {
                            throw new IllegalStateException("Rotation is set to use EXIF");
                        }
                        gVarA = Z2.g.a(gVarA);
                        if (gVarA != null) {
                            gVarA.c = i10;
                        }
                    }
                }
            }
            ((AbstractC1079c) interfaceC1088l).g(i3, gVarA);
        }
    }

    public final ImmutableMap m(Z2.g gVar, T2.d dVar, A3.e eVar, String str) {
        String str2;
        long j;
        V v3 = this.f20130e;
        if (!((C1081e) v3).c.e(v3, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        gVar.C();
        sb2.append(gVar.f6490e);
        sb2.append("x");
        gVar.C();
        sb2.append(gVar.f6491f);
        String string = sb2.toString();
        if (dVar != null) {
            str2 = dVar.f4814a + "x" + dVar.f4815b;
        } else {
            str2 = "Unspecified";
        }
        HashMap map = new HashMap();
        gVar.C();
        map.put("Image format", String.valueOf(gVar.f6488b));
        map.put("Original size", string);
        map.put("Requested size", str2);
        F f10 = this.f20132g;
        synchronized (f10) {
            j = f10.f20090i - f10.f20089h;
        }
        map.put("queueTime", String.valueOf(j));
        map.put("Transcoder id", str);
        map.put("Transcoding result", String.valueOf(eVar));
        return ImmutableMap.copyOf((Map) map);
    }
}
