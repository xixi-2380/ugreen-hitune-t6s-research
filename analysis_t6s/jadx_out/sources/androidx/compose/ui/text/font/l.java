package androidx.compose.ui.text.font;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0850a f12254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0851b f12255b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f12256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G1.b f12257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f12258f;

    public l(C0850a c0850a, C0851b c0851b) {
        B b10 = m.f12259a;
        o oVar = new o(m.f12260b);
        G1.b bVar = new G1.b(19);
        this.f12254a = c0850a;
        this.f12255b = c0851b;
        this.c = b10;
        this.f12256d = oVar;
        this.f12257e = bVar;
        this.f12258f = new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(A a2) {
                return ((C) this.this$0.a(new A(null, a2.f12241b, a2.c, a2.f12242d, a2.f12243e))).f12246a;
            }
        };
    }

    public final D a(final A a2) {
        final B b10 = this.c;
        Function1 function1 = new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final D invoke(Function1 function2) {
                o oVar = this.this$0.f12256d;
                A a10 = a2;
                oVar.getClass();
                k kVar = a10.f12240a;
                C cM = this.this$0.f12257e.m(a2);
                if (cM != null) {
                    return cM;
                }
                throw new IllegalStateException("Could not load font");
            }
        };
        synchronized (b10.f12244a) {
            D d10 = (D) b10.f12245b.a(a2);
            if (d10 != null) {
                if (((C) d10).f12247b) {
                    return d10;
                }
            }
            try {
                D d11 = (D) function1.invoke(new Function1() { // from class: androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((D) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(D d12) {
                        B b11 = b10;
                        com.facebook.imagepipeline.cache.m mVar = b11.f12244a;
                        A a10 = a2;
                        synchronized (mVar) {
                            try {
                                if (d12.a()) {
                                    b11.f12245b.b(a10, d12);
                                } else {
                                    b11.f12245b.c(a10);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
                synchronized (b10.f12244a) {
                    if (b10.f12245b.a(a2) == null && ((C) d11).f12247b) {
                        b10.f12245b.b(a2, d11);
                    }
                }
                return d11;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }

    public final D b(k kVar, s sVar, int i3, int i10) {
        C0851b c0851b = this.f12255b;
        c0851b.getClass();
        int i11 = c0851b.f12248a;
        s sVar2 = (i11 == 0 || i11 == Integer.MAX_VALUE) ? sVar : new s(p000a.a.p(sVar.f12268a + i11, 1, 1000));
        this.f12254a.getClass();
        return a(new A(kVar, sVar2, i3, i10, null));
    }
}
