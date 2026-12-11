package com.baidu.bbalbscesium.b;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.text.o;
import com.baidu.bbalbscesium.h;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.baidu.bbalbscesium.b.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f15791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f15792e;

    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f15793a = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15794b;

        private a(int i3) {
            this.f15794b = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f15794b - aVar.f15794b;
        }

        public byte b() {
            return (byte) this.f15794b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f15794b == ((a) obj).f15794b;
        }

        public int hashCode() {
            return this.f15794b;
        }

        public static a a(byte b10, boolean z10) {
            return a(z10 ? (b10 & 255) >> 4 : b10 & 15);
        }

        public static a a(int i3) {
            if (i3 < 0 || i3 >= 16) {
                throw new IllegalArgumentException(B.b(i3, "invalid idx "));
            }
            return new a(i3);
        }

        public String a() {
            return f15793a[this.f15794b];
        }
    }

    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15796b = 33;
        private a[] c = new a[33];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f15797d;

        public b() {
        }

        private void b(int i3) {
            a[] aVarArr = this.c;
            if (i3 - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i10 = length + (length >> 1);
                if (i10 - i3 >= 0) {
                    i3 = i10;
                }
                this.c = (a[]) Arrays.copyOf(aVarArr, i3);
            }
        }

        public int a() {
            return this.f15797d;
        }

        public a a(int i3) {
            if (i3 < this.f15797d) {
                return this.c[i3];
            }
            StringBuilder sbP = D0.c.p(i3, "idx ", " size ");
            sbP.append(this.f15797d);
            throw new IndexOutOfBoundsException(sbP.toString());
        }

        public byte[] b() {
            int i3;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i10 = 0;
            while (true) {
                i3 = this.f15797d;
                if (i10 >= i3 / 2) {
                    break;
                }
                int i11 = i10 * 2;
                byteArrayOutputStream.write((byte) (((a(i11 + 1).b() & 255) << 4) | (a(i11).b() & 255)));
                i10++;
            }
            if (i3 % 2 != 0) {
                byteArrayOutputStream.write((byte) (a(i3 - 1).b() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }

        public void a(a aVar) {
            b(this.f15797d + 1);
            a[] aVarArr = this.c;
            int i3 = this.f15797d;
            this.f15797d = i3 + 1;
            aVarArr[i3] = aVar;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<a> f15798a = new ArrayList();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f15799a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private a f15800b;

            public a(a aVar) {
                this.f15800b = aVar;
            }

            public void a() {
                this.f15799a++;
            }
        }

        public List<a> a() {
            ArrayList arrayList = new ArrayList(this.f15798a);
            Collections.sort(arrayList, new com.baidu.bbalbscesium.b.f(this));
            return arrayList;
        }

        public void a(a aVar) {
            this.f15798a.add(new a(aVar));
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte[] f15801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte f15802b;
        byte[] c;

        public d(byte[] bArr, byte b10, byte[] bArr2) {
            this.f15801a = bArr;
            this.f15802b = b10;
            this.c = bArr2;
        }

        public h.a a() {
            try {
                String strA = com.baidu.bbalbscesium.e.b.a(this.f15801a, "", true);
                String str = new String(new byte[]{this.f15802b}, "UTF-8");
                byte[] bArr = this.c;
                return h.a(strA, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.bbalbscesium.b.e$e, reason: collision with other inner class name */
    public static class C0081e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15804b;
        public int c = 16;

        public String toString() {
            return "";
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f15805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f15806b;
        private Method c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Method f15807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Method f15808e;

        public int a(Context context, Uri uri, int i3, int i10, int i11) throws com.baidu.bbalbscesium.a.e.a {
            try {
                return ((Integer) this.f15805a.invoke(context, uri, Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
            } catch (Exception e10) {
                throw new com.baidu.bbalbscesium.a.e.a(e10);
            }
        }

        public void a() {
            try {
                String strA = com.baidu.bbalbscesium.a.e.a(com.baidu.bbalbscesium.a.d.d());
                Class cls = Integer.TYPE;
                this.f15805a = com.baidu.bbalbscesium.a.e.a(Context.class, strA, new Class[]{Uri.class, cls, cls, cls});
                this.f15806b = com.baidu.bbalbscesium.a.e.a(Context.class, com.baidu.bbalbscesium.a.e.a(com.baidu.bbalbscesium.a.d.e()), new Class[]{String.class, Uri.class, cls});
                this.c = com.baidu.bbalbscesium.a.e.a(ContentResolver.class, com.baidu.bbalbscesium.a.e.a(com.baidu.bbalbscesium.a.d.f()), new Class[]{Uri.class, cls});
                this.f15807d = com.baidu.bbalbscesium.a.e.a(Context.class, com.baidu.bbalbscesium.a.e.a(com.baidu.bbalbscesium.a.d.g()), new Class[]{Uri.class, cls});
                this.f15808e = com.baidu.bbalbscesium.a.e.a(ContentResolver.class, com.baidu.bbalbscesium.a.e.a(com.baidu.bbalbscesium.a.d.h()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }
    }

    public e() {
        super("upc", 9000000L);
        f fVar = new f();
        this.f15792e = fVar;
        fVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v6 */
    @Override // com.baidu.bbalbscesium.b.a
    public com.baidu.bbalbscesium.b.a.e a(String str, com.baidu.bbalbscesium.b.a.d dVar) {
        int packageUid;
        byte[] bArrB;
        e eVar;
        ?? r18;
        Byte bValueOf;
        e eVar2 = this;
        String str2 = str;
        if (Build.VERSION.SDK_INT < 26) {
            return com.baidu.bbalbscesium.b.a.e.b();
        }
        boolean z10 = false;
        try {
            packageUid = eVar2.f15791d.getPackageManager().getPackageUid(str2, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageUid = -1;
        }
        int i3 = packageUid;
        if (i3 < 0) {
            return com.baidu.bbalbscesium.b.a.e.b();
        }
        C0081e c0081e = new C0081e();
        b bVar = eVar2.new b();
        c cVar = new c();
        c cVar2 = new c();
        for (int i10 = 0; i10 < 16; i10++) {
            a aVarA = a.a(i10);
            if (eVar2.a(str2, aVarA, i3)) {
                cVar.a(aVarA);
            } else {
                cVar2.a(aVarA);
            }
        }
        int i11 = 0;
        while (i11 < 32) {
            a aVarA2 = eVar2.a(str2, i11, cVar.a(), i3, c0081e);
            if (aVarA2 == null) {
                aVarA2 = a(str, i11, cVar2.a(), i3, c0081e);
            }
            if (aVarA2 == null) {
                return com.baidu.bbalbscesium.b.a.e.b();
            }
            bVar.a(aVarA2);
            i11++;
            eVar2 = this;
            str2 = str;
        }
        byte[] bArrB2 = bVar.b();
        ?? r13 = 1;
        byte[] bArr = {"0".getBytes()[0], "O".getBytes()[0], "V".getBytes()[0]};
        int i12 = 0;
        while (true) {
            bArrB = null;
            if (i12 >= 3) {
                eVar = this;
                r18 = z10;
                bValueOf = null;
                break;
            }
            byte b10 = bArr[i12];
            a aVarA3 = a.a(b10, z10);
            boolean z11 = z10;
            if (a(str, 32, aVarA3, i3, c0081e)) {
                a aVarA4 = a.a(b10, true);
                eVar = this;
                if (eVar.a(str, 33, aVarA4, i3, c0081e)) {
                    b bVar2 = eVar.new b();
                    bVar2.a(aVarA3);
                    bVar2.a(aVarA4);
                    bValueOf = Byte.valueOf(bVar2.b()[z11 ? 1 : 0]);
                    r18 = z11;
                    break;
                }
            }
            i12++;
            z10 = z11 ? 1 : 0;
        }
        if (bValueOf == null) {
            b bVar3 = eVar.new b();
            for (int i13 = 32; i13 < 34; i13++) {
                a aVarA5 = eVar.a(str, i13, cVar.a(), i3, c0081e);
                if (aVarA5 == null) {
                    eVar = this;
                    aVarA5 = eVar.a(str, i13, cVar2.a(), i3, c0081e);
                } else {
                    eVar = this;
                }
                if (aVarA5 == null) {
                    return com.baidu.bbalbscesium.b.a.e.b();
                }
                bVar3.a(aVarA5);
            }
            bValueOf = Byte.valueOf(bVar3.b()[r18]);
        } else {
            r13 = r18;
        }
        Byte b11 = bValueOf;
        if (r13 != 0) {
            b bVar4 = eVar.new b();
            int i14 = 34;
            while (i14 < 94) {
                a aVarA6 = eVar.a(str, i14, cVar.a(), i3, c0081e);
                if (aVarA6 == null) {
                    aVarA6 = a(str, i14, cVar2.a(), i3, c0081e);
                }
                if (aVarA6 == null) {
                    break;
                }
                bVar4.a(aVarA6);
                i14++;
                eVar = this;
            }
            if (bVar4.a() > 0) {
                bArrB = bVar4.b();
            }
        }
        return com.baidu.bbalbscesium.b.a.e.a(new d(bArrB2, b11.byteValue(), bArrB).a());
    }

    private a a(String str, int i3, List<c.a> list, int i10, C0081e c0081e) {
        for (c.a aVar : list) {
            String str2 = str;
            int i11 = i3;
            int i12 = i10;
            C0081e c0081e2 = c0081e;
            if (a(str2, i11, aVar.f15800b, i12, c0081e2)) {
                aVar.a();
                return aVar.f15800b;
            }
            str = str2;
            i3 = i11;
            i10 = i12;
            c0081e = c0081e2;
        }
        return null;
    }

    private String a(String str) {
        return o.m(str, ".cesium");
    }

    private String a(String str, int i3, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", a(str), Integer.valueOf(i3), aVar.a());
    }

    private String a(String str, a aVar) {
        return androidx.media3.common.d.h("content://", a(str), "/dic/v1/", aVar.a());
    }

    @Override // com.baidu.bbalbscesium.b.a
    public void a(com.baidu.bbalbscesium.b.a.c cVar) {
        this.f15791d = this.f15763a.f15767a;
    }

    private boolean a(String str, int i3, a aVar, int i10, C0081e c0081e) {
        int iA;
        int i11;
        Uri uri = Uri.parse(a(str, i3, aVar));
        int i12 = 0;
        while (true) {
            if (i12 >= 2) {
                iA = -1;
                break;
            }
            if (c0081e != null) {
                try {
                    c0081e.f15803a++;
                } catch (Throwable unused) {
                    i11 = i10;
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i12++;
                    i10 = i11;
                }
            }
            i11 = i10;
            try {
                iA = this.f15792e.a(this.f15791d, uri, 0, i11, 1);
                break;
            } catch (Throwable unused3) {
                Thread.sleep(5L);
                i12++;
                i10 = i11;
            }
            i12++;
            i10 = i11;
        }
        if (iA == 0) {
            return true;
        }
        if (c0081e != null) {
            c0081e.f15804b++;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private boolean a(String str, a aVar, int i3) {
        int iA;
        int i10;
        Uri uri = Uri.parse(a(str, aVar));
        int i11 = 0;
        while (i11 < 2) {
            try {
                i10 = i3;
                try {
                    iA = this.f15792e.a(this.f15791d, uri, 0, i10, 1);
                    if (iA == 0) {
                        return true;
                    }
                    return false;
                } catch (Throwable unused) {
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i11++;
                    i3 = i10;
                }
            } catch (Throwable unused3) {
                i10 = i3;
            }
        }
        iA = -1;
        if (iA == 0) {
            return true;
        }
        return false;
    }
}
