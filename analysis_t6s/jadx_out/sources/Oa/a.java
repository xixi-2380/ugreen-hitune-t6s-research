package Oa;

import java.util.ArrayList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3917b;

    public a(Object obj, e loadingState) {
        h.g(loadingState, "loadingState");
        this.f3916a = obj;
        this.f3917b = loadingState;
    }

    public static a a(a aVar, ArrayList arrayList, e loadingState, int i3) {
        Object obj = arrayList;
        if ((i3 & 1) != 0) {
            obj = aVar.f3916a;
        }
        if ((i3 & 2) != 0) {
            loadingState = aVar.f3917b;
        }
        h.g(loadingState, "loadingState");
        return new a(obj, loadingState);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f3916a, aVar.f3916a) && h.b(this.f3917b, aVar.f3917b);
    }

    public final int hashCode() {
        Object obj = this.f3916a;
        return this.f3917b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "AsyncState(value=" + this.f3916a + ", loadingState=" + this.f3917b + ')';
    }

    public /* synthetic */ a(Object obj) {
        this(obj, b.f3918a);
    }
}
