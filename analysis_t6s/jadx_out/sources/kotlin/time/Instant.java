package kotlin.time;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.baidu.location.LocationClientOption;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001(B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u001f¨\u0006)"}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "", "writeReplace", "()Ljava/lang/Object;", "toEpochMilliseconds", "()J", "Lkotlin/time/a;", "duration", "plus-LRDsOJo", "(J)Lkotlin/time/Instant;", "plus", "minus-LRDsOJo", "minus", "other", "minus-UwyO8pc", "(Lkotlin/time/Instant;)J", "compareTo", "(Lkotlin/time/Instant;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "getEpochSeconds", "I", "getNanosecondsOfSecond", "Companion", "kotlin/time/c", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Instant implements Comparable<Instant>, Serializable {
    private final long epochSeconds;
    private final int nanosecondsOfSecond;
    public static final c Companion = new c();
    private static final Instant MIN = new Instant(-31557014167219200L, 0);
    private static final Instant MAX = new Instant(31556889864403199L, 999999999);

    public Instant(long j, int i3) {
        this.epochSeconds = j;
        this.nanosecondsOfSecond = i3;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    private final Object writeReplace() {
        int i3 = d.f35033a;
        return new InstantSerialized(getEpochSeconds(), getNanosecondsOfSecond());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) other;
        return this.epochSeconds == instant.epochSeconds && this.nanosecondsOfSecond == instant.nanosecondsOfSecond;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public int hashCode() {
        return (this.nanosecondsOfSecond * 51) + Long.hashCode(this.epochSeconds);
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public final Instant m719minusLRDsOJo(long duration) {
        int i3 = a.c;
        long j = ((-(duration >> 1)) << 1) + ((long) (((int) duration) & 1));
        int i10 = b.f35032a;
        return m721plusLRDsOJo(j);
    }

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    public final long m720minusUwyO8pc(Instant other) {
        h.g(other, "other");
        int i3 = a.c;
        return a.f(e.e(this.epochSeconds - other.epochSeconds, DurationUnit.SECONDS), e.d(this.nanosecondsOfSecond - other.nanosecondsOfSecond, DurationUnit.NANOSECONDS));
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m721plusLRDsOJo(long duration) {
        int i3 = a.c;
        long jG = a.g(duration, DurationUnit.SECONDS);
        int iD = a.d(duration);
        if (jG == 0 && iD == 0) {
            return this;
        }
        long j = this.epochSeconds;
        long j2 = j + jG;
        if ((j ^ j2) < 0 && (jG ^ j) >= 0) {
            return duration > 0 ? MAX : MIN;
        }
        int i10 = this.nanosecondsOfSecond + iD;
        Companion.getClass();
        return c.a(i10, j2);
    }

    public final long toEpochMilliseconds() {
        long j = this.epochSeconds;
        long j2 = 1000;
        if (j >= 0) {
            if (j != 1) {
                if (j != 0) {
                    long j3 = j * 1000;
                    if (j3 / 1000 != j) {
                        return Long.MAX_VALUE;
                    }
                    j2 = j3;
                } else {
                    j2 = 0;
                }
            }
            long j9 = this.nanosecondsOfSecond / 1000000;
            long j10 = j2 + j9;
            if ((j2 ^ j10) >= 0 || (j9 ^ j2) < 0) {
                return j10;
            }
            return Long.MAX_VALUE;
        }
        long j11 = j + 1;
        if (j11 != 1) {
            if (j11 != 0) {
                long j12 = j11 * 1000;
                if (j12 / 1000 != j11) {
                    return Long.MIN_VALUE;
                }
                j2 = j12;
            } else {
                j2 = 0;
            }
        }
        long j13 = (this.nanosecondsOfSecond / 1000000) - 1000;
        long j14 = j2 + j13;
        if ((j2 ^ j14) >= 0 || (j13 ^ j2) < 0) {
            return j14;
        }
        return Long.MIN_VALUE;
    }

    public String toString() {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        long epochSeconds = getEpochSeconds();
        long j = epochSeconds / 86400;
        long j2 = 0;
        if ((epochSeconds ^ 86400) < 0 && j * 86400 != epochSeconds) {
            j--;
        }
        long j3 = epochSeconds % 86400;
        int i3 = (int) (j3 + (86400 & (((j3 ^ 86400) & ((-j3) | j3)) >> 63)));
        long j9 = (j + ((long) 719528)) - ((long) 60);
        if (j9 < 0) {
            long j10 = 146097;
            long j11 = ((j9 + 1) / j10) - 1;
            j2 = ((long) 400) * j11;
            j9 += (-j11) * j10;
        }
        long j12 = 400;
        long j13 = ((j12 * j9) + ((long) 591)) / ((long) 146097);
        long j14 = 365;
        long j15 = 4;
        long j16 = 100;
        long j17 = j9 - ((j13 / j12) + (((j13 / j15) + (j14 * j13)) - (j13 / j16)));
        if (j17 < 0) {
            j13--;
            j17 = j9 - ((j13 / j12) + (((j13 / j15) + (j14 * j13)) - (j13 / j16)));
        }
        int i10 = (int) j17;
        int i11 = ((i10 * 5) + 2) / Opcodes.IFEQ;
        int i12 = ((i11 + 2) % 12) + 1;
        int i13 = (i10 - (((i11 * ErrorCode.ERROR_CODE_ONLINEFAIL) + 5) / 10)) + 1;
        int i14 = (int) (j13 + j2 + ((long) (i11 / 10)));
        int i15 = i3 / 3600;
        int i16 = i3 - (i15 * 3600);
        int i17 = i16 / 60;
        int i18 = i16 - (i17 * 60);
        int nanosecondsOfSecond = getNanosecondsOfSecond();
        int i19 = 0;
        if (Math.abs(i14) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (i14 >= 0) {
                sb3.append(i14 + LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                h.f(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(i14 - LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                h.f(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (i14 >= 10000) {
                sb2.append('+');
            }
            sb2.append(i14);
        }
        sb2.append(Soundex.SILENT_MARKER);
        e.c(sb2, sb2, i12);
        sb2.append(Soundex.SILENT_MARKER);
        e.c(sb2, sb2, i13);
        sb2.append('T');
        e.c(sb2, sb2, i15);
        sb2.append(':');
        e.c(sb2, sb2, i17);
        sb2.append(':');
        e.c(sb2, sb2, i18);
        if (nanosecondsOfSecond != 0) {
            sb2.append('.');
            while (true) {
                int i20 = i19 + 1;
                iArr = e.f35034a;
                if (nanosecondsOfSecond % iArr[i20] != 0) {
                    break;
                }
                i19 = i20;
            }
            int i21 = i19 - (i19 % 3);
            String strValueOf = String.valueOf((nanosecondsOfSecond / iArr[i21]) + iArr[9 - i21]);
            h.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            h.f(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant other) {
        int i3;
        h.g(other, "other");
        long j = this.epochSeconds;
        long j2 = other.epochSeconds;
        if (j < j2) {
            i3 = -1;
        } else {
            i3 = j == j2 ? 0 : 1;
        }
        return i3 != 0 ? i3 : h.i(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }
}
