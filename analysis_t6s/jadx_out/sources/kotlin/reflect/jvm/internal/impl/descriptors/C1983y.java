package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1983y extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34134b;

    public C1983y(ArrayList arrayList) {
        this.f34133a = arrayList;
        Map mapS = kotlin.collections.E.S(arrayList);
        if (mapS.size() != arrayList.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f34134b = mapS;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.S
    public final boolean a(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return this.f34134b.containsKey(hVar);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f34133a + ')';
    }
}
