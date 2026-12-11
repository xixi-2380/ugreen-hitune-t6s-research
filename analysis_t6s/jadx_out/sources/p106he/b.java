package p106he;

import Bd.g;
import Id.AbstractC0230b;
import Zd.e;
import Zd.h;
import Zd.j;
import Zd.n;
import java.io.IOException;
import java.util.HashMap;
import org.bouncycastle.pqc.crypto.lms.c;
import org.bouncycastle.pqc.crypto.lms.i;
import org.bouncycastle.pqc.crypto.xmss.l;
import org.bouncycastle.pqc.crypto.xmss.o;
import org.bouncycastle.pqc.crypto.xmss.p;
import org.bouncycastle.util.d;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1922q;
import p130jd.r;
import p167n.B;
import p215qd.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f30844a;

    static {
        HashMap map = new HashMap();
        f30844a = map;
        map.put(e.f6858h, new a(3));
        map.put(e.f6859i, new a(3));
        map.put(e.f6854d, new a(4));
        map.put(e.f6855e, new a(2));
        map.put(e.f6856f, new a(5));
        map.put(e.f6857g, new a(6));
        map.put(a.f37483a, new a(5));
        map.put(a.f37484b, new a(6));
        map.put(ud.b.f37865F1, new a(0));
        map.put(e.c, new a(1));
    }

    public static AbstractC0230b a(g gVar) throws Throwable {
        AbstractC0230b abstractC0230bA;
        int i3;
        Bd.a aVar = gVar.f500a;
        a aVar2 = (a) f30844a.get(aVar.f490a);
        if (aVar2 == null) {
            throw new IOException("algorithm identifier in public key not recognised: " + aVar.f490a);
        }
        switch (aVar2.f30843a) {
            case 0:
                byte[] bArrG = r.s(gVar.i()).f33694a;
                if (d.a(0, bArrG) != 1) {
                    if (bArrG.length == 64) {
                        bArrG = d.g(4, bArrG.length, bArrG);
                    }
                    abstractC0230bA = c.a(bArrG);
                } else {
                    abstractC0230bA = i.a(d.g(4, bArrG.length, bArrG));
                }
                break;
            case 1:
                Zd.b bVarH = Zd.b.h(gVar.i());
                return new p025be.c(bVarH.f6841a, bVarH.f6842b, bVarH.c, c.c(bVarH.f6843d.f490a));
            case 2:
                return new p038ce.b(gVar.f501b.t());
            case 3:
                int iIntValue = ((Integer) c.f30852i.get(gVar.f500a.f490a)).intValue();
                byte[] bArrV = gVar.f501b.v();
                p053de.b bVar = new p053de.b(false);
                int length = bArrV.length;
                if (iIntValue == 5) {
                    i3 = 14880;
                } else {
                    if (iIntValue != 6) {
                        throw new IllegalArgumentException(B.b(iIntValue, "unknown security category: "));
                    }
                    i3 = 38432;
                }
                if (length != i3) {
                    throw new IllegalArgumentException("invalid key size for security category");
                }
                bVar.f30141b = iIntValue;
                bVar.c = d.b(bArrV);
                return bVar;
            case 4:
                return new p091ge.b(c.f(h.h(gVar.f500a.f491b)), gVar.f501b.t());
            case 5:
                Zd.i iVarH = Zd.i.h(gVar.f500a.f491b);
                if (iVarH != null) {
                    C1922q c1922q = iVarH.c.f490a;
                    AbstractC1924t abstractC1924tI = gVar.i();
                    n nVar = abstractC1924tI != null ? new n(AbstractC1927w.u(abstractC1924tI)) : null;
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(new p(iVarH.f6875b, c.b(c1922q)));
                    iVar.c = com.bumptech.glide.d.n(d.b(nVar.f6895a));
                    iVar.f34682b = com.bumptech.glide.d.n(d.b(nVar.f6896b));
                    return new org.bouncycastle.pqc.crypto.xmss.r(iVar);
                }
                byte[] bArr = r.s(gVar.i()).f33694a;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar2 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i((p) p.f36667i.get(Integer.valueOf(d.a(0, bArr))));
                iVar2.f34683d = com.bumptech.glide.d.n(bArr);
                abstractC0230bA = new org.bouncycastle.pqc.crypto.xmss.r(iVar2);
                break;
            default:
                j jVarH = j.h(gVar.f500a.f491b);
                if (jVarH != null) {
                    C1922q c1922q2 = jVarH.f6878d.f490a;
                    AbstractC1924t abstractC1924tI2 = gVar.i();
                    n nVar2 = abstractC1924tI2 != null ? new n(AbstractC1927w.u(abstractC1924tI2)) : null;
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar3 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(new l(jVarH.f6877b, jVarH.c, c.b(c1922q2)));
                    iVar3.c = com.bumptech.glide.d.n(d.b(nVar2.f6895a));
                    iVar3.f34682b = com.bumptech.glide.d.n(d.b(nVar2.f6896b));
                    return new o(iVar3);
                }
                byte[] bArr2 = r.s(gVar.i()).f33694a;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar4 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i((l) l.f36647e.get(Integer.valueOf(d.a(0, bArr2))));
                iVar4.f34683d = com.bumptech.glide.d.n(bArr2);
                abstractC0230bA = new o(iVar4);
                break;
        }
        return abstractC0230bA;
    }
}
