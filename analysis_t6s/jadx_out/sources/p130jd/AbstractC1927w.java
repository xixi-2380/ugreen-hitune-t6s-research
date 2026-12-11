package p130jd;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import okhttp3.internal.CommonHttpUrl;
import org.bouncycastle.util.a;

/* JADX INFO: renamed from: jd.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1927w extends AbstractC1924t implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1907b f33708b = new C1907b(AbstractC1927w.class, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1912g[] f33709a;

    public AbstractC1927w() {
        this.f33709a = C1913h.f33668d;
    }

    public static AbstractC1927w u(Object obj) {
        if (obj == null || (obj instanceof AbstractC1927w)) {
            return (AbstractC1927w) obj;
        }
        if (obj instanceof InterfaceC1912g) {
            AbstractC1924t abstractC1924tE = ((InterfaceC1912g) obj).e();
            if (abstractC1924tE instanceof AbstractC1927w) {
                return (AbstractC1927w) abstractC1924tE;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC1927w) f33708b.Y0((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    public abstract AbstractC1928x A();

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (!(abstractC1924t instanceof AbstractC1927w)) {
            return false;
        }
        AbstractC1927w abstractC1927w = (AbstractC1927w) abstractC1924t;
        int size = size();
        if (abstractC1927w.size() != size) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC1924t abstractC1924tE = this.f33709a[i3].e();
            AbstractC1924t abstractC1924tE2 = abstractC1927w.f33709a[i3].e();
            if (abstractC1924tE != abstractC1924tE2 && !abstractC1924tE.h(abstractC1924tE2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public int hashCode() {
        int length = this.f33709a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.f33709a[length].e().hashCode();
        }
    }

    public Iterator iterator() {
        return new a(this.f33709a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return true;
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        b0 b0Var = new b0(false, this.f33709a);
        b0Var.f33656d = -1;
        return b0Var;
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        b0 b0Var = new b0(this.f33709a, 1);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public final AbstractC1908c[] s() {
        int size = size();
        AbstractC1908c[] abstractC1908cArr = new AbstractC1908c[size];
        for (int i3 = 0; i3 < size; i3++) {
            abstractC1908cArr[i3] = AbstractC1908c.u(this.f33709a[i3]);
        }
        return abstractC1908cArr;
    }

    public int size() {
        return this.f33709a.length;
    }

    public final r[] t() {
        int size = size();
        r[] rVarArr = new r[size];
        for (int i3 = 0; i3 < size; i3++) {
            rVarArr[i3] = r.s(this.f33709a[i3]);
        }
        return rVarArr;
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i3 = 0;
        while (true) {
            stringBuffer.append(this.f33709a[i3]);
            i3++;
            if (i3 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public InterfaceC1912g v(int i3) {
        return this.f33709a[i3];
    }

    public Enumeration w() {
        return new C1926v(this);
    }

    public abstract AbstractC1908c x();

    public abstract Q y();

    public abstract r z();

    public AbstractC1927w(C1913h c1913h) {
        if (c1913h == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f33709a = c1913h.d();
    }

    public AbstractC1927w(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f33709a = new InterfaceC1912g[]{abstractC1924t};
    }

    public AbstractC1927w(InterfaceC1912g[] interfaceC1912gArr) {
        this.f33709a = interfaceC1912gArr;
    }
}
