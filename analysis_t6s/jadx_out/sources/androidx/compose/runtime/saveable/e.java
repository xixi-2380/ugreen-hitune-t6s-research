package androidx.compose.runtime.saveable;

import androidx.compose.animation.C0372c;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.G;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X1.b f10887d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f10889b = new LinkedHashMap();
    public g c;

    static {
        SaveableStateHolderImpl$Companion$Saver$1 saveableStateHolderImpl$Companion$Saver$1 = new Function2() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final Map<Object, Map<String, List<Object>>> invoke(l lVar, e eVar) {
                LinkedHashMap linkedHashMapU = E.U(eVar.f10888a);
                for (d dVar : eVar.f10889b.values()) {
                    Object obj = dVar.f10885a;
                    if (dVar.f10886b) {
                        Map mapA = dVar.c.a();
                        if (mapA.isEmpty()) {
                            linkedHashMapU.remove(obj);
                        } else {
                            linkedHashMapU.put(obj, mapA);
                        }
                    }
                }
                if (linkedHashMapU.isEmpty()) {
                    return null;
                }
                return linkedHashMapU;
            }
        };
        SaveableStateHolderImpl$Companion$Saver$2 saveableStateHolderImpl$Companion$Saver$2 = new Function1() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public final e invoke(Map<Object, Map<String, List<Object>>> map) {
                return new e(map);
            }
        };
        X1.b bVar = k.f10893a;
        f10887d = new X1.b(15, saveableStateHolderImpl$Companion$Saver$1, saveableStateHolderImpl$Companion$Saver$2);
    }

    public e(Map map) {
        this.f10888a = map;
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void a(Object obj) {
        d dVar = (d) this.f10889b.get(obj);
        if (dVar != null) {
            dVar.f10886b = false;
        } else {
            this.f10888a.remove(obj);
        }
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void b(final Object obj, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) throws Throwable {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1198538093);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(obj) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(this) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.W(obj);
            Object objJ = c0691n.J();
            T t3 = C0681i.f10754a;
            if (objJ == t3) {
                g gVar = this.c;
                if (!(gVar != null ? gVar.c(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objJ = new d(this, obj);
                c0691n.d0(objJ);
            }
            final d dVar = (d) objJ;
            C0663c.a(i.f10892a.b(dVar.c), function2, c0691n, (i10 & 112) | 8);
            boolean zH = c0691n.h(this) | c0691n.h(obj) | c0691n.h(dVar);
            Object objJ2 = c0691n.J();
            if (zH || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        boolean zContainsKey = this.this$0.f10889b.containsKey(obj);
                        Object obj2 = obj;
                        if (zContainsKey) {
                            throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                        }
                        this.this$0.f10888a.remove(obj2);
                        this.this$0.f10889b.put(obj, dVar);
                        return new C0372c(this.this$0, obj, dVar);
                    }
                };
                c0691n.d0(objJ2);
            }
            C0663c.d(m.f33901a, (Function1) objJ2, c0691n);
            c0691n.t();
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws Throwable {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                    this.$tmp0_rcvr.b(obj, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
