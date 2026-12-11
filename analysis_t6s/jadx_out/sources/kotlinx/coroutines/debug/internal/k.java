package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35146a;

    public k(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.f35146a = obj != null ? obj.hashCode() : 0;
    }
}
