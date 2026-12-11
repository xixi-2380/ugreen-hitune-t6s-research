package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends L {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34825d;

    public /* synthetic */ G(Object obj, int i3) {
        this.c = i3;
        this.f34825d = obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public boolean a() {
        switch (this.c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public boolean e() {
        switch (this.c) {
            case 1:
                return ((Map) this.f34825d).isEmpty();
            default:
                return super.e();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.L
    public final N g(K key) {
        switch (this.c) {
            case 0:
                kotlin.jvm.internal.h.g(key, "key");
                if (!((ArrayList) this.f34825d).contains(key)) {
                    return null;
                }
                InterfaceC1966g interfaceC1966gA = key.a();
                kotlin.jvm.internal.h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return U.j((kotlin.reflect.jvm.internal.impl.descriptors.Q) interfaceC1966gA);
            default:
                kotlin.jvm.internal.h.g(key, "key");
                return (N) ((Map) this.f34825d).get(key);
        }
    }
}
