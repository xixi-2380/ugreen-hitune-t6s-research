package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Map.Entry, p065ec.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10978b;
    public final /* synthetic */ x c;

    public w(x xVar) {
        this.c = xVar;
        Map.Entry entry = xVar.f10981d;
        kotlin.jvm.internal.h.d(entry);
        this.f10977a = entry.getKey();
        Map.Entry entry2 = xVar.f10981d;
        kotlin.jvm.internal.h.d(entry2);
        this.f10978b = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10977a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10978b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        x xVar = this.c;
        if (xVar.f10979a.a().f10952d != xVar.c) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f10978b;
        xVar.f10979a.put(this.f10977a, obj);
        this.f10978b = obj;
        return obj2;
    }
}
