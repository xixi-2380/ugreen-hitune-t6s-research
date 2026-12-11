package B5;

import C4.AbstractC0166a;
import C4.v;
import C4.w;
import R3.e;
import R3.m;
import R3.o;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.lazy.layout.C0482e;
import androidx.compose.foundation.lazy.layout.q;
import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.runtime.collection.d;
import androidx.compose.ui.platform.Y;
import coil.request.k;
import coil.request.p;
import com.baidu.platform.comapi.map.MapController;
import com.google.android.exoplayer2.ParserException;
import com.google.common.base.C1158b;
import com.google.common.base.C1161e;
import com.google.common.base.z;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import org.bouncycastle.asn1.ASN1Exception;
import org.xmlpull.v1.XmlPullParserException;
import p081g0.c;
import p130jd.A;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1916k;
import p130jd.D;
import p130jd.E;
import p130jd.G;
import p130jd.H;
import p130jd.I;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.L;
import p130jd.i0;
import p130jd.k0;
import p130jd.n0;
import p130jd.p0;
import p130jd.q0;
import p130jd.r0;
import p130jd.u0;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e, p228s1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f320b;
    public Object c;

    public /* synthetic */ b(int i3, Serializable serializable, Object obj) {
        this.f320b = obj;
        this.f319a = i3;
        this.c = serializable;
    }

    public static b f(int i3, Resources.Theme theme, Resources resources) throws XmlPullParserException, IOException {
        int next;
        float f10;
        float f11;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new b(colorStateListB.getDefaultColor(), obj, colorStateListB);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayF = p081g0.b.f(resources, theme, attributeSetAsAttributeSet, p041d0.a.f29994d);
        float f12 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayF.getFloat(8, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayF.getFloat(9, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayF.getFloat(10, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayF.getFloat(11, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f16 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayF.getFloat(3, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f17 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayF.getFloat(4, CropImageView.DEFAULT_ASPECT_RATIO) : 0.0f;
        int i10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayF.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayF.getColor(0, 0) : 0;
        boolean z10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayF.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayF.getColor(1, 0) : 0;
        int i11 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayF.getInt(6, 0) : 0;
        float f18 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayF.getFloat(5, CropImageView.DEFAULT_ASPECT_RATIO) : CropImageView.DEFAULT_ASPECT_RATIO;
        typedArrayF.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f19 = f18;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = f14;
            if (next2 == 1) {
                f11 = f15;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = f15;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals(MapController.ITEM_LAYER_TAG)) {
                TypedArray typedArrayF2 = p081g0.b.f(resources, theme, attributeSetAsAttributeSet, p041d0.a.f29995e);
                boolean zHasValue = typedArrayF2.hasValue(0);
                boolean zHasValue2 = typedArrayF2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayF2.getColor(0, 0);
                float f20 = typedArrayF2.getFloat(1, CropImageView.DEFAULT_ASPECT_RATIO);
                typedArrayF2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f20));
            }
            f14 = f10;
            f15 = f11;
        }
        Y y6 = arrayList2.size() > 0 ? new Y(arrayList2, arrayList) : null;
        if (y6 == null) {
            y6 = z10 ? new Y(color, color2, color3) : new Y(color, color3);
        }
        if (i10 != 1) {
            if (i10 != 2) {
                int[] iArr = y6.f11899a;
                float[] fArr = y6.f11900b;
                if (i11 != 1) {
                    tileMode2 = i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f12, f13, f10, f11, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f16, f17, y6.f11899a, y6.f11900b);
            }
        } else {
            if (f19 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = y6.f11899a;
            float[] fArr2 = y6.f11900b;
            if (i11 != 1) {
                tileMode = i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f19, iArr2, fArr2, tileMode);
        }
        return new b(0, radialGradient, (Object) null);
    }

    public static b u(char c) {
        G1.b bVar = new G1.b(new C1161e(c), 25);
        C1158b c1158b = C1158b.f21512d;
        b bVar2 = new b();
        bVar2.c = bVar;
        bVar2.f320b = c1158b;
        bVar2.f319a = Integer.MAX_VALUE;
        return bVar2;
    }

    public static b v(w wVar) throws ParserException {
        try {
            wVar.B(21);
            int iQ = wVar.q() & 3;
            int iQ2 = wVar.q();
            int i3 = wVar.c;
            int i10 = 0;
            for (int i11 = 0; i11 < iQ2; i11++) {
                wVar.B(1);
                int iV = wVar.v();
                for (int i12 = 0; i12 < iV; i12++) {
                    int iV2 = wVar.v();
                    i10 += iV2 + 4;
                    wVar.B(iV2);
                }
            }
            wVar.A(i3);
            byte[] bArr = new byte[i10];
            int i13 = 0;
            String strD = null;
            for (int i14 = 0; i14 < iQ2; i14++) {
                int iQ3 = wVar.q() & 127;
                int iV3 = wVar.v();
                for (int i15 = 0; i15 < iV3; i15++) {
                    int iV4 = wVar.v();
                    System.arraycopy(AbstractC0166a.c, 0, bArr, i13, 4);
                    int i16 = i13 + 4;
                    System.arraycopy(wVar.f646b, wVar.c, bArr, i16, iV4);
                    if (iQ3 == 33 && i15 == 0) {
                        strD = AbstractC0166a.d(new v(bArr, i16, i16 + iV4));
                    }
                    i13 = i16 + iV4;
                    wVar.B(iV4);
                }
            }
            return new b(iQ + 1, (Serializable) strD, (Object) (i10 == 0 ? null : Collections.singletonList(bArr)));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e10);
        }
    }

    public List A(CharSequence charSequence) {
        charSequence.getClass();
        G1.b bVar = (G1.b) this.c;
        bVar.getClass();
        z zVar = new z(bVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (zVar.hasNext()) {
            arrayList.add((String) zVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // p228s1.e
    public void a() {
        p205q1.a aVar = (p205q1.a) this.f320b;
        Drawable drawable = aVar.f37355b.getDrawable();
        k kVar = (k) this.c;
        boolean z10 = kVar instanceof p;
        p156m1.a aVar2 = new p156m1.a(drawable, kVar.a(), kVar.b().f14382A, this.f319a, (z10 && ((p) kVar).f14433g) ? false : true);
        if (z10) {
            aVar.e(aVar2);
        } else if (kVar instanceof coil.request.e) {
            aVar.e(aVar2);
        }
    }

    public void b(Object obj) {
        int i3 = this.f319a;
        if (i3 == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.c)[4] = objArr;
            this.c = objArr;
            i3 = 0;
        }
        ((Object[]) this.c)[i3] = obj;
        this.f319a = i3 + 1;
    }

    public void c(int i3, q qVar) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "size should be >=0, but was ").toString());
        }
        if (i3 == 0) {
            return;
        }
        C0482e c0482e = new C0482e(this.f319a, i3, qVar);
        this.f319a += i3;
        ((d) this.f320b).b(c0482e);
    }

    public boolean d(int i3, int i10) {
        int iM = m(i3);
        return iM == i10 || iM == -1 || iM == -2;
    }

    public void e(int i3) {
        if (i3 < 0 || i3 >= this.f319a) {
            StringBuilder sbP = D0.c.p(i3, "Index ", ", size ");
            sbP.append(this.f319a);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
    }

    public void g(int i3, int i10) {
        if (i3 > 131072) {
            throw new IllegalArgumentException(d1.m(i3, "Requested item capacity ", " is larger than max supported: 131072!").toString());
        }
        int[] iArr = (int[]) this.f320b;
        if (iArr.length < i3) {
            int length = iArr.length;
            while (length < i3) {
                length *= 2;
            }
            int[] iArr2 = new int[length];
            kotlin.collections.p.j0(i10, 0, (int[]) this.f320b, iArr2, 12);
            this.f320b = iArr2;
        }
    }

    public long h(R3.k kVar) {
        int iC;
        m mVar = (m) this.c;
        o oVar = (o) this.f320b;
        while (kVar.i() < kVar.getLength() - 6) {
            int i3 = this.f319a;
            long jI = kVar.i();
            byte[] bArr = new byte[2];
            int i10 = 0;
            boolean zI = false;
            kVar.a(0, 2, bArr);
            if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i3) {
                kVar.f();
                kVar.j((int) (jI - kVar.getPosition()));
            } else {
                w wVar = new w(16);
                System.arraycopy(bArr, 0, wVar.f646b, 0, 2);
                byte[] bArr2 = wVar.f646b;
                while (i10 < 14 && (iC = kVar.c(2 + i10, 14 - i10, bArr2)) != -1) {
                    i10 += iC;
                }
                wVar.z(i10);
                kVar.f();
                kVar.j((int) (jI - kVar.getPosition()));
                zI = p289y3.a.i(wVar, oVar, i3, mVar);
            }
            if (zI) {
                break;
            }
            kVar.j(1);
        }
        if (kVar.i() < kVar.getLength() - 6) {
            return mVar.f4469a;
        }
        kVar.j((int) (kVar.getLength() - kVar.i()));
        return oVar.j;
    }

    public C0482e i(int i3) {
        e(i3);
        C0482e c0482e = (C0482e) this.c;
        if (c0482e != null) {
            int i10 = c0482e.f8940a;
            if (i3 < c0482e.f8941b + i10 && i10 <= i3) {
                return c0482e;
            }
        }
        d dVar = (d) this.f320b;
        C0482e c0482e2 = (C0482e) dVar.f10719a[t.h(i3, dVar)];
        this.c = c0482e2;
        return c0482e2;
    }

    @Override // R3.e
    public R3.d j(R3.k kVar, long j) {
        long position = kVar.getPosition();
        long jH = h(kVar);
        long jI = kVar.i();
        kVar.j(Math.max(6, ((o) this.f320b).c));
        long jH2 = h(kVar);
        long jI2 = kVar.i();
        if (jH > j || jH2 <= j) {
            return jH2 <= j ? new R3.d(-2, jH2, jI2) : new R3.d(-1, jH, position);
        }
        return new R3.d(0, -9223372036854775807L, jI);
    }

    public Object k(int i3) {
        SparseArray sparseArray = (SparseArray) this.f320b;
        if (this.f319a == -1) {
            this.f319a = 0;
        }
        while (true) {
            int i10 = this.f319a;
            if (i10 <= 0 || i3 >= sparseArray.keyAt(i10)) {
                break;
            }
            this.f319a--;
        }
        while (this.f319a < sparseArray.size() - 1 && i3 >= sparseArray.keyAt(this.f319a + 1)) {
            this.f319a++;
        }
        return sparseArray.valueAt(this.f319a);
    }

    public synchronized int l() {
        return ((LinkedHashMap) this.c).size();
    }

    public int m(int i3) {
        int i10 = this.f319a;
        if (i3 < i10) {
            return -1;
        }
        int[] iArr = (int[]) this.f320b;
        if (i3 >= iArr.length + i10) {
            return -1;
        }
        return iArr[i3 - i10] - 1;
    }

    public synchronized ArrayList n(D4.k kVar) {
        ArrayList arrayList;
        arrayList = new ArrayList(((LinkedHashMap) this.c).entrySet().size());
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            if (kVar.mo0apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public String[] o() {
        String[] strArr = (String[]) this.c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (T4.c.a(((StepFragment) this.f320b).requireContext(), str) != 0) {
                    arrayList.add(str);
                }
            }
            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
            if (strArr2 != null) {
                return strArr2;
            }
        }
        return new String[0];
    }

    public synchronized int q() {
        return this.f319a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[][], java.io.Serializable] */
    public InterfaceC1912g r(int i3) throws IOException {
        Object i0Var;
        K k;
        ?? r3 = (byte[][]) this.c;
        int i10 = this.f319a;
        u0 u0Var = (u0) this.f320b;
        if (u0Var instanceof r0) {
            r0 r0Var = (r0) u0Var;
            r0Var.f33697f = false;
            r0Var.c();
        }
        int iN = C1916k.n(u0Var, i3);
        int i11 = 4;
        int iL = C1916k.l(u0Var, i10, iN == 3 || iN == 4 || iN == 16 || iN == 17 || iN == 8);
        if (iL < 0) {
            if ((i3 & 32) == 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            b bVar = new b(i10, (Serializable) r3, (Object) new r0(u0Var, i10));
            int i12 = i3 & 192;
            if (i12 != 0) {
                return 64 == i12 ? new p130jd.B(64, iN, bVar) : new L(i12, iN, bVar);
            }
            if (iN == 3) {
                return new D(bVar);
            }
            if (iN == 4) {
                return new G(bVar);
            }
            if (iN == 8) {
                return new I(bVar);
            }
            if (iN == 16) {
                I i13 = new I(0);
                i13.f33628b = bVar;
                return i13;
            }
            if (iN == 17) {
                I i14 = new I(1);
                i14.f33628b = bVar;
                return i14;
            }
            throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(iN));
        }
        p0 p0Var = new p0(u0Var, iL, i10);
        if ((i3 & 224) == 0) {
            if (iN == 3) {
                return new k0(p0Var);
            }
            if (iN == 4) {
                G g3 = new G();
                g3.f33626b = p0Var;
                return g3;
            }
            if (iN == 8) {
                throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
            }
            if (iN == 16) {
                throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (iN == 17) {
                throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
            try {
                return C1916k.c(iN, p0Var, r3);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        b bVar2 = new b(p0Var.f33703b, (Serializable) r3, (Object) p0Var);
        int i15 = i3 & 192;
        if (i15 != 0) {
            boolean z10 = (i3 & 32) != 0;
            if (64 != i15) {
                return new n0(i15, iN, z10, bVar2);
            }
            if (z10) {
                i0Var = K.s(i15, iN, bVar2.x());
            } else {
                k = new K(i11, i15, iN, new p130jd.Y(p0Var.c()), 2);
                if (i15 == 64) {
                    i0Var = k;
                    i0Var = new i0(k);
                }
            }
            i0Var = k;
            return (i0) i0Var;
        }
        if (iN == 3) {
            return new D(bVar2);
        }
        if (iN == 4) {
            return new G(bVar2);
        }
        if (iN == 8) {
            return new I(bVar2);
        }
        if (iN == 16) {
            I i16 = new I(3);
            i16.f33628b = bVar2;
            return i16;
        }
        if (iN == 17) {
            I i17 = new I(4);
            i17.f33628b = bVar2;
            return i17;
        }
        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(iN));
    }

    public boolean s() {
        ColorStateList colorStateList;
        return ((Shader) this.f320b) == null && (colorStateList = (ColorStateList) this.c) != null && colorStateList.isStateful();
    }

    public AbstractC1924t t(int i3, int i10) throws IOException {
        int i11;
        K k;
        C1913h c1913hX = x();
        int i12 = c1913hX.f33670b;
        int i13 = 0;
        if (i12 == 1) {
            i11 = i3;
            k = new K(3, i11, i10, c1913hX.c(0), 0);
        } else {
            H h10 = E.f33622a;
            i11 = i3;
            k = new K(4, i3, i10, i12 < 1 ? E.f33622a : new H(c1913hX), 0);
        }
        return i11 != 64 ? k : new A(k, i13);
    }

    public synchronized void w(Object obj, Object obj2) {
        Object objRemove = ((LinkedHashMap) this.c).remove(obj);
        this.f319a -= objRemove == null ? 0 : ((G1.b) this.f320b).b(objRemove);
        ((LinkedHashMap) this.c).put(obj, obj2);
        this.f319a += ((G1.b) this.f320b).b(obj2);
    }

    public C1913h x() throws IOException {
        u0 u0Var = (u0) this.f320b;
        int i3 = u0Var.read();
        if (i3 < 0) {
            return new C1913h(0);
        }
        C1913h c1913h = new C1913h();
        do {
            InterfaceC1912g interfaceC1912gR = r(i3);
            c1913h.a(interfaceC1912gR instanceof q0 ? ((q0) interfaceC1912gR).d() : interfaceC1912gR.e());
            i3 = u0Var.read();
        } while (i3 >= 0);
        return c1913h;
    }

    public synchronized Object y(Object obj) {
        Object objRemove;
        objRemove = ((LinkedHashMap) this.c).remove(obj);
        this.f319a -= objRemove == null ? 0 : ((G1.b) this.f320b).b(objRemove);
        return objRemove;
    }

    public synchronized ArrayList z(p242t2.e eVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (eVar.mo0apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i3 = this.f319a;
                Object value = entry.getValue();
                this.f319a = i3 - (value == null ? 0 : ((G1.b) this.f320b).b(value));
                it.remove();
            }
        }
        return arrayList;
    }

    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        this.f320b = obj;
        this.c = obj2;
        this.f319a = i3;
    }

    public b(Context context, int i3, String str) {
        this.f319a = i3;
        this.f320b = str;
        this.c = context;
    }

    public b(G1.b bVar) {
        this.c = new LinkedHashMap();
        this.f319a = 0;
        this.f320b = bVar;
    }

    public b(int i3) {
        switch (i3) {
            case 7:
                this.f320b = new int[16];
                this.c = new kotlin.collections.o();
                return;
            case 13:
                Object[] objArr = new Object[5];
                this.f320b = objArr;
                this.c = objArr;
                return;
            case 19:
                EmptyList emptyList = EmptyList.INSTANCE;
                this.f319a = 100;
                androidx.compose.runtime.snapshots.p pVar = new androidx.compose.runtime.snapshots.p();
                pVar.addAll(emptyList);
                this.f320b = pVar;
                androidx.compose.runtime.snapshots.p pVar2 = new androidx.compose.runtime.snapshots.p();
                pVar2.addAll(emptyList);
                this.c = pVar2;
                if (pVar2.size() + pVar.size() <= 100) {
                    return;
                }
                throw new IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + (pVar2.size() + pVar.size()) + ") greater than the given capacity=(100).").toString());
            default:
                this.f320b = new d(new C0482e[16]);
                return;
        }
    }
}
