package C4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f571b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f572d = new ThreadLocal();

    public E(long j) {
        d(j);
    }

    public final synchronized long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.f571b == -9223372036854775807L) {
                long jLongValue = this.f570a;
                if (jLongValue == 9223372036854775806L) {
                    Long l3 = (Long) this.f572d.get();
                    l3.getClass();
                    jLongValue = l3.longValue();
                }
                this.f571b = jLongValue - j;
                notifyAll();
            }
            this.c = j;
            return j + this.f571b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.c;
            if (j2 != -9223372036854775807L) {
                long j3 = (j2 * 90000) / 1000000;
                long j9 = (4294967296L + j3) / 8589934592L;
                long j10 = ((j9 - 1) * 8589934592L) + j;
                long j11 = (j9 * 8589934592L) + j;
                j = Math.abs(j10 - j3) < Math.abs(j11 - j3) ? j10 : j11;
            }
            return a((j * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c() {
        long j;
        j = this.f570a;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public final synchronized void d(long j) {
        this.f570a = j;
        this.f571b = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.c = -9223372036854775807L;
    }
}
