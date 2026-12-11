package org.bouncycastle.crypto.util;

import Id.AbstractC0230b;
import Id.B;
import Id.C;
import Id.D;
import Id.F;
import Id.q;
import Id.s;
import java.io.IOException;
import java.util.HashSet;
import p130jd.AbstractC1928x;
import p130jd.W;
import p130jd.Y;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    static {
        HashSet hashSet = new HashSet(5);
        hashSet.add(p178nd.a.f36188g);
        hashSet.add(p178nd.a.f36189h);
        hashSet.add(p178nd.a.f36190i);
        hashSet.add(p178nd.a.j);
        hashSet.add(p178nd.a.k);
    }

    public static ud.c a(AbstractC0230b abstractC0230b, AbstractC1928x abstractC1928x) throws IOException {
        if (abstractC0230b instanceof B) {
            C c = (C) abstractC0230b;
            return new ud.c(new Bd.a(ud.b.f37866t1, W.f33651a), new ud.d(c.f2777b, c.f2778f, c.c, c.f2779g, c.f2780h, c.f2781i, c.j, c.k), abstractC1928x, null);
        }
        if (abstractC0230b instanceof F) {
            F f10 = (F) abstractC0230b;
            return new ud.c(new Bd.a(p188od.a.f36406b), new Y(org.bouncycastle.util.d.b(f10.f2784b)), abstractC1928x, org.bouncycastle.util.d.b(f10.a().f2785b));
        }
        if (abstractC0230b instanceof D) {
            D d10 = (D) abstractC0230b;
            return new ud.c(new Bd.a(p188od.a.f36405a), new Y(org.bouncycastle.util.d.b(d10.f2782b)), abstractC1928x, org.bouncycastle.util.d.b(d10.a().f2783b));
        }
        if (abstractC0230b instanceof s) {
            s sVar = (s) abstractC0230b;
            return new ud.c(new Bd.a(p188od.a.f36407d), new Y(org.bouncycastle.util.d.b(sVar.f2820b)), abstractC1928x, org.bouncycastle.util.d.b(sVar.a().f2821b));
        }
        if (!(abstractC0230b instanceof q)) {
            throw new IOException("key parameters not recognized");
        }
        q qVar = (q) abstractC0230b;
        return new ud.c(new Bd.a(p188od.a.c), new Y(org.bouncycastle.util.d.b(qVar.f2818b)), abstractC1928x, org.bouncycastle.util.d.b(qVar.a().f2819b));
    }
}
