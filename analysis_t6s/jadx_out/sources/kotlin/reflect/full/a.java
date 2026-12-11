package kotlin.reflect.full;

import D1.e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.N0;
import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.r;
import androidx.compose.ui.o;
import androidx.emoji2.text.flatbuffer.b;
import com.google.zxing.NotFoundException;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiisolate.c;
import io.mimi.sdk.core.model.tests.MimiTestResultData;
import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.C;
import kotlin.collections.E;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2135y;
import kotlinx.coroutines.x0;
import p119ic.i;
import p177nc.g;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f33916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f33917b;

    public static final AbstractC2037w A(Q q3) {
        Object obj;
        List upperBounds = q3.getUpperBounds();
        h.f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = q3.getUpperBounds();
        h.f(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1966g interfaceC1966gA = ((AbstractC2037w) next).s().a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            if (interfaceC1964e != null && interfaceC1964e.getKind() != ClassKind.INTERFACE && interfaceC1964e.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC2037w abstractC2037w = (AbstractC2037w) obj;
        if (abstractC2037w != null) {
            return abstractC2037w;
        }
        List upperBounds3 = q3.getUpperBounds();
        h.f(upperBounds3, "getUpperBounds(...)");
        Object objC0 = s.C0(upperBounds3);
        h.f(objC0, "first(...)");
        return (AbstractC2037w) objC0;
    }

    public static Pair B(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int i3 = inputStream.read() & 255;
        int i10 = inputStream.read() & 255;
        int i11 = inputStream.read() & 255;
        if (i3 != 157 || i10 != 1 || i11 != 42) {
            return null;
        }
        return new Pair(Integer.valueOf((inputStream.read() & 255) | ((inputStream.read() & 255) << 8)), Integer.valueOf(((inputStream.read() & 255) << 8) | (inputStream.read() & 255)));
    }

    public static Pair C(InputStream inputStream) throws IOException {
        x(inputStream);
        if ((inputStream.read() & 255) != 47) {
            return null;
        }
        int i3 = inputStream.read() & 255;
        int i10 = inputStream.read();
        return new Pair(Integer.valueOf((i3 | ((i10 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((i10 & 192) >> 6)) + 1));
    }

    public static final boolean D(Q typeParameter, K k, Set set) {
        h.g(typeParameter, "typeParameter");
        List<AbstractC2037w> upperBounds = typeParameter.getUpperBounds();
        h.f(upperBounds, "getUpperBounds(...)");
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (AbstractC2037w abstractC2037w : upperBounds) {
            h.d(abstractC2037w);
            if (o(abstractC2037w, typeParameter.l().s(), set) && (k == null || h.b(abstractC2037w.s(), k))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean E(Q q3, K k, int i3) {
        if ((i3 & 2) != 0) {
            k = null;
        }
        return D(q3, k, null);
    }

    public static boolean F(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    public static final List G(MimiTestResultData mimiTestResultData) {
        h.g(mimiTestResultData, "<this>");
        ArrayList arrayListG1 = s.g1(mimiTestResultData.getWarnings());
        MimiTestResultIssue error = mimiTestResultData.getError();
        if (error != null) {
            arrayListG1.add(0, error);
        }
        return s.e1(arrayListG1);
    }

    public static List H(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        h.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static final Pair I(L7.c cVar) {
        return new Pair(cVar.getEventName(), E.L(new Pair("registrationName", cVar.m())));
    }

    public static final W J(AbstractC2037w abstractC2037w) {
        h.g(abstractC2037w, "<this>");
        W wG = U.g(abstractC2037w, true);
        h.f(wG, "makeNullable(...)");
        return wG;
    }

    public static final boolean K(int i3, Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        return number != null && number.intValue() == i3;
    }

    public static final CallableMemberDescriptor$Kind L(ProtoBuf$MemberKind protoBuf$MemberKind) {
        int i3 = protoBuf$MemberKind == null ? -1 : A.f34643a[protoBuf$MemberKind.ordinal()];
        if (i3 == 1) {
            return CallableMemberDescriptor$Kind.DECLARATION;
        }
        if (i3 == 2) {
            return CallableMemberDescriptor$Kind.FAKE_OVERRIDE;
        }
        if (i3 != 3) {
            return i3 != 4 ? CallableMemberDescriptor$Kind.DECLARATION : CallableMemberDescriptor$Kind.SYNTHESIZED;
        }
        return CallableMemberDescriptor$Kind.DELEGATION;
    }

    public static final long M(int i3, int i10, long j) {
        int iK = T.a.k(j) + i3;
        if (iK < 0) {
            iK = 0;
        }
        int i11 = T.a.i(j);
        if (i11 != Integer.MAX_VALUE && (i11 = i11 + i3) < 0) {
            i11 = 0;
        }
        int iJ = T.a.j(j) + i10;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = T.a.h(j);
        return a(iK, i11, iJ, (iH == Integer.MAX_VALUE || (iH = iH + i10) >= 0) ? iH : 0);
    }

    public static /* synthetic */ long N(int i3, int i10, int i11, long j) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return M(i3, i10, j);
    }

    public static b O(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i3 = byteBufferDuplicate.getShort() & 65535;
        if (i3 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i10 = 0;
        while (true) {
            if (i10 >= i3) {
                j = -1;
                break;
            }
            int i11 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i12 = 0; i12 < j2; i12++) {
                int i13 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i13 || 1701669481 == i13) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    b bVar = new b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f12731d = byteBufferDuplicate;
                    bVar.f12729a = iPosition;
                    int i14 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f12730b = i14;
                    bVar.c = ((ByteBuffer) bVar.f12731d).getShort(i14);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static byte[] P(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i3 = inputStream.read(bArr, 0, 4096);
            if (i3 < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    public static Cc.a Q(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        i iVar = new i(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(u.h0(iVar));
        Iterator it = iVar.iterator();
        while (((p119ic.h) it).c) {
            ((C) it).nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrD1 = s.d1(arrayList);
        return new Cc.a(Arrays.copyOf(iArrD1, iArrD1.length));
    }

    public static int R(InputStream inputStream, byte[] bArr, int i3) throws IOException {
        int i10 = 0;
        while (i10 < i3) {
            int i11 = inputStream.read(bArr, i10, i3 - i10);
            if (i11 < 0) {
                break;
            }
            i10 += i11;
        }
        return i10;
    }

    public static final AbstractC2037w S(AbstractC2037w abstractC2037w, g gVar) {
        return (abstractC2037w.getAnnotations().isEmpty() && gVar.isEmpty()) ? abstractC2037w : abstractC2037w.w().B(AbstractC2018c.r(abstractC2037w.r(), gVar));
    }

    public static final W T(AbstractC2037w abstractC2037w) {
        kotlin.reflect.jvm.internal.impl.types.A a2;
        W wQ;
        h.g(abstractC2037w, "<this>");
        W w = abstractC2037w.w();
        if (w instanceof AbstractC2032q) {
            AbstractC2032q abstractC2032q = (AbstractC2032q) w;
            kotlin.reflect.jvm.internal.impl.types.A aQ = abstractC2032q.f34890b;
            if (!aQ.s().getParameters().isEmpty() && aQ.s().a() != null) {
                List parameters = aQ.s().getParameters();
                h.f(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(u.h0(parameters));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new F((Q) it.next()));
                }
                aQ = AbstractC2018c.q(aQ, arrayList, null, 2);
            }
            kotlin.reflect.jvm.internal.impl.types.A aQ2 = abstractC2032q.c;
            if (!aQ2.s().getParameters().isEmpty() && aQ2.s().a() != null) {
                List parameters2 = aQ2.s().getParameters();
                h.f(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(u.h0(parameters2));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new F((Q) it2.next()));
                }
                aQ2 = AbstractC2018c.q(aQ2, arrayList2, null, 2);
            }
            wQ = AbstractC2018c.e(aQ, aQ2);
        } else {
            if (!(w instanceof kotlin.reflect.jvm.internal.impl.types.A)) {
                throw new NoWhenBranchMatchedException();
            }
            a2 = (kotlin.reflect.jvm.internal.impl.types.A) w;
            if (!a2.s().getParameters().isEmpty() && a2.s().a() != null) {
                wQ = a2;
                wQ = a2;
                List parameters3 = a2.s().getParameters();
                h.f(parameters3, "getParameters(...)");
                ArrayList arrayList3 = new ArrayList(u.h0(parameters3));
                Iterator it3 = parameters3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new F((Q) it3.next()));
                }
                wQ = AbstractC2018c.q(a2, arrayList3, null, 2);
            }
        }
        wQ = a2;
        wQ = a2;
        wQ = a2;
        return AbstractC2018c.h(wQ, w);
    }

    public static x0 U(B b10, Function2 function2) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart start = CoroutineStart.DEFAULT;
        h.g(b10, "<this>");
        h.g(coroutineContext, "coroutineContext");
        h.g(start, "start");
        com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(25);
        C2134x c2134x = C2134x.f35417a;
        coil.h hVar = new coil.h(bVar);
        InterfaceC2135y interfaceC2135y = (InterfaceC2135y) coroutineContext.get(c2134x);
        if (interfaceC2135y != null) {
            hVar = new coil.h(new InterfaceC2135y[]{interfaceC2135y, hVar});
        }
        return D.z(b10, coroutineContext.plus(hVar), start, function2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e2 A[SYNTHETIC] */
    public static p208q5.b V(p208q5.b bVar, int i3, int i10, p208q5.e eVar) throws NotFoundException {
        int i11 = i10;
        if (i3 <= 0 || i11 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        p208q5.b bVar2 = new p208q5.b(i3, i11);
        int i12 = i3 * 2;
        float[] fArr = new float[i12];
        int i13 = 0;
        while (i13 < i11) {
            float f10 = i13 + 0.5f;
            for (int i14 = 0; i14 < i12; i14 += 2) {
                fArr[i14] = (i14 / 2) + 0.5f;
                fArr[i14 + 1] = f10;
            }
            float f11 = eVar.f37416a;
            float f12 = eVar.f37417b;
            float f13 = eVar.c;
            float f14 = eVar.f37418d;
            float f15 = eVar.f37419e;
            float f16 = eVar.f37420f;
            float f17 = eVar.f37421g;
            float f18 = eVar.f37422h;
            float f19 = eVar.f37423i;
            int i15 = i12 - 1;
            for (int i16 = 0; i16 < i15; i16 += 2) {
                float f20 = fArr[i16];
                int i17 = i16 + 1;
                float f21 = fArr[i17];
                float f22 = (f16 * f21) + (f13 * f20) + f19;
                fArr[i16] = (((f14 * f21) + (f11 * f20)) + f17) / f22;
                fArr[i17] = (((f21 * f15) + (f20 * f12)) + f18) / f22;
            }
            int i18 = bVar.f37401a;
            int i19 = bVar.f37402b;
            boolean z10 = true;
            for (int i20 = 0; i20 < i15 && z10; i20 += 2) {
                int i21 = (int) fArr[i20];
                int i22 = i20 + 1;
                int i23 = (int) fArr[i22];
                if (i21 < -1 || i21 > i18 || i23 < -1 || i23 > i19) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (i21 == -1) {
                    fArr[i20] = 0.0f;
                } else {
                    if (i21 == i18) {
                        fArr[i20] = i18 - 1;
                    } else {
                        z10 = false;
                    }
                    if (i23 == -1) {
                        fArr[i22] = 0.0f;
                    } else {
                        if (i23 == i19) {
                            fArr[i22] = i19 - 1;
                        }
                    }
                    z10 = true;
                }
                z10 = true;
                if (i23 == -1) {
                    fArr[i22] = 0.0f;
                } else {
                    if (i23 == i19) {
                        fArr[i22] = i19 - 1;
                    }
                }
                z10 = true;
            }
            boolean z11 = true;
            for (int i24 = i12 - 2; i24 >= 0 && z11; i24 -= 2) {
                int i25 = (int) fArr[i24];
                int i26 = i24 + 1;
                int i27 = (int) fArr[i26];
                if (i25 < -1 || i25 > i18 || i27 < -1 || i27 > i19) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (i25 == -1) {
                    fArr[i24] = 0.0f;
                } else {
                    if (i25 == i18) {
                        fArr[i24] = i18 - 1;
                    } else {
                        z11 = false;
                    }
                    if (i27 == -1) {
                        fArr[i26] = 0.0f;
                    } else {
                        if (i27 == i19) {
                            fArr[i26] = i19 - 1;
                        }
                    }
                    z11 = true;
                }
                z11 = true;
                if (i27 == -1) {
                    fArr[i26] = 0.0f;
                } else {
                    if (i27 == i19) {
                        fArr[i26] = i19 - 1;
                    }
                }
                z11 = true;
            }
            for (int i28 = 0; i28 < i12; i28 += 2) {
                try {
                    if (bVar.c((int) fArr[i28], (int) fArr[i28 + 1])) {
                        bVar2.i(i28 / 2, i13);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            i13++;
            i11 = i10;
        }
        return bVar2;
    }

    public static void W(Function2 function2, Object obj, Continuation continuation) {
        try {
            kotlinx.coroutines.internal.a.h(Result.m708constructorimpl(m.f33901a), J.c.J(J.c.r(function2, obj, continuation)));
        } catch (Throwable th) {
            continuation.resumeWith(Result.m708constructorimpl(f.a(th)));
            throw th;
        }
    }

    public static final long a(int i3, int i10, int i11, int i12) {
        if (i10 < i3) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= than minWidth(" + i3 + ')').toString());
        }
        if (i12 >= i11) {
            if (i3 < 0 || i11 < 0) {
                throw new IllegalArgumentException(d1.l(i3, i11, "minWidth(", ") and minHeight(", ") must be >= 0").toString());
            }
            return d.b(i3, i10, i11, i12);
        }
        throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= than minHeight(" + i11 + ')').toString());
    }

    public static /* synthetic */ long b(int i3, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return a(0, i3, 0, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean c(androidx.compose.ui.draganddrop.d dVar, long j) {
        if (!((o) dVar).f11757a.f11766m) {
            return false;
        }
        r rVar = (r) androidx.compose.ui.node.E.z(dVar).f11577z.c;
        if (!rVar.f11745I.f11766m) {
            return false;
        }
        long j2 = rVar.c;
        long jO = AbstractC0760q.o(rVar);
        float fD = F.c.d(jO);
        float fE = F.c.e(jO);
        float f10 = ((int) (j2 >> 32)) + fD;
        float f11 = ((int) (j2 & 4294967295L)) + fE;
        float fD2 = F.c.d(j);
        if (fD > fD2 || fD2 > f10) {
            return false;
        }
        float fE2 = F.c.e(j);
        return fE <= fE2 && fE2 <= f11;
    }

    public static final Integer d(String str) {
        String string;
        if (str == null || (string = q.l1(q.e1(':', str, "")).toString()) == null) {
            return null;
        }
        return x.w0(string);
    }

    public static final com.ugreen.aiaudio.contract.E e(Integer num, String str) {
        return new com.ugreen.aiaudio.contract.E(new C1471u(num != null ? num.toString() : null, str));
    }

    public static final int f(int i3, int i10, int i11) {
        return Math.min(Math.max(0, i11 - i3), i10);
    }

    public static final F g(AbstractC2037w abstractC2037w) {
        h.g(abstractC2037w, "<this>");
        return new F(abstractC2037w);
    }

    public static final void h(int i3, int i10, int i11, int i12, int i13) {
        p242t2.g.c(i12 >= 0, "count (%d) ! >= 0", Integer.valueOf(i12));
        p242t2.g.c(i3 >= 0, "offset (%d) ! >= 0", Integer.valueOf(i3));
        p242t2.g.c(i11 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i11));
        p242t2.g.c(i3 + i12 <= i13, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i3), Integer.valueOf(i12), Integer.valueOf(i13));
        p242t2.g.c(i11 + i12 <= i10, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i10));
    }

    public static void i(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("'", str, "' must consist of exactly 2 (non-null) values"));
        }
    }

    public static boolean j(String str, byte[] bArr) {
        if (bArr.length == str.length()) {
            Iterable iVar = new i(0, bArr.length - 1, 1);
            if (!(iVar instanceof Collection) || !((Collection) iVar).isEmpty()) {
                Iterator it = iVar.iterator();
                while (((p119ic.h) it).c) {
                    int iNextInt = ((C) it).nextInt();
                    if (((byte) str.charAt(iNextInt)) != bArr[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final long k(long j, long j2) {
        return F0.a.a(p000a.a.p((int) (j2 >> 32), T.a.k(j), T.a.i(j)), p000a.a.p((int) (j2 & 4294967295L), T.a.j(j), T.a.h(j)));
    }

    public static final long l(long j, long j2) {
        return a(p000a.a.p(T.a.k(j2), T.a.k(j), T.a.i(j)), p000a.a.p(T.a.i(j2), T.a.k(j), T.a.i(j)), p000a.a.p(T.a.j(j2), T.a.j(j), T.a.h(j)), p000a.a.p(T.a.h(j2), T.a.j(j), T.a.h(j)));
    }

    public static final int m(int i3, long j) {
        return p000a.a.p(i3, T.a.j(j), T.a.h(j));
    }

    public static final int n(int i3, long j) {
        return p000a.a.p(i3, T.a.k(j), T.a.i(j));
    }

    public static final boolean o(AbstractC2037w abstractC2037w, K k, Set set) {
        boolean zO;
        if (h.b(abstractC2037w.s(), k)) {
            return true;
        }
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        InterfaceC1967h interfaceC1967h = interfaceC1966gA instanceof InterfaceC1967h ? (InterfaceC1967h) interfaceC1966gA : null;
        List listN = interfaceC1967h != null ? interfaceC1967h.n() : null;
        Iterable iterableK1 = s.k1(abstractC2037w.p());
        if (!(iterableK1 instanceof Collection) || !((Collection) iterableK1).isEmpty()) {
            Iterator it = iterableK1.iterator();
            do {
                kotlin.collections.B b10 = (kotlin.collections.B) it;
                if (b10.f33829b.hasNext()) {
                    kotlin.collections.A a2 = (kotlin.collections.A) b10.next();
                    int i3 = a2.f33826a;
                    N n6 = (N) a2.f33827b;
                    Q q3 = listN != null ? (Q) s.F0(i3, listN) : null;
                    if ((q3 == null || set == null || !set.contains(q3)) && !n6.c()) {
                        AbstractC2037w abstractC2037wB = n6.b();
                        h.f(abstractC2037wB, "getType(...)");
                        zO = o(abstractC2037wB, k, set);
                    } else {
                        zO = false;
                    }
                }
            } while (!zO);
            return true;
        }
        return false;
    }

    public static ListBuilder p() {
        return new ListBuilder(0, 1, null);
    }

    public static final F q(AbstractC2037w type, Variance projectionKind, Q q3) {
        h.g(type, "type");
        h.g(projectionKind, "projectionKind");
        if ((q3 != null ? q3.F() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new F(type, projectionKind);
    }

    public static final C1972m r(ProtoBuf$Visibility protoBuf$Visibility) {
        switch (protoBuf$Visibility == null ? -1 : A.f34644b[protoBuf$Visibility.ordinal()]) {
            case 1:
                C1972m INTERNAL = AbstractC1973n.f34074d;
                h.f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C1972m PRIVATE = AbstractC1973n.f34072a;
                h.f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C1972m PRIVATE_TO_THIS = AbstractC1973n.f34073b;
                h.f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C1972m PROTECTED = AbstractC1973n.c;
                h.f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C1972m PUBLIC = AbstractC1973n.f34075e;
                h.f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C1972m LOCAL = AbstractC1973n.f34076f;
                h.f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C1972m PRIVATE2 = AbstractC1973n.f34072a;
                h.f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final void s(AbstractC2037w abstractC2037w, kotlin.reflect.jvm.internal.impl.types.A a2, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA instanceof Q) {
            if (!h.b(abstractC2037w.s(), a2.s())) {
                linkedHashSet.add(interfaceC1966gA);
                return;
            }
            for (AbstractC2037w abstractC2037w2 : ((Q) interfaceC1966gA).getUpperBounds()) {
                h.d(abstractC2037w2);
                s(abstractC2037w2, a2, linkedHashSet, set);
            }
            return;
        }
        InterfaceC1966g interfaceC1966gA2 = abstractC2037w.s().a();
        InterfaceC1967h interfaceC1967h = interfaceC1966gA2 instanceof InterfaceC1967h ? (InterfaceC1967h) interfaceC1966gA2 : null;
        List listN = interfaceC1967h != null ? interfaceC1967h.n() : null;
        int i3 = 0;
        for (N n6 : abstractC2037w.p()) {
            int i10 = i3 + 1;
            Q q3 = listN != null ? (Q) s.F0(i3, listN) : null;
            if ((q3 == null || set == null || !set.contains(q3)) && !n6.c() && !s.x0(n6.b().s().a(), linkedHashSet) && !h.b(n6.b().s(), a2.s())) {
                AbstractC2037w abstractC2037wB = n6.b();
                h.f(abstractC2037wB, "getType(...)");
                s(abstractC2037wB, a2, linkedHashSet, set);
            }
            i3 = i10;
        }
    }

    public static final String t(Context context) {
        h.g(context, "<this>");
        if (context.getApplicationInfo().labelRes != 0) {
            return context.getString(context.getApplicationInfo().labelRes);
        }
        if (context.getApplicationInfo().nonLocalizedLabel != null) {
            return context.getApplicationInfo().nonLocalizedLabel.toString();
        }
        return null;
    }

    public static final p152lc.i u(AbstractC2037w abstractC2037w) {
        h.g(abstractC2037w, "<this>");
        p152lc.i iVarF = abstractC2037w.s().f();
        h.f(iVarF, "getBuiltIns(...)");
        return iVarF;
    }

    public static Drawable v(int i3, Context context) {
        return N0.b().c(i3, context);
    }

    public static String w(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append((char) (b10 & 65535));
        }
        String string = sb2.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static void x(InputStream inputStream) throws IOException {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    public static float y(MotionEvent event, boolean z10) {
        h.g(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!z10) {
            int pointerCount = event.getPointerCount();
            int i3 = pointerCount - 1;
            if (i3 == actionIndex) {
                i3 = pointerCount - 2;
            }
            return event.getX(i3);
        }
        int pointerCount2 = event.getPointerCount();
        float x = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < pointerCount2; i11++) {
            if (i11 != actionIndex) {
                i10++;
                x = event.getX(i11) + x;
            }
        }
        return x / i10;
    }

    public static float z(MotionEvent event, boolean z10) {
        h.g(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!z10) {
            int pointerCount = event.getPointerCount();
            int i3 = pointerCount - 1;
            if (i3 == actionIndex) {
                i3 = pointerCount - 2;
            }
            return event.getY(i3);
        }
        int pointerCount2 = event.getPointerCount();
        float y6 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < pointerCount2; i11++) {
            if (i11 != actionIndex) {
                i10++;
                y6 = event.getY(i11) + y6;
            }
        }
        return y6 / i10;
    }
}
