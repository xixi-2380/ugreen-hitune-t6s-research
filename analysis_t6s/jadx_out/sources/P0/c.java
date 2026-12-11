package P0;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3969f = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3971b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d[] f3972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f3973e = new float[3];

    public c(int[] iArr, d[] dVarArr) {
        b bVar;
        this.f3972d = dVarArr;
        int[] iArr2 = new int[32768];
        this.f3971b = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i10 = iArr[i3];
            int iB = b(Color.blue(i10), 8, 5) | (b(Color.red(i10), 8, 5) << 10) | (b(Color.green(i10), 8, 5) << 5);
            iArr[i3] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 32768; i12++) {
            if (iArr2[i12] > 0) {
                int iRgb = Color.rgb(b((i12 >> 10) & 31, 5, 8), b((i12 >> 5) & 31, 5, 8), b(i12 & 31, 5, 8));
                float[] fArr = this.f3973e;
                ThreadLocal threadLocal = p093h0.b.f30713a;
                p093h0.b.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (c(fArr)) {
                    iArr2[i12] = 0;
                }
            }
            if (iArr2[i12] > 0) {
                i11++;
            }
        }
        int[] iArr3 = new int[i11];
        this.f3970a = iArr3;
        int i13 = 0;
        for (int i14 = 0; i14 < 32768; i14++) {
            if (iArr2[i14] > 0) {
                iArr3[i13] = i14;
                i13++;
            }
        }
        if (i11 <= 256) {
            this.c = new ArrayList();
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = iArr3[i15];
                this.c.add(new e(Color.rgb(b((i16 >> 10) & 31, 5, 8), b((i16 >> 5) & 31, 5, 8), b(i16 & 31, 5, 8)), iArr2[i16]));
            }
            return;
        }
        PriorityQueue<b> priorityQueue = new PriorityQueue(256, f3969f);
        priorityQueue.offer(new b(this, 0, this.f3970a.length - 1));
        while (priorityQueue.size() < 256 && (bVar = (b) priorityQueue.poll()) != null) {
            int i17 = bVar.f3962b;
            int iMin = bVar.f3961a;
            if ((i17 + 1) - iMin <= 1) {
                break;
            }
            c cVar = bVar.j;
            if ((i17 + 1) - iMin <= 1) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i18 = bVar.f3964e - bVar.f3963d;
            int i19 = bVar.f3966g - bVar.f3965f;
            int i20 = bVar.f3968i - bVar.f3967h;
            int i21 = (i18 < i19 || i18 < i20) ? (i19 < i18 || i19 < i20) ? -1 : -2 : -3;
            int[] iArr4 = cVar.f3970a;
            int[] iArr5 = cVar.f3971b;
            a(iArr4, i21, iMin, i17);
            Arrays.sort(iArr4, iMin, bVar.f3962b + 1);
            a(iArr4, i21, iMin, bVar.f3962b);
            int i22 = bVar.c / 2;
            int i23 = 0;
            int i24 = iMin;
            while (true) {
                int i25 = bVar.f3962b;
                if (i24 > i25) {
                    break;
                }
                i23 += iArr5[iArr4[i24]];
                if (i23 >= i22) {
                    iMin = Math.min(i25 - 1, i24);
                    break;
                }
                i24++;
            }
            b bVar2 = new b(cVar, iMin + 1, bVar.f3962b);
            bVar.f3962b = iMin;
            bVar.a();
            priorityQueue.offer(bVar2);
            priorityQueue.offer(bVar);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (b bVar3 : priorityQueue) {
            c cVar2 = bVar3.j;
            int[] iArr6 = cVar2.f3970a;
            int[] iArr7 = cVar2.f3971b;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            for (int i30 = bVar3.f3961a; i30 <= bVar3.f3962b; i30++) {
                int i31 = iArr6[i30];
                int i32 = iArr7[i31];
                i27 += i32;
                i26 = (((i31 >> 10) & 31) * i32) + i26;
                i28 = (((i31 >> 5) & 31) * i32) + i28;
                i29 += i32 * (i31 & 31);
            }
            float f10 = i27;
            e eVar = new e(Color.rgb(b(Math.round(i26 / f10), 5, 8), b(Math.round(i28 / f10), 5, 8), b(Math.round(i29 / f10), 5, 8)), i27);
            if (!c(eVar.b())) {
                arrayList.add(eVar);
            }
        }
        this.c = arrayList;
    }

    public static void a(int[] iArr, int i3, int i10, int i11) {
        if (i3 == -2) {
            while (i10 <= i11) {
                int i12 = iArr[i10];
                iArr[i10] = (i12 & 31) | (((i12 >> 5) & 31) << 10) | (((i12 >> 10) & 31) << 5);
                i10++;
            }
            return;
        }
        if (i3 != -1) {
            return;
        }
        while (i10 <= i11) {
            int i13 = iArr[i10];
            iArr[i10] = ((i13 >> 10) & 31) | ((i13 & 31) << 10) | (((i13 >> 5) & 31) << 5);
            i10++;
        }
    }

    public static int b(int i3, int i10, int i11) {
        return (i11 > i10 ? i3 << (i11 - i10) : i3 >> (i10 - i11)) & ((1 << i11) - 1);
    }

    public final boolean c(float[] fArr) {
        d[] dVarArr = this.f3972d;
        if (dVarArr != null && dVarArr.length > 0) {
            for (d dVar : dVarArr) {
                dVar.getClass();
                float f10 = fArr[2];
                if (f10 < 0.95f && f10 > 0.05f) {
                    float f11 = fArr[0];
                    if (f11 < 10.0f || f11 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
