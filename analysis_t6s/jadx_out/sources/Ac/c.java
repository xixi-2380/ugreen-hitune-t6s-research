package Ac;

import R1.B;
import R1.C0246c;
import R1.s;
import R1.x;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.res.TypedArray;
import androidx.compose.foundation.text.o;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.T;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;
import com.polidea.rxandroidble3.internal.BleIllegalOperationException;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.r;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC2010a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C2012c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.w;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p071f2.n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.K;
import p130jd.Y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements r, D1.g, Mc.d, s, InterfaceC2015f, p177nc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f158b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f157a = i3;
        this.f158b = obj;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 1 || i3 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2) ? 2 : 3];
        if (i3 == 1 || i3 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i3 == 1) {
            objArr[1] = "getType";
        } else if (i3 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i3 != 1 && i3 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void U0(int i3) {
        String str = i3 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 1 ? 3 : 2];
        if (i3 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i3 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i3 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public static void t1(StringBuilder sb2, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append('\n');
        }
        sb2.append(str);
    }

    public static void u1(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String str : strArr) {
                t1(sb2, str);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public ArrayList A(ProtoBuf$TypeParameter proto, Dc.f nameResolver) {
        h.g(proto, "proto");
        h.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.getExtension(((Nc.a) this.f158b).f3847l);
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List B(L5.a aVar, ProtoBuf$Property protoBuf$Property) {
        ((Nc.a) this.f158b).getClass();
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList = new ArrayList(u.h0(emptyList));
        Iterator<E> it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) aVar.f3200b));
        }
        return arrayList;
    }

    @Override // R1.s
    public R1.r C(x xVar) {
        return new C0246c((B) this.f158b, 2);
    }

    public abstract void C1(TypeVariable typeVariable);

    public abstract void D1(WildcardType wildcardType);

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public ArrayList G(w container) {
        h.g(container, "container");
        Iterable iterable = (List) container.f34792e.getExtension(((Nc.a) this.f158b).c);
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) container.f3200b));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List J(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind) {
        Nc.a aVar2 = (Nc.a) this.f158b;
        h.g(kind, "kind");
        if (extendableMessage instanceof ProtoBuf$Function) {
            aVar2.getClass();
        } else {
            if (!(extendableMessage instanceof ProtoBuf$Property)) {
                throw new IllegalStateException(("Unknown message: " + extendableMessage).toString());
            }
            int i3 = AbstractC2010a.f34657a[kind.ordinal()];
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            aVar2.getClass();
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList = new ArrayList(u.h0(emptyList));
        Iterator<E> it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) aVar.f3200b));
        }
        return arrayList;
    }

    @Override // D1.g
    public List P0() {
        return (List) this.f158b;
    }

    @Override // D1.g
    public boolean R0() {
        List list = (List) this.f158b;
        return list.isEmpty() || (list.size() == 1 && ((J1.a) list.get(0)).c());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List T(L5.a container, ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        h.g(container, "container");
        Iterable iterable = (List) protoBuf$EnumEntry.getExtension(((Nc.a) this.f158b).f3845h);
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) container.f3200b));
        }
        return arrayList;
    }

    public p277x3.c V0() {
        p277x3.c cVar = (p277x3.c) this.f158b;
        int[] iArr = cVar.f38371b;
        int i3 = cVar.f38374f;
        if (i3 != 1) {
            int i10 = cVar.f38373e;
            iArr[0] = i10;
            int i11 = cVar.f38372d;
            iArr[1] = i11;
            iArr[2] = i11;
            iArr[3] = i10;
        } else {
            int i12 = cVar.f38372d;
            iArr[0] = i12;
            iArr[1] = i12;
            int i13 = cVar.f38373e;
            iArr[2] = i13;
            iArr[3] = i13;
        }
        float[] fArr = cVar.f38370a;
        if (i3 != 1) {
            fArr[0] = Math.max(((1.0f - cVar.k) - cVar.f38378l) / 2.0f, CropImageView.DEFAULT_ASPECT_RATIO);
            fArr[1] = Math.max(((1.0f - cVar.k) - 0.001f) / 2.0f, CropImageView.DEFAULT_ASPECT_RATIO);
            fArr[2] = Math.min(((cVar.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((cVar.k + 1.0f) + cVar.f38378l) / 2.0f, 1.0f);
            return cVar;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(cVar.k, 1.0f);
        fArr[2] = Math.min(cVar.k + cVar.f38378l, 1.0f);
        fArr[3] = 1.0f;
        return cVar;
    }

    public void W0(AbstractC1924t abstractC1924t) {
        if (!((Class) this.f158b).isInstance(abstractC1924t)) {
            throw new IllegalStateException("unexpected object: ".concat(abstractC1924t.getClass().getName()));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public q X(kotlin.reflect.jvm.internal.impl.name.b bVar) {
        return null;
    }

    public c X0(TypedArray typedArray) {
        p277x3.c cVar = (p277x3.c) this.f158b;
        if (typedArray.hasValue(3)) {
            cVar.f38380n = typedArray.getBoolean(3, cVar.f38380n);
        }
        if (typedArray.hasValue(0)) {
            cVar.f38381o = typedArray.getBoolean(0, cVar.f38381o);
        }
        if (typedArray.hasValue(1)) {
            cVar.f38373e = (((int) (Math.min(1.0f, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, typedArray.getFloat(1, 0.3f))) * 255.0f)) << 24) | (cVar.f38373e & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
        }
        if (typedArray.hasValue(11)) {
            cVar.f38372d = (((int) (Math.min(1.0f, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (16777215 & cVar.f38372d);
        }
        if (typedArray.hasValue(7)) {
            long j = typedArray.getInt(7, (int) cVar.f38385s);
            if (j < 0) {
                throw new IllegalArgumentException(o.i(j, "Given a negative duration: "));
            }
            cVar.f38385s = j;
        }
        if (typedArray.hasValue(14)) {
            cVar.f38383q = typedArray.getInt(14, cVar.f38383q);
        }
        if (typedArray.hasValue(15)) {
            long j2 = typedArray.getInt(15, (int) cVar.f38386t);
            if (j2 < 0) {
                throw new IllegalArgumentException(o.i(j2, "Given a negative repeat delay: "));
            }
            cVar.f38386t = j2;
        }
        if (typedArray.hasValue(16)) {
            cVar.f38384r = typedArray.getInt(16, cVar.f38384r);
        }
        if (typedArray.hasValue(5)) {
            int i3 = typedArray.getInt(5, cVar.c);
            if (i3 == 1) {
                cVar.c = 1;
            } else if (i3 == 2) {
                cVar.c = 2;
            } else if (i3 != 3) {
                cVar.c = 0;
            } else {
                cVar.c = 3;
            }
        }
        if (typedArray.hasValue(17)) {
            if (typedArray.getInt(17, cVar.f38374f) != 1) {
                cVar.f38374f = 0;
            } else {
                cVar.f38374f = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            float f10 = typedArray.getFloat(6, cVar.f38378l);
            if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new IllegalArgumentException("Given invalid dropoff value: " + f10);
            }
            cVar.f38378l = f10;
        }
        if (typedArray.hasValue(9)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(9, cVar.f38375g);
            if (dimensionPixelSize < 0) {
                throw new IllegalArgumentException(p167n.B.b(dimensionPixelSize, "Given invalid width: "));
            }
            cVar.f38375g = dimensionPixelSize;
        }
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, cVar.f38376h);
            if (dimensionPixelSize2 < 0) {
                throw new IllegalArgumentException(p167n.B.b(dimensionPixelSize2, "Given invalid height: "));
            }
            cVar.f38376h = dimensionPixelSize2;
        }
        if (typedArray.hasValue(13)) {
            float f11 = typedArray.getFloat(13, cVar.k);
            if (f11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new IllegalArgumentException("Given invalid intensity value: " + f11);
            }
            cVar.k = f11;
        }
        if (typedArray.hasValue(19)) {
            float f12 = typedArray.getFloat(19, cVar.f38377i);
            if (f12 < CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new IllegalArgumentException("Given invalid width ratio: " + f12);
            }
            cVar.f38377i = f12;
        }
        if (typedArray.hasValue(10)) {
            float f13 = typedArray.getFloat(10, cVar.j);
            if (f13 < CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new IllegalArgumentException("Given invalid height ratio: " + f13);
            }
            cVar.j = f13;
        }
        if (typedArray.hasValue(18)) {
            cVar.f38379m = typedArray.getFloat(18, cVar.f38379m);
        }
        return m1();
    }

    public AbstractC1924t Y0(byte[] bArr) throws IOException {
        AbstractC1924t abstractC1924tP = AbstractC1924t.p(bArr);
        W0(abstractC1924tP);
        return abstractC1924tP;
    }

    public AbstractC1924t Z0(AbstractC1927w abstractC1927w) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public AbstractC1924t a1(Y y6) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    public abstract long b1();

    public AbstractC1924t c1(K k, boolean z10) {
        if (128 != k.f33630b) {
            throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
        }
        AbstractC1924t abstractC1924tT = k.t(z10, this);
        W0(abstractC1924tT);
        return abstractC1924tT;
    }

    public abstract int d1();

    public abstract int e1();

    public boolean equals(Object obj) {
        switch (this.f157a) {
            case 12:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    public abstract int f1();

    public abstract long g1();

    @Override // p177nc.a
    public p177nc.g getAnnotations() {
        p177nc.g gVar = (p177nc.g) this.f158b;
        if (gVar != null) {
            return gVar;
        }
        U0(1);
        throw null;
    }

    @Override // Mc.d
    public AbstractC2037w getType() {
        AbstractC2037w abstractC2037w = (AbstractC2037w) this.f158b;
        if (abstractC2037w != null) {
            return abstractC2037w;
        }
        T0(1);
        throw null;
    }

    public abstract i0 h1();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public ArrayList i0(ProtoBuf$Type proto, Dc.f nameResolver) {
        h.g(proto, "proto");
        h.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.getExtension(((Nc.a) this.f158b).k);
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    public abstract int i1();

    public abstract String j1();

    public abstract int k1();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List l0(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind, int i3, ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        h.g(kind, "kind");
        Iterable iterable = (List) protoBuf$ValueParameter.getExtension(((Nc.a) this.f158b).j);
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) aVar.f3200b));
        }
        return arrayList;
    }

    public abstract void l1();

    public abstract c m1();

    public abstract long n1();

    public abstract BleIllegalOperationException o1(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3);

    public boolean p1() {
        int iE;
        i0 i0VarH1 = h1();
        if (i0VarH1.o()) {
            iE = -1;
        } else {
            int iI1 = i1();
            int iK1 = k1();
            if (iK1 == 1) {
                iK1 = 0;
            }
            l1();
            iE = i0VarH1.e(iI1, iK1, false);
        }
        return iE != -1;
    }

    public boolean q1() {
        int iK;
        i0 i0VarH1 = h1();
        if (i0VarH1.o()) {
            iK = -1;
        } else {
            int iI1 = i1();
            int iK1 = k1();
            if (iK1 == 1) {
                iK1 = 0;
            }
            l1();
            iK = i0VarH1.k(iI1, iK1, false);
        }
        return iK != -1;
    }

    public boolean r1() {
        i0 i0VarH1 = h1();
        return !i0VarH1.o() && i0VarH1.m(i1(), (h0) this.f158b, 0L).f20817g;
    }

    public abstract boolean s1();

    public String toString() {
        switch (this.f157a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.f158b;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            case 15:
                return j1();
            default:
                return super.toString();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void v0(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.f158b).add((String) obj);
        }
    }

    public void v1(com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f158b;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(hVar);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void visitEnd() {
        z1((String[]) ((ArrayList) this.f158b).toArray(new String[0]));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List w(L5.a aVar, ProtoBuf$Property protoBuf$Property) {
        ((Nc.a) this.f158b).getClass();
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList = new ArrayList(u.h0(emptyList));
        Iterator<E> it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) aVar.f3200b));
        }
        return arrayList;
    }

    public abstract void w1(Set set);

    public void x1(Type... typeArr) {
        HashSet hashSet = (HashSet) this.f158b;
        for (Type type : typeArr) {
            if (type != null && hashSet.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        C1((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        D1((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        B1((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        y1((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        A1((GenericArrayType) type);
                    }
                } catch (Throwable th) {
                    hashSet.remove(type);
                    throw th;
                }
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public List y(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind) {
        List list;
        Nc.a aVar2 = (Nc.a) this.f158b;
        h.g(kind, "kind");
        if (extendableMessage instanceof ProtoBuf$Constructor) {
            list = (List) ((ProtoBuf$Constructor) extendableMessage).getExtension(aVar2.f3840b);
        } else if (extendableMessage instanceof ProtoBuf$Function) {
            list = (List) ((ProtoBuf$Function) extendableMessage).getExtension(aVar2.f3841d);
        } else {
            if (!(extendableMessage instanceof ProtoBuf$Property)) {
                throw new IllegalStateException(("Unknown message: " + extendableMessage).toString());
            }
            int i3 = AbstractC2010a.f34657a[kind.ordinal()];
            if (i3 == 1) {
                list = (List) ((ProtoBuf$Property) extendableMessage).getExtension(aVar2.f3842e);
            } else if (i3 == 2) {
                list = (List) ((ProtoBuf$Property) extendableMessage).getExtension(aVar2.f3843f);
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((ProtoBuf$Property) extendableMessage).getExtension(aVar2.f3844g);
            }
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2012c) this).E1((ProtoBuf$Annotation) it.next(), (Dc.f) aVar.f3200b));
        }
        return arrayList;
    }

    public abstract void z1(String[] strArr);

    public c(Nc.a protocol) {
        this.f157a = 13;
        h.g(protocol, "protocol");
        this.f158b = protocol;
    }

    public c(p177nc.g gVar) {
        this.f157a = 14;
        if (gVar != null) {
            this.f158b = gVar;
        } else {
            U0(0);
            throw null;
        }
    }

    public c(AbstractC2037w abstractC2037w) {
        this.f157a = 2;
        if (abstractC2037w != null) {
            this.f158b = abstractC2037w;
        } else {
            T0(0);
            throw null;
        }
    }

    public c(int i3) {
        this.f157a = i3;
        switch (i3) {
            case 5:
                this.f158b = C0663c.J(Boolean.FALSE, T.f10671f);
                break;
            case 8:
                char[] cArr = n.f30308a;
                this.f158b = new ArrayDeque(20);
                break;
            case 9:
                this.f158b = new h0();
                break;
            case 10:
                this.f158b = new HashSet();
                break;
            case 16:
                this.f158b = new p277x3.c();
                break;
            case 17:
                break;
            default:
                this.f158b = new ArrayList();
                break;
        }
    }

    public c(String[] tables) {
        this.f157a = 7;
        h.g(tables, "tables");
        this.f158b = tables;
    }

    public void A1(GenericArrayType genericArrayType) {
    }

    public void B1(ParameterizedType parameterizedType) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void I0(kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
    }

    public void y1(Class cls) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void w0(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
    }
}
