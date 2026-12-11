package kotlin.reflect.jvm.internal.impl.protobuf;

import androidx.collection.C0365a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2008n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f34534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map.Entry f34535b;

    public C2008n(GeneratedMessageLite.ExtendableMessage extendableMessage) {
        Iterator it = ((C0365a) extendableMessage.extensions.f34529a.entrySet()).iterator();
        this.f34534a = it;
        if (it.hasNext()) {
            this.f34535b = (Map.Entry) it.next();
        }
    }

    public final void a(int i3, C2000f c2000f) {
        while (true) {
            Map.Entry entry = this.f34535b;
            if (entry == null || ((o) entry.getKey()).f34537b >= i3) {
                return;
            }
            o oVar = (o) this.f34535b.getKey();
            Object value = this.f34535b.getValue();
            C2004j c2004j = C2004j.c;
            WireFormat$FieldType wireFormat$FieldType = oVar.c;
            int i10 = oVar.f34537b;
            if (oVar.f34538d) {
                List list = (List) value;
                if (oVar.f34539e) {
                    c2000f.v(i10, 2);
                    Iterator it = list.iterator();
                    int iC = 0;
                    while (it.hasNext()) {
                        iC += C2004j.c(wireFormat$FieldType, it.next());
                    }
                    c2000f.t(iC);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C2004j.k(c2000f, wireFormat$FieldType, it2.next());
                    }
                } else {
                    for (Object obj : list) {
                        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
                            c2000f.v(i10, 3);
                            ((y) obj).writeTo(c2000f);
                            c2000f.v(i10, 4);
                        } else {
                            c2000f.v(i10, wireFormat$FieldType.getWireType());
                            C2004j.k(c2000f, wireFormat$FieldType, obj);
                        }
                    }
                }
            } else if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
                c2000f.v(i10, 3);
                ((y) value).writeTo(c2000f);
                c2000f.v(i10, 4);
            } else {
                c2000f.v(i10, wireFormat$FieldType.getWireType());
                C2004j.k(c2000f, wireFormat$FieldType, value);
            }
            Iterator it3 = this.f34534a;
            if (it3.hasNext()) {
                this.f34535b = (Map.Entry) it3.next();
            } else {
                this.f34535b = null;
            }
        }
    }
}
