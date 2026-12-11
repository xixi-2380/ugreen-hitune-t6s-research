package p001a0;

import X.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final SparseIntArray j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7064b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7070i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f7095g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            switch (j.get(index)) {
                case 1:
                    this.f7066e = typedArrayObtainStyledAttributes.getFloat(index, this.f7066e);
                    break;
                case 2:
                    this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = a.f5592a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f7063a = n.h(typedArrayObtainStyledAttributes, index, this.f7063a);
                    break;
                case 6:
                    this.f7064b = typedArrayObtainStyledAttributes.getInteger(index, this.f7064b);
                    break;
                case 7:
                    this.f7065d = typedArrayObtainStyledAttributes.getFloat(index, this.f7065d);
                    break;
                case 8:
                    this.f7068g = typedArrayObtainStyledAttributes.getInteger(index, this.f7068g);
                    break;
                case 9:
                    this.f7067f = typedArrayObtainStyledAttributes.getFloat(index, this.f7067f);
                    break;
                case 10:
                    int i10 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i10 == 1) {
                        this.f7070i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i10 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f7069h = string;
                        if (string.indexOf("/") > 0) {
                            this.f7070i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f7070i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
