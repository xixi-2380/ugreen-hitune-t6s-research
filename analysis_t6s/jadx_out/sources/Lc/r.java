package Lc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.y;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f3266f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j f3267b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f3268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f3269e;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f3266f = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(r.class), "functions", "getFunctions()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(r.class), TmpConstant.DEVICE_MODEL_PROPERTIES, "getProperties()Ljava/util/List;"))};
    }

    public r(kotlin.reflect.jvm.internal.impl.storage.k storageManager, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar, boolean z10) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f3267b = jVar;
        this.c = z10;
        ClassKind classKind = ClassKind.CLASS;
        this.f3268d = new kotlin.reflect.jvm.internal.impl.storage.i(storageManager, new q(this, 0));
        this.f3269e = new kotlin.reflect.jvm.internal.impl.storage.i(storageManager, new q(this, 1));
    }

    @Override // Lc.o, Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        y[] yVarArr = f3266f;
        return kotlin.collections.s.P0((List) ve.a.G(this.f3269e, yVarArr[1]), (List) ve.a.G(this.f3268d, yVarArr[0]));
    }

    @Override // Lc.o, Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        List list = (List) ve.a.G(this.f3269e, f3266f[1]);
        Vc.g gVar = new Vc.g();
        for (Object obj : list) {
            if (kotlin.jvm.internal.h.b(((J) obj).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    @Override // Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return null;
    }

    @Override // Lc.o, Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        List list = (List) ve.a.G(this.f3268d, f3266f[0]);
        Vc.g gVar = new Vc.g();
        for (Object obj : list) {
            if (kotlin.jvm.internal.h.b(((AbstractC2180m) ((L) obj)).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }
}
