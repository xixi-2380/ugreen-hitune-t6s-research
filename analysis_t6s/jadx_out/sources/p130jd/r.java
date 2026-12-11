package p130jd;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import se.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends AbstractC1924t implements InterfaceC1923s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1907b f33693b = new C1907b(r.class, 14);
    public static final byte[] c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33694a;

    public r(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f33694a = bArr;
    }

    public static r s(Object obj) {
        if (obj == null || (obj instanceof r)) {
            return (r) obj;
        }
        if (obj instanceof InterfaceC1912g) {
            AbstractC1924t abstractC1924tE = ((InterfaceC1912g) obj).e();
            if (abstractC1924tE instanceof r) {
                return (r) abstractC1924tE;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (r) f33693b.Y0((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p130jd.InterfaceC1923s
    public final InputStream a() {
        return new ByteArrayInputStream(this.f33694a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof r) {
            return Arrays.equals(this.f33694a, ((r) abstractC1924t).f33694a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33694a);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        return new Y(this.f33694a);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        return new Y(this.f33694a);
    }

    public final String toString() {
        z zVar = b.f37708a;
        byte[] bArr = this.f33694a;
        return MqttTopic.MULTI_LEVEL_WILDCARD.concat(h.a(b.d(bArr, 0, bArr.length)));
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return this;
    }
}
