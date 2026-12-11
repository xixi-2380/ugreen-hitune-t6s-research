package j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f33349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33350b;

    public o() {
    }

    public o(byte b10, Object obj) {
        this.f33349a = b10;
        this.f33350b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f33349a;
        Object obj = this.f33350b;
        objectOutput.writeByte(b10);
        switch (b10) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.f33151a);
                objectOutput.writeInt(duration.f33152b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f33153a);
                objectOutput.writeInt(instant.f33154b);
                return;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                objectOutput.writeInt(localDate.f33157a);
                objectOutput.writeByte(localDate.f33158b);
                objectOutput.writeByte(localDate.c);
                return;
            case 4:
                ((LocalTime) obj).h0(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                LocalDate localDate2 = localDateTime.f33160a;
                objectOutput.writeInt(localDate2.f33157a);
                objectOutput.writeByte(localDate2.f33158b);
                objectOutput.writeByte(localDate2.c);
                localDateTime.f33161b.h0(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f33183a;
                LocalDate localDate3 = localDateTime2.f33160a;
                objectOutput.writeInt(localDate3.f33157a);
                objectOutput.writeByte(localDate3.f33158b);
                objectOutput.writeByte(localDate3.c);
                localDateTime2.f33161b.h0(objectOutput);
                zonedDateTime.f33184b.e0(objectOutput);
                zonedDateTime.c.W(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((t) obj).f33360b);
                return;
            case 8:
                ((ZoneOffset) obj).e0(objectOutput);
                return;
            case 9:
                OffsetTime offsetTime = (OffsetTime) obj;
                offsetTime.f33171a.h0(objectOutput);
                offsetTime.f33172b.e0(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f33169a;
                LocalDate localDate4 = localDateTime3.f33160a;
                objectOutput.writeInt(localDate4.f33157a);
                objectOutput.writeByte(localDate4.f33158b);
                objectOutput.writeByte(localDate4.c);
                localDateTime3.f33161b.h0(objectOutput);
                offsetDateTime.f33170b.e0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((q) obj).f33354a);
                return;
            case 12:
                s sVar = (s) obj;
                objectOutput.writeInt(sVar.f33357a);
                objectOutput.writeByte(sVar.f33358b);
                return;
            case 13:
                m mVar = (m) obj;
                objectOutput.writeByte(mVar.f33346a);
                objectOutput.writeByte(mVar.f33347b);
                return;
            case 14:
                Period period = (Period) obj;
                objectOutput.writeInt(period.f33175a);
                objectOutput.writeInt(period.f33176b);
                objectOutput.writeInt(period.c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b10 = objectInput.readByte();
        this.f33349a = b10;
        this.f33350b = a(b10, objectInput);
    }

    public static Object a(byte b10, ObjectInput objectInput) throws IOException {
        switch (b10) {
            case 1:
                Duration duration = Duration.c;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.f33155d;
                return LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return LocalTime.c0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.c;
                LocalDate localDate2 = LocalDate.f33155d;
                return LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.c0(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.c;
                LocalDate localDate3 = LocalDate.f33155d;
                LocalDateTime localDateTimeOf = LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.c0(objectInput));
                ZoneOffset zoneOffsetD0 = ZoneOffset.d0(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(localDateTimeOf, "localDateTime");
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetD0.equals(zoneId)) {
                    return new ZonedDateTime(localDateTimeOf, zoneId, zoneOffsetD0);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i3 = t.f33359d;
                return ZoneId.F(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.d0(objectInput);
            case 9:
                int i10 = OffsetTime.c;
                return new OffsetTime(LocalTime.c0(objectInput), ZoneOffset.d0(objectInput));
            case 10:
                int i11 = OffsetDateTime.c;
                LocalDate localDate4 = LocalDate.f33155d;
                return new OffsetDateTime(LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.c0(objectInput)), ZoneOffset.d0(objectInput));
            case 11:
                int i12 = q.f33353b;
                return q.r(objectInput.readInt());
            case 12:
                int i13 = s.c;
                int i14 = objectInput.readInt();
                byte b11 = objectInput.readByte();
                j$.time.temporal.a.YEAR.Y(i14);
                j$.time.temporal.a.MONTH_OF_YEAR.Y(b11);
                return new s(i14, b11);
            case 13:
                int i15 = m.c;
                byte b12 = objectInput.readByte();
                byte b13 = objectInput.readByte();
                Month monthI = Month.I(b12);
                Objects.requireNonNull(monthI, "month");
                j$.time.temporal.a.DAY_OF_MONTH.Y(b13);
                if (b13 <= monthI.F()) {
                    return new m(monthI.getValue(), b13);
                }
                throw new c("Illegal value for DayOfMonth field, value " + ((int) b13) + " is not valid for month " + monthI.name());
            case 14:
                Period period = Period.f33173d;
                return Period.a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f33350b;
    }
}
