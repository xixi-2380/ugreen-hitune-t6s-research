package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2007m extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2004j f34533b = C2004j.c;
    public boolean c;

    public final void c(GeneratedMessageLite.ExtendableMessage extendableMessage) {
        E e10;
        if (!this.c) {
            this.f34533b = this.f34533b.clone();
            this.c = true;
        }
        C2004j c2004j = this.f34533b;
        C2004j c2004j2 = extendableMessage.extensions;
        c2004j.getClass();
        int i3 = 0;
        while (true) {
            e10 = c2004j2.f34529a;
            if (i3 >= e10.f34493b.size()) {
                break;
            }
            c2004j.g((Map.Entry) e10.f34493b.get(i3));
            i3++;
        }
        Iterator it = e10.c().iterator();
        while (it.hasNext()) {
            c2004j.g((Map.Entry) it.next());
        }
    }
}
