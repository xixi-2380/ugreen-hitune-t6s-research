package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1998d implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f34511a = new w(new byte[0]);

    public static AbstractC1998d a(Iterator it, int i3) {
        if (i3 == 1) {
            return (AbstractC1998d) it.next();
        }
        int i10 = i3 >>> 1;
        return a(it, i10).b(a(it, i3 - i10));
    }

    public static C1997c i() {
        return new C1997c();
    }

    public final AbstractC1998d b(AbstractC1998d abstractC1998d) {
        int size = size();
        int size2 = abstractC1998d.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append(MqttTopic.SINGLE_LEVEL_WILDCARD);
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = D.f34485h;
        D d10 = this instanceof D ? (D) this : null;
        if (abstractC1998d.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC1998d;
        }
        int size3 = abstractC1998d.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC1998d.size();
            byte[] bArr = new byte[size4 + size5];
            d(bArr, 0, 0, size4);
            abstractC1998d.d(bArr, 0, size4, size5);
            return new w(bArr);
        }
        if (d10 != null) {
            AbstractC1998d abstractC1998d2 = d10.f34487d;
            if (abstractC1998d.size() + abstractC1998d2.size() < 128) {
                int size6 = abstractC1998d2.size();
                int size7 = abstractC1998d.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC1998d2.d(bArr2, 0, 0, size6);
                abstractC1998d.d(bArr2, 0, size6, size7);
                return new D(d10.c, new w(bArr2));
            }
        }
        if (d10 != null) {
            AbstractC1998d abstractC1998d3 = d10.f34487d;
            AbstractC1998d abstractC1998d4 = d10.c;
            if (abstractC1998d4.f() > abstractC1998d3.f() && d10.f34489f > abstractC1998d.f()) {
                return new D(abstractC1998d4, new D(abstractC1998d3, abstractC1998d));
            }
        }
        if (size3 >= D.f34485h[Math.max(f(), abstractC1998d.f()) + 1]) {
            return new D(this, abstractC1998d);
        }
        com.ugreen.unisdk.h6magic.utlis.g gVar = new com.ugreen.unisdk.h6magic.utlis.g(13);
        gVar.c(this);
        gVar.c(abstractC1998d);
        Stack stack = (Stack) gVar.f29948b;
        AbstractC1998d d11 = (AbstractC1998d) stack.pop();
        while (!stack.isEmpty()) {
            d11 = new D((AbstractC1998d) stack.pop(), d11);
        }
        return d11;
    }

    public final void d(byte[] bArr, int i3, int i10, int i11) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(D0.c.i(30, i3, "Source offset < 0: "));
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(D0.c.i(30, i10, "Target offset < 0: "));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(D0.c.i(23, i11, "Length < 0: "));
        }
        int i12 = i3 + i11;
        if (i12 > size()) {
            throw new IndexOutOfBoundsException(D0.c.i(34, i12, "Source end offset < 0: "));
        }
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            throw new IndexOutOfBoundsException(D0.c.i(34, i13, "Target end offset < 0: "));
        }
        if (i11 > 0) {
            e(bArr, i3, i10, i11);
        }
    }

    public abstract void e(byte[] bArr, int i3, int i10, int i11);

    public abstract int f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract int j(int i3, int i10, int i11);

    public abstract int k(int i3, int i10, int i11);

    public abstract int n();

    public abstract String o();

    public final String p() {
        try {
            return o();
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public abstract void q(OutputStream outputStream, int i3, int i10);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
