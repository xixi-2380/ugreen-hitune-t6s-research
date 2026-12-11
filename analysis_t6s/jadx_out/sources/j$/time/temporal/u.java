package j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33393b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33394d;

    public static u f(long j, long j2) {
        if (j > j2) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(j, j, j2, j2);
    }

    public static u g(long j, long j2, long j3) {
        if (j > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j2 > j3) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j3) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(j, 1L, j2, j3);
    }

    public u(long j, long j2, long j3, long j9) {
        this.f33392a = j;
        this.f33393b = j2;
        this.c = j3;
        this.f33394d = j9;
    }

    public final boolean d() {
        return this.f33392a >= -2147483648L && this.f33394d <= 2147483647L;
    }

    public final boolean e(long j) {
        return j >= this.f33392a && j <= this.f33394d;
    }

    public final int a(long j, q qVar) {
        if (d() && e(j)) {
            return (int) j;
        }
        throw new j$.time.c(c(j, qVar));
    }

    public final void b(long j, q qVar) {
        if (!e(j)) {
            throw new j$.time.c(c(j, qVar));
        }
    }

    public final String c(long j, q qVar) {
        if (qVar != null) {
            return "Invalid value for " + qVar + " (valid values " + this + "): " + j;
        }
        return "Invalid value (valid values " + this + "): " + j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j = this.f33392a;
        long j2 = this.f33393b;
        if (j > j2) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j3 = this.c;
        long j9 = this.f33394d;
        if (j3 > j9) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j2 > j9) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f33392a == uVar.f33392a && this.f33393b == uVar.f33393b && this.c == uVar.c && this.f33394d == uVar.f33394d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f33392a;
        long j2 = this.f33393b;
        long j3 = j + (j2 << 16) + (j2 >> 48);
        long j9 = this.c;
        long j10 = j3 + (j9 << 32) + (j9 >> 32);
        long j11 = this.f33394d;
        long j12 = j10 + (j11 << 48) + (j11 >> 16);
        return (int) (j12 ^ (j12 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33392a);
        if (this.f33392a != this.f33393b) {
            sb2.append('/');
            sb2.append(this.f33393b);
        }
        sb2.append(" - ");
        sb2.append(this.c);
        if (this.c != this.f33394d) {
            sb2.append('/');
            sb2.append(this.f33394d);
        }
        return sb2.toString();
    }
}
