package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2002h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f34525b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f34526a;

    static {
        new C2002h(0);
    }

    public C2002h() {
        this.f34526a = new HashMap();
    }

    public final void a(p pVar) {
        this.f34526a.put(new C2001g(pVar.f34540a, pVar.f34542d.f34537b), pVar);
    }

    public C2002h(int i3) {
        this.f34526a = Collections.EMPTY_MAP;
    }
}
