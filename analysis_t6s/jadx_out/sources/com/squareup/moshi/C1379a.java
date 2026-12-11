package com.squareup.moshi;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.squareup.moshi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1379a extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C7.d f25974d = new C7.d(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C7.d f25975e = new C7.d(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25976a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f25977b;
    public final Object c;

    public C1379a(z zVar, Type type, Type type2) {
        Set set = B7.e.f345a;
        this.f25977b = zVar.b(type, set, null);
        this.c = zVar.b(type2, set, null);
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        switch (this.f25976a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                nVar.a();
                while (nVar.m()) {
                    arrayList.add(this.f25977b.a(nVar));
                }
                nVar.d();
                Object objNewInstance = Array.newInstance((Class<?>) this.c, arrayList.size());
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Array.set(objNewInstance, i3, arrayList.get(i3));
                }
                return objNewInstance;
            default:
                LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap();
                nVar.c();
                while (nVar.m()) {
                    o oVar = (o) nVar;
                    if (oVar.m()) {
                        oVar.f26005l = oVar.j0();
                        oVar.f26004i = 11;
                    }
                    Object objA = this.f25977b.a(nVar);
                    Object objA2 = ((k) this.c).a(nVar);
                    Object objPut = linkedHashTreeMap.put(objA, objA2);
                    if (objPut != null) {
                        throw new JsonDataException("Map key '" + objA + "' has multiple values at path " + nVar.getPath() + ": " + objPut + " and " + objA2);
                    }
                }
                nVar.l();
                return linkedHashTreeMap;
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) throws IOException {
        switch (this.f25976a) {
            case 0:
                rVar.a();
                int length = Array.getLength(obj);
                for (int i3 = 0; i3 < length; i3++) {
                    this.f25977b.f(rVar, Array.get(obj, i3));
                }
                ((q) rVar).B(1, 2, ']');
                return;
            default:
                rVar.c();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    if (entry.getKey() == null) {
                        throw new JsonDataException("Map key is null at " + rVar.getPath());
                    }
                    int iN = rVar.n();
                    if (iN != 5 && iN != 3) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    rVar.f26013g = true;
                    this.f25977b.f(rVar, entry.getKey());
                    ((k) this.c).f(rVar, entry.getValue());
                }
                rVar.d();
                return;
        }
    }

    public final String toString() {
        switch (this.f25976a) {
            case 0:
                return this.f25977b + ".array()";
            default:
                return "JsonAdapter(" + this.f25977b + "=" + ((k) this.c) + ")";
        }
    }

    public C1379a(Class cls, k kVar) {
        this.c = cls;
        this.f25977b = kVar;
    }
}
