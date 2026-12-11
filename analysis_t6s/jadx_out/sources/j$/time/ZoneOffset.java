package j$.time;

import com.google.protobuf.DescriptorProtos;
import com.realsil.sdk.bbpro.params.Mmi;
import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, j$.time.temporal.n, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33182b;
    public final transient String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentMap f33178d = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentMap f33179e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = b0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ZoneOffset f33180f = b0(-64800);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ZoneOffset f33181g = b0(64800);

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f33182b - this.f33182b;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    public static ZoneOffset Z(String str) {
        int iC0;
        int iC1;
        int iC2;
        char cCharAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) f33179e).get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else {
            if (length != 3) {
                if (length == 5) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 3, false);
                } else if (length == 6) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 4, true);
                } else if (length == 7) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 3, false);
                    iC2 = c0(str, 5, false);
                } else if (length == 9) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 4, true);
                    iC2 = c0(str, 7, true);
                } else {
                    throw new c("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                }
                iC2 = 0;
            }
            cCharAt = str.charAt(0);
            if (cCharAt == '+' && cCharAt != '-') {
                throw new c("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
            }
            if (cCharAt == '-') {
                return a0(-iC0, -iC1, -iC2);
            }
            return a0(iC0, iC1, iC2);
        }
        iC0 = c0(str, 1, false);
        iC1 = 0;
        iC2 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt == '+') {
        }
        if (cCharAt == '-') {
            return a0(-iC0, -iC1, -iC2);
        }
        return a0(iC0, iC1, iC2);
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f z() {
        return new j$.time.zone.f(this);
    }

    public static int c0(CharSequence charSequence, int i3, boolean z10) {
        if (z10) {
            String str = (String) charSequence;
            if (str.charAt(i3 - 1) != ':') {
                throw new c("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i3);
        char cCharAt2 = str2.charAt(i3 + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
        }
        throw new c("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static ZoneOffset Y(TemporalAccessor temporalAccessor) {
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.d(j$.time.temporal.r.f33388d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new c("Unable to obtain ZoneOffset from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static ZoneOffset a0(int i3, int i10, int i11) {
        if (i3 < -18 || i3 > 18) {
            throw new c("Zone offset hours not in valid range: value " + i3 + " is not in the range -18 to 18");
        }
        if (i3 > 0) {
            if (i10 < 0 || i11 < 0) {
                throw new c("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i3 < 0) {
            if (i10 > 0 || i11 > 0) {
                throw new c("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i10 > 0 && i11 < 0) || (i10 < 0 && i11 > 0)) {
            throw new c("Zone offset minutes and seconds must have the same sign");
        }
        if (i10 < -59 || i10 > 59) {
            throw new c("Zone offset minutes not in valid range: value " + i10 + " is not in the range -59 to 59");
        }
        if (i11 < -59 || i11 > 59) {
            throw new c("Zone offset seconds not in valid range: value " + i11 + " is not in the range -59 to 59");
        }
        if (Math.abs(i3) == 18 && (i10 | i11) != 0) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");
        }
        return b0((i10 * 60) + (i3 * 3600) + i11);
    }

    public static ZoneOffset b0(int i3) {
        if (i3 < -64800 || i3 > 64800) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i3 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0) {
            Integer numValueOf = Integer.valueOf(i3);
            ConcurrentMap concurrentMap = f33178d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentMap.get(numValueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i3));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentMap.get(numValueOf);
            f33179e.putIfAbsent(zoneOffset2.c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i3);
    }

    public ZoneOffset(int i3) {
        String string;
        this.f33182b = i3;
        if (i3 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i3);
            StringBuilder sb2 = new StringBuilder();
            int i10 = iAbs / 3600;
            int i11 = (iAbs / 60) % 60;
            sb2.append(i3 < 0 ? "-" : MqttTopic.SINGLE_LEVEL_WILDCARD);
            sb2.append(i10 < 10 ? "0" : "");
            sb2.append(i10);
            sb2.append(i11 < 10 ? ":0" : ":");
            sb2.append(i11);
            int i12 = iAbs % 60;
            if (i12 != 0) {
                sb2.append(i12 < 10 ? ":0" : ":");
                sb2.append(i12);
            }
            string = sb2.toString();
        }
        this.c = string;
    }

    @Override // j$.time.ZoneId
    public final String p() {
        return this.c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return qVar == j$.time.temporal.a.OFFSET_SECONDS;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f33182b;
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
        return super.k(qVar).a(j(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f33182b;
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        return (fVar == j$.time.temporal.r.f33388d || fVar == j$.time.temporal.r.f33389e) ? this : super.d(fVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(this.f33182b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.f33182b == ((ZoneOffset) obj).f33182b;
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.f33182b;
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.c;
    }

    private Object writeReplace() {
        return new o((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.ZoneId
    public final void W(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        e0(dataOutput);
    }

    public final void e0(DataOutput dataOutput) throws IOException {
        int i3 = this.f33182b;
        int i10 = i3 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0 ? i3 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE : 127;
        dataOutput.writeByte(i10);
        if (i10 == 127) {
            dataOutput.writeInt(i3);
        }
    }

    public static ZoneOffset d0(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        return b10 == 127 ? b0(dataInput.readInt()) : b0(b10 * Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH);
    }
}
