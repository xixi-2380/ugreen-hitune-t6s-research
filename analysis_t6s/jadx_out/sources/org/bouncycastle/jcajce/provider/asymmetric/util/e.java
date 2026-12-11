package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p130jd.C1916k;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Od.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hashtable f36551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f36552b;

    public e() {
        Hashtable hashtable = new Hashtable();
        Vector vector = new Vector();
        this.f36551a = hashtable;
        this.f36552b = vector;
    }

    public final void a(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.f36551a = (Hashtable) object;
            this.f36552b = (Vector) objectInputStream.readObject();
        } else {
            C1916k c1916k = new C1916k((byte[]) object);
            while (true) {
                C1922q c1922q = (C1922q) c1916k.m();
                if (c1922q == null) {
                    return;
                } else {
                    setBagAttribute(c1922q, c1916k.m());
                }
            }
        }
    }

    public final void b(ObjectOutputStream objectOutputStream) throws IOException {
        if (this.f36552b.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        p082g1.a aVar = new p082g1.a(byteArrayOutputStream, 10);
        Enumeration enumerationElements = this.f36552b.elements();
        while (enumerationElements.hasMoreElements()) {
            C1922q c1922qV = C1922q.v(enumerationElements.nextElement());
            if (c1922qV == null) {
                throw new IOException("null object detected");
            }
            c1922qV.i(aVar, true);
            InterfaceC1912g interfaceC1912g = (InterfaceC1912g) this.f36551a.get(c1922qV);
            if (interfaceC1912g == null) {
                throw new IOException("null object detected");
            }
            interfaceC1912g.e().i(aVar, true);
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }

    @Override // Od.b
    public final InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return (InterfaceC1912g) this.f36551a.get(c1922q);
    }

    @Override // Od.b
    public final Enumeration getBagAttributeKeys() {
        return this.f36552b.elements();
    }

    @Override // Od.b
    public final void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        if (this.f36551a.containsKey(c1922q)) {
            this.f36551a.put(c1922q, interfaceC1912g);
        } else {
            this.f36551a.put(c1922q, interfaceC1912g);
            this.f36552b.addElement(c1922q);
        }
    }
}
