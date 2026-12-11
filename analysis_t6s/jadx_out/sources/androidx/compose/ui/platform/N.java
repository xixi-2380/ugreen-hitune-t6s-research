package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.H f11851a = new androidx.compose.runtime.H(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1
        @Override // p051dc.a
        public final Configuration invoke() {
            N.b("LocalConfiguration");
            throw null;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f11852b = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1
        @Override // p051dc.a
        public final Context invoke() {
            N.b("LocalContext");
            throw null;
        }
    });
    public static final androidx.compose.runtime.R0 c = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1
        @Override // p051dc.a
        public final O.a invoke() {
            N.b("LocalImageVectorCache");
            throw null;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f11853d = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalLifecycleOwner$1
        @Override // p051dc.a
        public final androidx.p011lifecycle.C invoke() {
            N.b("LocalLifecycleOwner");
            throw null;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f11854e = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1
        @Override // p051dc.a
        public final androidx.p012savedstate.h invoke() {
            N.b("LocalSavedStateRegistryOwner");
            throw null;
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f11855f = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1
        @Override // p051dc.a
        public final View invoke() {
            N.b("LocalView");
            throw null;
        }
    });

    /* JADX WARN: Type inference failed for: r4v15, types: [androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3, kotlin.jvm.internal.Lambda] */
    public static final void a(final r rVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        InterfaceC0662b0 interfaceC0662b0;
        boolean z10;
        final boolean z11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1396852028);
        final Context context = rVar.getContext();
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.J(new Configuration(context.getResources().getConfiguration()), androidx.compose.runtime.T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final InterfaceC0662b0 interfaceC0662b1 = (InterfaceC0662b0) objJ;
        c0691n.U(-230243351);
        boolean zF = c0691n.f(interfaceC0662b1);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == t3) {
            objJ2 = new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Configuration) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Configuration configuration) {
                    InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                    Configuration configuration2 = new Configuration(configuration);
                    androidx.compose.runtime.H h10 = N.f11851a;
                    interfaceC0662b2.setValue(configuration2);
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        rVar.setConfigurationChangeObserver((Function1) objJ2);
        c0691n.U(-492369756);
        Object objJ3 = c0691n.J();
        if (objJ3 == t3) {
            objJ3 = new U();
            c0691n.d0(objJ3);
        }
        c0691n.q(false);
        final U u3 = (U) objJ3;
        C0820n viewTreeOwners = rVar.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        androidx.p012savedstate.h hVar = viewTreeOwners.f11978b;
        c0691n.U(-492369756);
        Object objJ4 = c0691n.J();
        if (objJ4 == t3) {
            Object parent = rVar.getParent();
            kotlin.jvm.internal.h.e(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            LinkedHashMap linkedHashMap = null;
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            final String str = androidx.compose.runtime.saveable.g.class.getSimpleName() + ':' + strValueOf;
            final androidx.p012savedstate.f savedStateRegistry = hVar.getSavedStateRegistry();
            Bundle bundleA = savedStateRegistry.a(str);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str2 : bundleA.keySet()) {
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                    kotlin.jvm.internal.h.e(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                    linkedHashMap.put(str2, parcelableArrayList);
                    interfaceC0662b1 = interfaceC0662b1;
                }
            }
            interfaceC0662b0 = interfaceC0662b1;
            DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 = new Function1() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(F.c(obj));
                }
            };
            androidx.compose.runtime.R0 r3 = androidx.compose.runtime.saveable.i.f10892a;
            final androidx.compose.runtime.saveable.h hVar2 = new androidx.compose.runtime.saveable.h(linkedHashMap, disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1);
            try {
                savedStateRegistry.c(str, new androidx.p012savedstate.e() { // from class: androidx.compose.ui.platform.h0
                    @Override // androidx.p012savedstate.e
                    public final Bundle saveState() {
                        Map mapA = hVar2.a();
                        Bundle bundle = new Bundle();
                        for (Map.Entry entry : ((LinkedHashMap) mapA).entrySet()) {
                            String str3 = (String) entry.getKey();
                            List list = (List) entry.getValue();
                            bundle.putParcelableArrayList(str3, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                        }
                        return bundle;
                    }
                });
                z11 = true;
            } catch (IllegalArgumentException unused) {
                z11 = false;
            }
            C0807g0 c0807g0 = new C0807g0(hVar2, new p051dc.a() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m336invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m336invoke() {
                    if (z11) {
                        androidx.p012savedstate.f fVar = savedStateRegistry;
                        String key = str;
                        fVar.getClass();
                        kotlin.jvm.internal.h.g(key, "key");
                        fVar.f13658a.d(key);
                    }
                }
            });
            c0691n.d0(c0807g0);
            objJ4 = c0807g0;
            z10 = false;
        } else {
            interfaceC0662b0 = interfaceC0662b1;
            z10 = false;
        }
        c0691n.q(z10);
        final C0807g0 c0807g1 = (C0807g0) objJ4;
        C0663c.d(kotlin.m.f33901a, new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                return new androidx.activity.compose.c(c0807g1, 9);
            }
        }, c0691n);
        Configuration configuration = (Configuration) interfaceC0662b0.getValue();
        Object objJ5 = androidx.appcompat.widget.d1.j(c0691n, -485908294, -492369756);
        if (objJ5 == t3) {
            objJ5 = new O.a();
            c0691n.d0(objJ5);
        }
        c0691n.q(false);
        O.a aVar = (O.a) objJ5;
        c0691n.U(-492369756);
        Object objJ6 = c0691n.J();
        Object obj = objJ6;
        if (objJ6 == t3) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            c0691n.d0(configuration2);
            obj = configuration2;
        }
        c0691n.q(false);
        Configuration configuration3 = (Configuration) obj;
        c0691n.U(-492369756);
        Object objJ7 = c0691n.J();
        if (objJ7 == t3) {
            objJ7 = new M(configuration3, aVar);
            c0691n.d0(objJ7);
        }
        c0691n.q(false);
        final M m2 = (M) objJ7;
        C0663c.d(aVar, new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                context.getApplicationContext().registerComponentCallbacks(m2);
                return new androidx.compose.animation.core.E(7, context, m2);
            }
        }, c0691n);
        c0691n.q(false);
        C0663c.b(new C0698q0[]{f11851a.b((Configuration) interfaceC0662b0.getValue()), f11852b.b(context), f11853d.b(viewTreeOwners.f11977a), f11854e.b(hVar), androidx.compose.runtime.saveable.i.f10892a.b(c0807g1), f11855f.b(rVar.getView()), c.b(aVar)}, androidx.compose.runtime.internal.b.b(c0691n, 1471621628, new Function2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                if ((i10 & 11) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                AbstractC0801d0.a(rVar, u3, function2, interfaceC0683j2, 72);
            }
        }), c0691n, 56);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    N.a(rVar, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
