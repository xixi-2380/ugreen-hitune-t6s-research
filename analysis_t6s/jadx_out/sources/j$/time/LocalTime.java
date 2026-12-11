package j$.time;

import com.realsil.sdk.bbpro.params.Mmi;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalTime implements j$.time.temporal.m, j$.time.temporal.n, Comparable<LocalTime>, Serializable {
    public static final LocalTime MIDNIGHT;
    public static final LocalTime MIN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LocalTime f33162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LocalTime[] f33163f = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f33164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f33165b;
    public final byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33166d;

    static {
        int i3 = 0;
        while (true) {
            LocalTime[] localTimeArr = f33163f;
            if (i3 < localTimeArr.length) {
                localTimeArr[i3] = new LocalTime(i3, 0, 0, 0);
                i3++;
            } else {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                LocalTime localTime2 = localTimeArr[12];
                MIN = localTime;
                f33162e = new LocalTime(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static LocalTime of(int i3, int i10, int i11, int i12) {
        j$.time.temporal.a.HOUR_OF_DAY.Y(i3);
        j$.time.temporal.a.MINUTE_OF_HOUR.Y(i10);
        j$.time.temporal.a.SECOND_OF_MINUTE.Y(i11);
        j$.time.temporal.a.NANO_OF_SECOND.Y(i12);
        return z(i3, i10, i11, i12);
    }

    public static LocalTime P(long j) {
        j$.time.temporal.a.NANO_OF_DAY.Y(j);
        int i3 = (int) (j / 3600000000000L);
        long j2 = j - (((long) i3) * 3600000000000L);
        int i10 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i10) * 60000000000L);
        int i11 = (int) (j3 / 1000000000);
        return z(i3, i10, i11, (int) (j3 - (((long) i11) * 1000000000)));
    }

    public static LocalTime F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.d(j$.time.temporal.r.f33391g);
        if (localTime != null) {
            return localTime;
        }
        throw new c("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f33257h;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.a(charSequence, new f(3));
    }

    public static LocalTime z(int i3, int i10, int i11, int i12) {
        if ((i10 | i11 | i12) == 0) {
            return f33163f[i3];
        }
        return new LocalTime(i3, i10, i11, i12);
    }

    public LocalTime(int i3, int i10, int i11, int i12) {
        this.f33164a = (byte) i3;
        this.f33165b = (byte) i10;
        this.c = (byte) i11;
        this.f33166d = i12;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z();
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return I(qVar);
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.NANO_OF_DAY) {
                return d0();
            }
            if (qVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return d0() / 1000;
            }
            return I(qVar);
        }
        return qVar.P(this);
    }

    public final int I(j$.time.temporal.q qVar) {
        switch (j.f33342a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f33166d;
            case 2:
                throw new j$.time.temporal.t("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f33166d / 1000;
            case 4:
                throw new j$.time.temporal.t("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f33166d / 1000000;
            case 6:
                return (int) (d0() / 1000000);
            case 7:
                return this.c;
            case 8:
                return e0();
            case 9:
                return this.f33165b;
            case 10:
                return (this.f33164a * Mmi.AU_MMI_AV_REWIND_RELEASE) + this.f33165b;
            case 11:
                return this.f33164a % 12;
            case 12:
                int i3 = this.f33164a % 12;
                if (i3 % 12 == 0) {
                    return 12;
                }
                return i3;
            case 13:
                return this.f33164a;
            case 14:
                byte b10 = this.f33164a;
                if (b10 == 0) {
                    return 24;
                }
                return b10;
            case 15:
                return this.f33164a / 12;
            default:
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (LocalTime) localDate.f(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final LocalTime a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (LocalTime) qVar.W(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.Y(j);
        switch (j.f33342a[aVar.ordinal()]) {
            case 1:
                return g0((int) j);
            case 2:
                return P(j);
            case 3:
                return g0(((int) j) * 1000);
            case 4:
                return P(j * 1000);
            case 5:
                return g0(((int) j) * 1000000);
            case 6:
                return P(j * 1000000);
            case 7:
                int i3 = (int) j;
                if (this.c != i3) {
                    j$.time.temporal.a.SECOND_OF_MINUTE.Y(i3);
                    return z(this.f33164a, this.f33165b, i3, this.f33166d);
                }
                return this;
            case 8:
                return b0(j - ((long) e0()));
            case 9:
                int i10 = (int) j;
                if (this.f33165b != i10) {
                    j$.time.temporal.a.MINUTE_OF_HOUR.Y(i10);
                    return z(this.f33164a, i10, this.c, this.f33166d);
                }
                return this;
            case 10:
                return Z(j - ((long) ((this.f33164a * Mmi.AU_MMI_AV_REWIND_RELEASE) + this.f33165b)));
            case 11:
                return Y(j - ((long) (this.f33164a % 12)));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return Y(j - ((long) (this.f33164a % 12)));
            case 13:
                int i11 = (int) j;
                if (this.f33164a != i11) {
                    j$.time.temporal.a.HOUR_OF_DAY.Y(i11);
                    return z(i11, this.f33165b, this.c, this.f33166d);
                }
                return this;
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i12 = (int) j;
                if (this.f33164a != i12) {
                    j$.time.temporal.a.HOUR_OF_DAY.Y(i12);
                    return z(i12, this.f33165b, this.c, this.f33166d);
                }
                return this;
            case 15:
                return Y((j - ((long) (this.f33164a / 12))) * 12);
            default:
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
    }

    public final LocalTime g0(int i3) {
        if (this.f33166d == i3) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.Y(i3);
        return z(this.f33164a, this.f33165b, this.c, i3);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final LocalTime b(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (j.f33343b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return a0(j);
                case 2:
                    return a0((j % 86400000000L) * 1000);
                case 3:
                    return a0((j % 86400000) * 1000000);
                case 4:
                    return b0(j);
                case 5:
                    return Z(j);
                case 6:
                    return Y(j);
                case 7:
                    return Y((j % 2) * 12);
                default:
                    throw new j$.time.temporal.t("Unsupported unit: " + sVar);
            }
        }
        return (LocalTime) sVar.r(this, j);
    }

    public final LocalTime Y(long j) {
        return j == 0 ? this : z(((((int) (j % 24)) + this.f33164a) + 24) % 24, this.f33165b, this.c, this.f33166d);
    }

    public final LocalTime Z(long j) {
        if (j != 0) {
            int i3 = (this.f33164a * Mmi.AU_MMI_AV_REWIND_RELEASE) + this.f33165b;
            int i10 = ((((int) (j % 1440)) + i3) + 1440) % 1440;
            if (i3 != i10) {
                return z(i10 / 60, i10 % 60, this.c, this.f33166d);
            }
        }
        return this;
    }

    public final LocalTime b0(long j) {
        if (j != 0) {
            int i3 = (this.f33165b * Mmi.AU_MMI_AV_REWIND_RELEASE) + (this.f33164a * 3600) + this.c;
            int i10 = ((((int) (j % 86400)) + i3) + 86400) % 86400;
            if (i3 != i10) {
                return z(i10 / 3600, (i10 / 60) % 60, i10 % 60, this.f33166d);
            }
        }
        return this;
    }

    public final LocalTime a0(long j) {
        if (j != 0) {
            long jD0 = d0();
            long j2 = (((j % 86400000000000L) + jD0) + 86400000000000L) % 86400000000000L;
            if (jD0 != j2) {
                return z((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33387b || fVar == j$.time.temporal.r.f33386a || fVar == j$.time.temporal.r.f33389e || fVar == j$.time.temporal.r.f33388d) {
            return null;
        }
        if (fVar == j$.time.temporal.r.f33391g) {
            return this;
        }
        if (fVar == j$.time.temporal.r.f33390f) {
            return null;
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.NANOS;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(d0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final int e0() {
        return (this.f33165b * Mmi.AU_MMI_AV_REWIND_RELEASE) + (this.f33164a * 3600) + this.c;
    }

    public final long d0() {
        return (((long) this.c) * 1000000000) + (((long) this.f33165b) * 60000000000L) + (((long) this.f33164a) * 3600000000000L) + ((long) this.f33166d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final int compareTo(LocalTime localTime) {
        int iCompare = Integer.compare(this.f33164a, localTime.f33164a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.f33165b, localTime.f33165b)) == 0 && (iCompare = Integer.compare(this.c, localTime.c)) == 0) ? Integer.compare(this.f33166d, localTime.f33166d) : iCompare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.f33164a == localTime.f33164a && this.f33165b == localTime.f33165b && this.c == localTime.c && this.f33166d == localTime.f33166d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jD0 = d0();
        return (int) (jD0 ^ (jD0 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(18);
        byte b10 = this.f33164a;
        byte b11 = this.f33165b;
        byte b12 = this.c;
        int i3 = this.f33166d;
        sb2.append(b10 < 10 ? "0" : "");
        sb2.append((int) b10);
        sb2.append(b11 < 10 ? ":0" : ":");
        sb2.append((int) b11);
        if (b12 > 0 || i3 > 0) {
            sb2.append(b12 < 10 ? ":0" : ":");
            sb2.append((int) b12);
            if (i3 > 0) {
                sb2.append('.');
                if (i3 % 1000000 == 0) {
                    sb2.append(Integer.toString((i3 / 1000000) + 1000).substring(1));
                } else if (i3 % 1000 == 0) {
                    sb2.append(Integer.toString((i3 / 1000) + 1000000).substring(1));
                } else {
                    sb2.append(Integer.toString(i3 + 1000000000).substring(1));
                }
            }
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void h0(DataOutput dataOutput) {
        if (this.f33166d == 0) {
            if (this.c == 0) {
                if (this.f33165b == 0) {
                    dataOutput.writeByte(~this.f33164a);
                    return;
                } else {
                    dataOutput.writeByte(this.f33164a);
                    dataOutput.writeByte(~this.f33165b);
                    return;
                }
            }
            dataOutput.writeByte(this.f33164a);
            dataOutput.writeByte(this.f33165b);
            dataOutput.writeByte(~this.c);
            return;
        }
        dataOutput.writeByte(this.f33164a);
        dataOutput.writeByte(this.f33165b);
        dataOutput.writeByte(this.c);
        dataOutput.writeInt(this.f33166d);
    }

    public static LocalTime c0(DataInput dataInput) throws IOException {
        int i3;
        int i10;
        int i11 = dataInput.readByte();
        int i12 = 0;
        if (i11 < 0) {
            i11 = ~i11;
            i10 = 0;
            i3 = 0;
        } else {
            byte b10 = dataInput.readByte();
            if (b10 < 0) {
                int i13 = ~b10;
                i3 = 0;
                i12 = i13;
                i10 = 0;
            } else {
                byte b11 = dataInput.readByte();
                if (b11 < 0) {
                    i10 = ~b11;
                    i3 = 0;
                    i12 = b10;
                } else {
                    i3 = dataInput.readInt();
                    i12 = b10;
                    i10 = b11;
                }
            }
        }
        return of(i11, i12, i10, i3);
    }
}
