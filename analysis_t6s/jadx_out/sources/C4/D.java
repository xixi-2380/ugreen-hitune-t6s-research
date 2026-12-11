package C4;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.util.SparseArray;
import androidx.appcompat.widget.d1;
import com.ugreen.qrcode.camera.open.CameraFacing;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements R3.e, b3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f567b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f569e;

    public D(int i3, b3.s sVar) {
        this.f566a = 7;
        this.f568d = new X1.b(23);
        this.f567b = i3;
        this.f569e = sVar;
    }

    public synchronized void a(long j, Object obj) {
        int i3 = this.c;
        if (i3 > 0) {
            if (j <= ((long[]) this.f568d)[((this.f567b + i3) - 1) % ((Object[]) this.f569e).length]) {
                c();
            }
        }
        d();
        int i10 = this.f567b;
        int i11 = this.c;
        Object[] objArr = (Object[]) this.f569e;
        int length = (i10 + i11) % objArr.length;
        ((long[]) this.f568d)[length] = j;
        objArr[length] = obj;
        this.c = i11 + 1;
    }

    public void b(int i3) {
        int i10 = this.f567b;
        int i11 = this.c;
        if (i3 > i11 || i10 > i3) {
            throw new IllegalArgumentException(D0.c.m(androidx.media3.common.d.l(i3, i10, "Invalid offset: ", ". Valid range is [", " , "), i11, ']').toString());
        }
    }

    public synchronized void c() {
        this.f567b = 0;
        this.c = 0;
        Arrays.fill((Object[]) this.f569e, (Object) null);
    }

    public void d() {
        int length = ((Object[]) this.f569e).length;
        if (this.c < length) {
            return;
        }
        int i3 = length * 2;
        long[] jArr = new long[i3];
        Object[] objArr = new Object[i3];
        int i10 = this.f567b;
        int i11 = length - i10;
        System.arraycopy((long[]) this.f568d, i10, jArr, 0, i11);
        System.arraycopy((Object[]) this.f569e, this.f567b, objArr, 0, i11);
        int i12 = this.f567b;
        if (i12 > 0) {
            System.arraycopy((long[]) this.f568d, 0, jArr, i11, i12);
            System.arraycopy((Object[]) this.f569e, 0, objArr, i11, this.f567b);
        }
        this.f568d = jArr;
        this.f569e = objArr;
        this.f567b = 0;
    }

    public int e() {
        androidx.compose.foundation.text2.input.internal.j jVar = (androidx.compose.foundation.text2.input.internal.j) this.f569e;
        if (jVar == null) {
            return ((String) this.f568d).length();
        }
        return (jVar.f9600b - jVar.a()) + (((String) this.f568d).length() - (this.c - this.f567b));
    }

    public boolean f(int i3) {
        return i3 <= this.c && this.f567b + 1 <= i3 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f568d, i3));
    }

    public boolean g(int i3) {
        int i10 = this.f567b + 1;
        if (i3 > this.c || i10 > i3) {
            return false;
        }
        return com.bumptech.glide.d.R(Character.codePointBefore((CharSequence) this.f568d, i3));
    }

    @Override // w2.d
    /* JADX INFO: renamed from: get */
    public Object mo510get(int i3) {
        Bitmap bitmap;
        synchronized (this) {
            if (this.c > 0) {
                synchronized (this) {
                    while (this.c > 0 && (bitmap = (Bitmap) ((X1.b) this.f568d).G()) != null) {
                        ((X1.b) this.f568d).getClass();
                        this.c -= p095h3.b.d(bitmap);
                        ((b3.v) this.f569e).getClass();
                    }
                }
            }
            Bitmap bitmapX = ((X1.b) this.f568d).x(i3);
            if (bitmapX == null) {
                ((b3.v) this.f569e).getClass();
                return Bitmap.createBitmap(1, i3, Bitmap.Config.ALPHA_8);
            }
            ((X1.b) this.f568d).getClass();
            this.c -= p095h3.b.d(bitmapX);
            ((b3.v) this.f569e).getClass();
            return bitmapX;
        }
    }

    public boolean h(int i3) {
        return i3 < this.c && this.f567b <= i3 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f568d, i3));
    }

    public boolean i(int i3) {
        int i10 = this.f567b;
        if (i3 >= this.c || i10 > i3) {
            return false;
        }
        return com.bumptech.glide.d.R(Character.codePointAt((CharSequence) this.f568d, i3));
    }

    @Override // R3.e
    public R3.d j(R3.k kVar, long j) {
        long j2;
        long position = kVar.getPosition();
        int iMin = (int) Math.min(this.c, kVar.getLength() - position);
        w wVar = (w) this.f569e;
        wVar.x(iMin);
        kVar.a(0, iMin, wVar.f646b);
        int i3 = wVar.f647d;
        long j3 = -1;
        long j9 = -1;
        long j10 = -9223372036854775807L;
        while (true) {
            if (wVar.b() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = wVar.f646b;
            int i10 = wVar.c;
            while (true) {
                if (i10 >= i3) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i10] == 71) {
                    break;
                }
                i10++;
            }
            int i11 = i10 + 188;
            if (i11 > i3) {
                break;
            }
            long jP = ve.a.P(wVar, i10, this.f567b);
            if (jP != j2) {
                long jB = ((E) this.f568d).b(jP);
                if (jB > j) {
                    return j10 == j2 ? new R3.d(-1, jB, position) : new R3.d(0, -9223372036854775807L, position + j9);
                }
                if (100000 + jB > j) {
                    return new R3.d(0, -9223372036854775807L, position + ((long) i10));
                }
                j10 = jB;
                j9 = i10;
            }
            wVar.A(i11);
            j3 = i11;
        }
        return j10 != j2 ? new R3.d(-2, j10, position + j3) : R3.d.f4451d;
    }

    public Object k(long j, boolean z10) {
        Object objL = null;
        long j2 = Long.MAX_VALUE;
        while (this.c > 0) {
            long j3 = j - ((long[]) this.f568d)[this.f567b];
            if (j3 < 0 && (z10 || (-j3) >= j2)) {
                break;
            }
            objL = l();
            j2 = j3;
        }
        return objL;
    }

    public Object l() {
        AbstractC0166a.i(this.c > 0);
        Object[] objArr = (Object[]) this.f569e;
        int i3 = this.f567b;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f567b = (i3 + 1) % objArr.length;
        this.c--;
        return obj;
    }

    public void m(int i3, int i10, String str) {
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "start must be non-negative, but was ").toString());
        }
        androidx.compose.foundation.text2.input.internal.j jVar = (androidx.compose.foundation.text2.input.internal.j) this.f569e;
        if (jVar == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i3, 64);
            int iMin2 = Math.min(((String) this.f568d).length() - i10, 64);
            String str2 = (String) this.f568d;
            int i11 = i3 - iMin;
            kotlin.jvm.internal.h.e(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i11, i3, cArr, 0);
            String str3 = (String) this.f568d;
            int i12 = iMax - iMin2;
            int i13 = iMin2 + i10;
            kotlin.jvm.internal.h.e(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i10, i13, cArr, i12);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            androidx.compose.foundation.text2.input.internal.j jVar2 = new androidx.compose.foundation.text2.input.internal.j(1);
            jVar2.f9600b = iMax;
            jVar2.c = cArr;
            jVar2.f9601d = length;
            jVar2.f9602e = i12;
            this.f569e = jVar2;
            this.f567b = i11;
            this.c = i13;
            return;
        }
        int i14 = this.f567b;
        int i15 = i3 - i14;
        int i16 = i10 - i14;
        if (i15 < 0 || i16 > jVar.f9600b - jVar.a()) {
            this.f568d = toString();
            this.f569e = null;
            this.f567b = -1;
            this.c = -1;
            m(i3, i10, str);
            return;
        }
        int length2 = str.length() - (i16 - i15);
        if (length2 > jVar.a()) {
            int iA = length2 - jVar.a();
            int i17 = jVar.f9600b;
            do {
                i17 *= 2;
            } while (i17 - jVar.f9600b < iA);
            char[] cArr2 = new char[i17];
            kotlin.collections.p.h0(jVar.c, cArr2, 0, 0, jVar.f9601d);
            int i18 = jVar.f9600b;
            int i19 = jVar.f9602e;
            int i20 = i18 - i19;
            int i21 = i17 - i20;
            kotlin.collections.p.h0(jVar.c, cArr2, i21, i19, i20 + i19);
            jVar.c = cArr2;
            jVar.f9600b = i17;
            jVar.f9602e = i21;
        }
        int i22 = jVar.f9601d;
        if (i15 < i22 && i16 <= i22) {
            int i23 = i22 - i16;
            char[] cArr3 = jVar.c;
            kotlin.collections.p.h0(cArr3, cArr3, jVar.f9602e - i23, i16, i22);
            jVar.f9601d = i15;
            jVar.f9602e -= i23;
        } else if (i15 >= i22 || i16 < i22) {
            int iA2 = jVar.a() + i15;
            int iA3 = jVar.a() + i16;
            int i24 = jVar.f9602e;
            char[] cArr4 = jVar.c;
            kotlin.collections.p.h0(cArr4, cArr4, jVar.f9601d, i24, iA2);
            jVar.f9601d += iA2 - i24;
            jVar.f9602e = iA3;
        } else {
            jVar.f9602e = jVar.a() + i16;
            jVar.f9601d = i15;
        }
        str.getChars(0, str.length(), jVar.c, jVar.f9601d);
        jVar.f9601d = str.length() + jVar.f9601d;
    }

    @Override // R3.e
    public void p() {
        w wVar = (w) this.f569e;
        byte[] bArr = G.f579f;
        wVar.getClass();
        wVar.y(bArr.length, bArr);
    }

    @Override // p276x2.d
    public void release(Object obj) {
        boolean zAdd;
        Bitmap bitmap = (Bitmap) obj;
        ((X1.b) this.f568d).getClass();
        kotlin.jvm.internal.h.g(bitmap, "bitmap");
        int iD = p095h3.b.d(bitmap);
        if (iD <= this.f567b) {
            ((b3.v) this.f569e).getClass();
            X1.b bVar = (X1.b) this.f568d;
            bVar.getClass();
            kotlin.jvm.internal.h.g(bitmap, "bitmap");
            if (X1.b.C(bitmap)) {
                synchronized (bVar) {
                    zAdd = ((HashSet) bVar.f5600b).add(bitmap);
                }
                if (zAdd) {
                    com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) bVar.c;
                    int iD2 = p095h3.b.d(bitmap);
                    synchronized (cVar) {
                        try {
                            b3.g gVar = (b3.g) ((SparseArray) cVar.f29910b).get(iD2);
                            if (gVar == null) {
                                LinkedList linkedList = new LinkedList();
                                gVar = new b3.g();
                                gVar.f13817a = null;
                                gVar.f13818b = iD2;
                                gVar.c = linkedList;
                                gVar.f13819d = null;
                                ((SparseArray) cVar.f29910b).put(iD2, gVar);
                            }
                            gVar.c.addLast(bitmap);
                            if (((b3.g) cVar.c) != gVar) {
                                cVar.u(gVar);
                                b3.g gVar2 = (b3.g) cVar.c;
                                if (gVar2 == null) {
                                    cVar.c = gVar;
                                    cVar.f29911d = gVar;
                                } else {
                                    gVar.f13819d = gVar2;
                                    gVar2.f13817a = gVar;
                                    cVar.c = gVar;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            synchronized (this) {
                this.c += iD;
            }
        }
    }

    public String toString() {
        switch (this.f566a) {
            case 3:
                return "Camera #" + this.f567b + " : " + ((CameraFacing) this.f569e) + StringUtil.COMMA + this.c;
            case 6:
                androidx.compose.foundation.text2.input.internal.j jVar = (androidx.compose.foundation.text2.input.internal.j) this.f569e;
                if (jVar == null) {
                    return (String) this.f568d;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) this.f568d, 0, this.f567b);
                sb2.append(jVar.c, 0, jVar.f9601d);
                char[] cArr = jVar.c;
                int i3 = jVar.f9602e;
                sb2.append(cArr, i3, jVar.f9600b - i3);
                String str = (String) this.f568d;
                sb2.append((CharSequence) str, this.c, str.length());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public D(int i3, Camera camera, CameraFacing cameraFacing, int i10) {
        this.f566a = 3;
        this.f567b = i3;
        this.f568d = camera;
        this.f569e = cameraFacing;
        this.c = i10;
    }

    public D(CharSequence charSequence, int i3, Locale locale) {
        this.f566a = 4;
        this.f568d = charSequence;
        if (charSequence.length() >= 0) {
            if (i3 >= 0 && i3 <= charSequence.length()) {
                BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                this.f569e = wordInstance;
                this.f567b = Math.max(0, -50);
                this.c = Math.min(charSequence.length(), i3 + 50);
                wordInstance.setText(new androidx.compose.ui.text.android.d(charSequence, i3));
                return;
            }
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        throw new IllegalArgumentException("input start index is outside the CharSequence");
    }

    public D(int i3) {
        this.f566a = i3;
        switch (i3) {
            case 6:
                break;
            default:
                this.f568d = new long[10];
                this.f569e = new Object[10];
                break;
        }
    }

    public D(int i3, E e10, int i10) {
        this.f566a = 5;
        this.f567b = i3;
        this.f568d = e10;
        this.c = i10;
        this.f569e = new w(0, (byte) 0);
    }

    public D(int i3, int i10, float[] fArr, float[] fArr2) {
        this.f566a = 1;
        this.f567b = i3;
        AbstractC0166a.e(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f568d = fArr;
        this.f569e = fArr2;
        this.c = i10;
    }

    public D(D d10) {
        this.f566a = 2;
        float[] fArr = (float[]) d10.f568d;
        this.f567b = fArr.length / 3;
        this.f568d = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        float[] fArr2 = (float[]) d10.f569e;
        this.f569e = (FloatBuffer) ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr2).flip();
        int i3 = d10.c;
        if (i3 == 1) {
            this.c = 5;
        } else if (i3 != 2) {
            this.c = 4;
        } else {
            this.c = 6;
        }
    }

    public D(p085g5.n nVar, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        this.f566a = 8;
        this.f568d = new SparseArray();
        this.f569e = nVar;
        TypedArray typedArray = (TypedArray) cVar.c;
        this.f567b = typedArray.getResourceId(28, 0);
        this.c = typedArray.getResourceId(52, 0);
    }
}
