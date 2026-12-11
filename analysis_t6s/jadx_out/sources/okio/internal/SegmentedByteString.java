package okio.internal;

import D0.c;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import okio.Buffer;
import okio.ByteString;
import okio.C2155SegmentedByteString;
import okio.Segment;
import p051dc.o;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"", "", TmpConstant.PROPERTY_VALUE, "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lokio/SegmentedByteString;", "pos", "segment", "(Lokio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "Lkotlin/m;", "action", "forEachSegment", "(Lokio/SegmentedByteString;Ldc/o;)V", "beginIndex", "endIndex", "(Lokio/SegmentedByteString;IILdc/o;)V", "Lokio/ByteString;", "commonSubstring", "(Lokio/SegmentedByteString;II)Lokio/ByteString;", "", "commonInternalGet", "(Lokio/SegmentedByteString;I)B", "commonGetSize", "(Lokio/SegmentedByteString;)I", "commonToByteArray", "(Lokio/SegmentedByteString;)[B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lokio/SegmentedByteString;Lokio/Buffer;II)V", "other", "otherOffset", "", "commonRangeEquals", "(Lokio/SegmentedByteString;ILokio/ByteString;II)Z", "(Lokio/SegmentedByteString;I[BII)Z", "target", "targetOffset", "commonCopyInto", "(Lokio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lokio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i3, int i10, int i11) {
        h.g(iArr, "<this>");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int i14 = iArr[i13];
            if (i14 < i3) {
                i10 = i13 + 1;
            } else {
                if (i14 <= i3) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return (-i10) - 1;
    }

    public static final void commonCopyInto(C2155SegmentedByteString c2155SegmentedByteString, int i3, byte[] target, int i10, int i11) {
        h.g(c2155SegmentedByteString, "<this>");
        h.g(target, "target");
        long j = i11;
        okio.SegmentedByteString.checkOffsetAndCount(c2155SegmentedByteString.size(), i3, j);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i10, j);
        int i12 = i11 + i3;
        int iSegment = segment(c2155SegmentedByteString, i3);
        while (i3 < i12) {
            int i13 = iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c2155SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i3;
            int i16 = (i3 - i13) + i15;
            p.g0(c2155SegmentedByteString.getSegments()[iSegment], i10, i16, target, i16 + iMin);
            i10 += iMin;
            i3 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C2155SegmentedByteString c2155SegmentedByteString, Object obj) {
        h.g(c2155SegmentedByteString, "<this>");
        if (obj == c2155SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c2155SegmentedByteString.size() && c2155SegmentedByteString.rangeEquals(0, byteString, 0, c2155SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C2155SegmentedByteString c2155SegmentedByteString) {
        h.g(c2155SegmentedByteString, "<this>");
        return c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(C2155SegmentedByteString c2155SegmentedByteString) {
        h.g(c2155SegmentedByteString, "<this>");
        int hashCode = c2155SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c2155SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i3 < length) {
            int i12 = c2155SegmentedByteString.getDirectory()[length + i3];
            int i13 = c2155SegmentedByteString.getDirectory()[i3];
            byte[] bArr = c2155SegmentedByteString.getSegments()[i3];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i3++;
            i11 = i13;
        }
        c2155SegmentedByteString.setHashCode$okio(i10);
        return i10;
    }

    public static final byte commonInternalGet(C2155SegmentedByteString c2155SegmentedByteString, int i3) {
        h.g(c2155SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length - 1], i3, 1L);
        int iSegment = segment(c2155SegmentedByteString, i3);
        return c2155SegmentedByteString.getSegments()[iSegment][(i3 - (iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1])) + c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C2155SegmentedByteString c2155SegmentedByteString, int i3, ByteString other, int i10, int i11) {
        h.g(c2155SegmentedByteString, "<this>");
        h.g(other, "other");
        if (i3 < 0 || i3 > c2155SegmentedByteString.size() - i11) {
            return false;
        }
        int i12 = i11 + i3;
        int iSegment = segment(c2155SegmentedByteString, i3);
        while (i3 < i12) {
            int i13 = iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c2155SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i3;
            if (!other.rangeEquals(i10, c2155SegmentedByteString.getSegments()[iSegment], (i3 - i13) + i15, iMin)) {
                return false;
            }
            i10 += iMin;
            i3 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C2155SegmentedByteString c2155SegmentedByteString, int i3, int i10) {
        h.g(c2155SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c2155SegmentedByteString, i10);
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "beginIndex=", " < 0").toString());
        }
        if (iResolveDefaultParameter > c2155SegmentedByteString.size()) {
            StringBuilder sbP = c.p(iResolveDefaultParameter, "endIndex=", " > length(");
            sbP.append(c2155SegmentedByteString.size());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        int i11 = iResolveDefaultParameter - i3;
        if (i11 < 0) {
            throw new IllegalArgumentException(d1.k(iResolveDefaultParameter, i3, "endIndex=", " < beginIndex=").toString());
        }
        if (i3 == 0 && iResolveDefaultParameter == c2155SegmentedByteString.size()) {
            return c2155SegmentedByteString;
        }
        if (i3 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c2155SegmentedByteString, i3);
        int iSegment2 = segment(c2155SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) p.n0(c2155SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i12 = iSegment;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(c2155SegmentedByteString.getDirectory()[i12] - i3, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + i12];
                if (i12 == iSegment2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iSegment != 0 ? c2155SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i3 - i15) + iArr[length];
        return new C2155SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C2155SegmentedByteString c2155SegmentedByteString) {
        h.g(c2155SegmentedByteString, "<this>");
        byte[] bArr = new byte[c2155SegmentedByteString.size()];
        int length = c2155SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i3 < length) {
            int i12 = c2155SegmentedByteString.getDirectory()[length + i3];
            int i13 = c2155SegmentedByteString.getDirectory()[i3];
            int i14 = i13 - i10;
            p.g0(c2155SegmentedByteString.getSegments()[i3], i11, i12, bArr, i12 + i14);
            i11 += i14;
            i3++;
            i10 = i13;
        }
        return bArr;
    }

    public static final void commonWrite(C2155SegmentedByteString c2155SegmentedByteString, Buffer buffer, int i3, int i10) {
        h.g(c2155SegmentedByteString, "<this>");
        h.g(buffer, "buffer");
        int i11 = i3 + i10;
        int iSegment = segment(c2155SegmentedByteString, i3);
        while (i3 < i11) {
            int i12 = iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1];
            int i13 = c2155SegmentedByteString.getDirectory()[iSegment] - i12;
            int i14 = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i3;
            int i15 = (i3 - i12) + i14;
            Segment segment = new Segment(c2155SegmentedByteString.getSegments()[iSegment], i15, i15 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                h.d(segment2);
                Segment segment3 = segment2.prev;
                h.d(segment3);
                segment3.push(segment);
            }
            i3 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i10));
    }

    public static final void forEachSegment(C2155SegmentedByteString c2155SegmentedByteString, o action) {
        h.g(c2155SegmentedByteString, "<this>");
        h.g(action, "action");
        int length = c2155SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i10 = 0;
        while (i3 < length) {
            int i11 = c2155SegmentedByteString.getDirectory()[length + i3];
            int i12 = c2155SegmentedByteString.getDirectory()[i3];
            action.invoke(c2155SegmentedByteString.getSegments()[i3], Integer.valueOf(i11), Integer.valueOf(i12 - i10));
            i3++;
            i10 = i12;
        }
    }

    public static final int segment(C2155SegmentedByteString c2155SegmentedByteString, int i3) {
        h.g(c2155SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c2155SegmentedByteString.getDirectory(), i3 + 1, 0, c2155SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C2155SegmentedByteString c2155SegmentedByteString, int i3, int i10, o oVar) {
        int iSegment = segment(c2155SegmentedByteString, i3);
        while (i3 < i10) {
            int i11 = iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1];
            int i12 = c2155SegmentedByteString.getDirectory()[iSegment] - i11;
            int i13 = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i3;
            oVar.invoke(c2155SegmentedByteString.getSegments()[iSegment], Integer.valueOf((i3 - i11) + i13), Integer.valueOf(iMin));
            i3 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C2155SegmentedByteString c2155SegmentedByteString, int i3, byte[] other, int i10, int i11) {
        h.g(c2155SegmentedByteString, "<this>");
        h.g(other, "other");
        if (i3 < 0 || i3 > c2155SegmentedByteString.size() - i11 || i10 < 0 || i10 > other.length - i11) {
            return false;
        }
        int i12 = i11 + i3;
        int iSegment = segment(c2155SegmentedByteString, i3);
        while (i3 < i12) {
            int i13 = iSegment == 0 ? 0 : c2155SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c2155SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c2155SegmentedByteString.getDirectory()[c2155SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i3;
            if (!okio.SegmentedByteString.arrayRangeEquals(c2155SegmentedByteString.getSegments()[iSegment], (i3 - i13) + i15, other, i10, iMin)) {
                return false;
            }
            i10 += iMin;
            i3 += iMin;
            iSegment++;
        }
        return true;
    }
}
