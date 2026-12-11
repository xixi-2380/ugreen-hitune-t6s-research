package j$.time.format;

import j$.time.temporal.WeekFields;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char f33314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33315h;

    @Override // j$.time.format.i, j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        return f(uVar.f33324a.f33261b).z(uVar, charSequence, i3);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        return f(wVar.f33332b.f33261b).r(wVar, sb2);
    }

    public r(char c, int i3, int i10, int i11, int i12) {
        super(null, i10, i11, C.NOT_NEGATIVE, i12);
        this.f33314g = c;
        this.f33315h = i3;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f33292e == -1) {
            return this;
        }
        return new r(this.f33314g, this.f33315h, this.f33290b, this.c, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i3) {
        return new r(this.f33314g, this.f33315h, this.f33290b, this.c, this.f33292e + i3);
    }

    public final i f(Locale locale) {
        j$.time.temporal.v vVar;
        WeekFields weekFieldsOf = WeekFields.of(locale);
        char c = this.f33314g;
        if (c == 'W') {
            vVar = weekFieldsOf.f33365d;
        } else {
            if (c == 'Y') {
                j$.time.temporal.v vVar2 = weekFieldsOf.f33367f;
                int i3 = this.f33315h;
                if (i3 == 2) {
                    return new o(vVar2, 2, 2, o.f33308h, this.f33292e);
                }
                return new i(vVar2, i3, 19, i3 < 4 ? C.NORMAL : C.EXCEEDS_PAD, this.f33292e);
            }
            if (c == 'c' || c == 'e') {
                vVar = weekFieldsOf.c;
            } else {
                if (c != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                vVar = weekFieldsOf.f33366e;
            }
        }
        return new i(vVar, this.f33290b, this.c, C.NOT_NEGATIVE, this.f33292e);
    }

    @Override // j$.time.format.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("Localized(");
        int i3 = this.f33315h;
        char c = this.f33314g;
        if (c != 'Y') {
            if (c == 'W') {
                sb2.append("WeekOfMonth");
            } else if (c == 'c' || c == 'e') {
                sb2.append("DayOfWeek");
            } else if (c == 'w') {
                sb2.append("WeekOfWeekBasedYear");
            }
            sb2.append(",");
            sb2.append(i3);
        } else if (i3 == 1) {
            sb2.append("WeekBasedYear");
        } else if (i3 == 2) {
            sb2.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb2.append("WeekBasedYear,");
            sb2.append(i3);
            sb2.append(",19,");
            sb2.append(i3 < 4 ? C.NORMAL : C.EXCEEDS_PAD);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
