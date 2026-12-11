package p232s5;

import D0.c;
import com.realsil.sdk.dfu.DfuException;
import io.netty.util.internal.StringUtil;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f37593h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f37594i = new a(1033, 1024, 1);
    public static final a j;
    public static final a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f37595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f37596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f37597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f37598o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f37599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f37600b;
    public final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f37601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37604g;

    static {
        a aVar = new a(67, 64, 1);
        j = aVar;
        k = new a(19, 16, 1);
        f37595l = new a(DfuException.ERROR_DFU_PUB_KEYS_CONFLICT, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f37596m = aVar2;
        f37597n = aVar2;
        f37598o = aVar;
    }

    public a(int i3, int i10, int i11) {
        this.f37603f = i3;
        this.f37602e = i10;
        this.f37604g = i11;
        this.f37599a = new int[i10];
        this.f37600b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f37599a[i13] = i12;
            i12 *= 2;
            if (i12 >= i10) {
                i12 = (i12 ^ i3) & (i10 - 1);
            }
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f37600b[this.f37599a[i14]] = i14;
        }
        this.c = new z(this, new int[]{0});
        this.f37601d = new z(this, new int[]{1});
    }

    public final int a(int i3) {
        if (i3 == 0) {
            throw new ArithmeticException();
        }
        return this.f37599a[(this.f37602e - this.f37600b[i3]) - 1];
    }

    public final int b(int i3, int i10) {
        if (i3 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f37600b;
        return this.f37599a[(iArr[i3] + iArr[i10]) % (this.f37602e - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f37603f));
        sb2.append(StringUtil.COMMA);
        return c.m(sb2, this.f37602e, ')');
    }
}
