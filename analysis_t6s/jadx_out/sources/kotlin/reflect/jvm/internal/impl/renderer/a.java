package kotlin.reflect.jvm.internal.impl.renderer;

import androidx.compose.foundation.text.o;
import java.util.ArrayList;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34550b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f34551d = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34552a;

    public /* synthetic */ a(int i3) {
        this.f34552a = i3;
    }

    public static String b(InterfaceC1966g interfaceC1966g) {
        String strU;
        kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1966g.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        String strT = p078fc.b.T(name);
        if (!(interfaceC1966g instanceof Q)) {
            InterfaceC1969j interfaceC1969jG = interfaceC1966g.g();
            kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
            if (interfaceC1969jG instanceof InterfaceC1964e) {
                strU = b((InterfaceC1966g) interfaceC1969jG);
            } else if (interfaceC1969jG instanceof C) {
                kotlin.reflect.jvm.internal.impl.name.e eVarI = ((B) ((C) interfaceC1969jG)).f37178f.i();
                kotlin.jvm.internal.h.f(eVarI, "toUnsafe(...)");
                strU = p078fc.b.U(eVarI.e());
            } else {
                strU = null;
            }
            if (strU != null && !strU.equals("")) {
                return o.g('.', strU, strT);
            }
        }
        return strT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.g, kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r2v8, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    @Override // kotlin.reflect.jvm.internal.impl.renderer.b
    public final String a(InterfaceC1966g interfaceC1966g, i iVar) {
        switch (this.f34552a) {
            case 0:
                if (interfaceC1966g instanceof Q) {
                    kotlin.reflect.jvm.internal.impl.name.h name = ((Q) interfaceC1966g).getName();
                    kotlin.jvm.internal.h.f(name, "getName(...)");
                    return iVar.N(name, false);
                }
                kotlin.reflect.jvm.internal.impl.name.e eVarG = Gc.e.g(interfaceC1966g);
                kotlin.jvm.internal.h.f(eVarG, "getFqName(...)");
                return iVar.o(p078fc.b.U(eVarG.e()));
            case 1:
                if (interfaceC1966g instanceof Q) {
                    kotlin.reflect.jvm.internal.impl.name.h name2 = ((Q) interfaceC1966g).getName();
                    kotlin.jvm.internal.h.f(name2, "getName(...)");
                    return iVar.N(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(interfaceC1966g.getName());
                    interfaceC1966g = interfaceC1966g.g();
                } while (interfaceC1966g instanceof InterfaceC1964e);
                return p078fc.b.U(s.t0(arrayList));
            default:
                return b(interfaceC1966g);
        }
    }
}
