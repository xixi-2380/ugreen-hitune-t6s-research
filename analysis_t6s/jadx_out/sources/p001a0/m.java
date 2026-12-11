package p001a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f7074n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7076b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7082i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7084m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7074n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            switch (f7074n.get(index)) {
                case 1:
                    this.f7075a = typedArrayObtainStyledAttributes.getFloat(index, this.f7075a);
                    break;
                case 2:
                    this.f7076b = typedArrayObtainStyledAttributes.getFloat(index, this.f7076b);
                    break;
                case 3:
                    this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                    break;
                case 4:
                    this.f7077d = typedArrayObtainStyledAttributes.getFloat(index, this.f7077d);
                    break;
                case 5:
                    this.f7078e = typedArrayObtainStyledAttributes.getFloat(index, this.f7078e);
                    break;
                case 6:
                    this.f7079f = typedArrayObtainStyledAttributes.getDimension(index, this.f7079f);
                    break;
                case 7:
                    this.f7080g = typedArrayObtainStyledAttributes.getDimension(index, this.f7080g);
                    break;
                case 8:
                    this.f7082i = typedArrayObtainStyledAttributes.getDimension(index, this.f7082i);
                    break;
                case 9:
                    this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                    break;
                case 10:
                    this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                    break;
                case 11:
                    this.f7083l = true;
                    this.f7084m = typedArrayObtainStyledAttributes.getDimension(index, this.f7084m);
                    break;
                case 12:
                    this.f7081h = n.h(typedArrayObtainStyledAttributes, index, this.f7081h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
