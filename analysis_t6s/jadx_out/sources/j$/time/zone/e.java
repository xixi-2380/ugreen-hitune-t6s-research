package j$.time.zone;

import com.google.protobuf.DescriptorProtos;
import com.jieli.lib.gif.GifError;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import j$.time.DayOfWeek;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f33412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f33413b;
    public final DayOfWeek c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalTime f33414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f33416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ZoneOffset f33417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ZoneOffset f33418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ZoneOffset f33419i;

    public e(Month month, int i3, DayOfWeek dayOfWeek, LocalTime localTime, boolean z10, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f33412a = month;
        this.f33413b = (byte) i3;
        this.c = dayOfWeek;
        this.f33414d = localTime;
        this.f33415e = z10;
        this.f33416f = dVar;
        this.f33417g = zoneOffset;
        this.f33418h = zoneOffset2;
        this.f33419i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        byte b10;
        int iE0 = this.f33415e ? 86400 : this.f33414d.e0();
        int i3 = this.f33417g.f33182b;
        int i10 = this.f33418h.f33182b - i3;
        int i11 = this.f33419i.f33182b - i3;
        if (iE0 % 3600 == 0) {
            b10 = this.f33415e ? BinaryMemcacheOpcodes.FLUSHQ : this.f33414d.f33164a;
        } else {
            b10 = 31;
        }
        int i12 = i3 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0 ? (i3 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE) + 128 : 255;
        int i13 = (i10 == 0 || i10 == 1800 || i10 == 3600) ? i10 / 1800 : 3;
        int i14 = (i11 == 0 || i11 == 1800 || i11 == 3600) ? i11 / 1800 : 3;
        DayOfWeek dayOfWeek = this.c;
        dataOutput.writeInt((this.f33412a.getValue() << 28) + ((this.f33413b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (b10 << 14) + (this.f33416f.ordinal() << 12) + (i12 << 4) + (i13 << 2) + i14);
        if (b10 == 31) {
            dataOutput.writeInt(iE0);
        }
        if (i12 == 255) {
            dataOutput.writeInt(i3);
        }
        if (i13 == 3) {
            dataOutput.writeInt(this.f33418h.f33182b);
        }
        if (i14 == 3) {
            dataOutput.writeInt(this.f33419i.f33182b);
        }
    }

    public static e a(DataInput dataInput) {
        LocalTime localTimeZ;
        int i3;
        int i10;
        int i11 = dataInput.readInt();
        Month monthI = Month.I(i11 >>> 28);
        int i12 = ((264241152 & i11) >>> 22) - 32;
        int i13 = (3670016 & i11) >>> 19;
        DayOfWeek dayOfWeekR = i13 == 0 ? null : DayOfWeek.r(i13);
        int i14 = (507904 & i11) >>> 14;
        d dVar = d.values()[(i11 & 12288) >>> 12];
        int i15 = (i11 & 4080) >>> 4;
        int i16 = (i11 & 12) >>> 2;
        int i17 = i11 & 3;
        if (i14 == 31) {
            long j = dataInput.readInt();
            LocalTime localTime = LocalTime.MIN;
            j$.time.temporal.a.SECOND_OF_DAY.Y(j);
            int i18 = (int) (j / 3600);
            long j2 = j - ((long) (i18 * 3600));
            int i19 = (int) (j2 / 60);
            localTimeZ = LocalTime.z(i18, i19, (int) (j2 - ((long) (i19 * 60))), 0);
        } else {
            int i20 = i14 % 24;
            LocalTime localTime2 = LocalTime.MIN;
            j$.time.temporal.a.HOUR_OF_DAY.Y(i20);
            localTimeZ = LocalTime.f33163f[i20];
        }
        ZoneOffset zoneOffsetB0 = ZoneOffset.b0(i15 == 255 ? dataInput.readInt() : (i15 + GifError.ERR_UNKNOWN_MODE) * DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        if (i16 == 3) {
            i3 = dataInput.readInt();
        } else {
            i3 = (i16 * 1800) + zoneOffsetB0.f33182b;
        }
        ZoneOffset zoneOffsetB1 = ZoneOffset.b0(i3);
        if (i17 == 3) {
            i10 = dataInput.readInt();
        } else {
            i10 = (i17 * 1800) + zoneOffsetB0.f33182b;
        }
        ZoneOffset zoneOffsetB2 = ZoneOffset.b0(i10);
        boolean z10 = i14 == 24;
        Objects.requireNonNull(monthI, "month");
        Objects.requireNonNull(localTimeZ, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i12 < -28 || i12 > 31 || i12 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z10 && !localTimeZ.equals(LocalTime.MIDNIGHT)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (localTimeZ.f33166d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(monthI, i12, dayOfWeekR, localTimeZ, z10, dVar, zoneOffsetB0, zoneOffsetB1, zoneOffsetB2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f33412a == eVar.f33412a && this.f33413b == eVar.f33413b && this.c == eVar.c && this.f33416f == eVar.f33416f && this.f33414d.equals(eVar.f33414d) && this.f33415e == eVar.f33415e && this.f33417g.equals(eVar.f33417g) && this.f33418h.equals(eVar.f33418h) && this.f33419i.equals(eVar.f33419i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iE0 = ((this.f33414d.e0() + (this.f33415e ? 1 : 0)) << 15) + (this.f33412a.ordinal() << 11) + ((this.f33413b + 32) << 5);
        DayOfWeek dayOfWeek = this.c;
        return ((this.f33417g.f33182b ^ (this.f33416f.ordinal() + (iE0 + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f33418h.f33182b) ^ this.f33419i.f33182b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionRule[");
        sb2.append(this.f33419i.f33182b - this.f33418h.f33182b > 0 ? "Gap " : "Overlap ");
        sb2.append(this.f33418h);
        sb2.append(" to ");
        sb2.append(this.f33419i);
        sb2.append(", ");
        DayOfWeek dayOfWeek = this.c;
        if (dayOfWeek != null) {
            byte b10 = this.f33413b;
            if (b10 == -1) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day of ");
                sb2.append(this.f33412a.name());
            } else if (b10 < 0) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day minus ");
                sb2.append((-this.f33413b) - 1);
                sb2.append(" of ");
                sb2.append(this.f33412a.name());
            } else {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or after ");
                sb2.append(this.f33412a.name());
                sb2.append(' ');
                sb2.append((int) this.f33413b);
            }
        } else {
            sb2.append(this.f33412a.name());
            sb2.append(' ');
            sb2.append((int) this.f33413b);
        }
        sb2.append(" at ");
        sb2.append(this.f33415e ? "24:00" : this.f33414d.toString());
        sb2.append(" ");
        sb2.append(this.f33416f);
        sb2.append(", standard offset ");
        sb2.append(this.f33417g);
        sb2.append(']');
        return sb2.toString();
    }
}
