package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f11391b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f11392d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11393e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11394f = -1;

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:74:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    public final X1.b a(MotionEvent motionEvent, androidx.compose.ui.platform.r rVar) {
        long j;
        int i3;
        int i10;
        long jValueAt;
        long j2;
        long jQ;
        long jA;
        long jB;
        int toolType;
        int i11;
        int historySize;
        int i12;
        char c;
        char c10;
        long jB2;
        float historicalX;
        int i13;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f11391b;
        SparseBooleanArray sparseBooleanArray = this.c;
        if (actionMasked == 3) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f11393e || source != this.f11394f) {
                this.f11393e = toolType2;
                this.f11394f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j3 = this.f11390a;
                this.f11390a = j3 + 1;
                sparseLongArray.put(pointerId, j3);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j9 = this.f11390a;
                j = 1;
                this.f11390a = j9 + 1;
                sparseLongArray.put(pointerId2, j9);
            } else {
                j = 1;
            }
        }
        boolean z10 = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z11 = actionMasked == 8;
        if (z10) {
            i3 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i3 = 1;
        }
        int actionIndex2 = actionMasked != i3 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f11392d;
        arrayList.clear();
        long j10 = j;
        int pointerCount = motionEvent.getPointerCount();
        int i14 = 0;
        while (i14 < pointerCount) {
            boolean z12 = (z10 || i14 == actionIndex2 || (z11 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i14);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j11 = this.f11390a;
                this.f11390a = j11 + j10;
                sparseLongArray.put(pointerId3, j11);
                jValueAt = j11;
            }
            float pressure = motionEvent.getPressure(i14);
            long jB3 = p000a.a.b(motionEvent.getX(i14), motionEvent.getY(i14));
            long jA2 = F.c.a(3, jB3);
            if (i14 == 0) {
                jA = p000a.a.b(motionEvent.getRawX(), motionEvent.getRawY());
                jB = rVar.B(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = f.f11395a.a(motionEvent, i14);
                    jB = rVar.B(jA);
                } else {
                    j2 = jB3;
                    jQ = rVar.q(jB3);
                }
                toolType = motionEvent.getToolType(i14);
                if (toolType == 0) {
                    i11 = 0;
                } else if (toolType != 1) {
                    i13 = 2;
                    if (toolType != 2) {
                        if (toolType != 3) {
                            i13 = 4;
                            if (toolType != 4) {
                                i11 = 0;
                            }
                        }
                        i11 = i13;
                    } else {
                        i11 = 3;
                    }
                } else {
                    i11 = 1;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i12 = 0; i12 < historySize; i12++) {
                    historicalX = motionEvent.getHistoricalX(i14, i12);
                    float historicalY = motionEvent.getHistoricalY(i14, i12);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long jB4 = p000a.a.b(historicalX, historicalY);
                        arrayList2.add(new d(motionEvent.getHistoricalEventTime(i12), jB4, jB4));
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c10 = '\n';
                    c = '\t';
                    jB2 = p000a.a.b(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + CropImageView.DEFAULT_ASPECT_RATIO);
                } else {
                    c = '\t';
                    c10 = '\n';
                    jB2 = F.c.f1550b;
                }
                arrayList.add(new q(jValueAt, motionEvent.getEventTime(), jQ, j2, z12, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i14), false), arrayList2, jB2, jA2));
                i14++;
                z10 = z10;
                z11 = z11;
            }
            jQ = jA;
            j2 = jB;
            toolType = motionEvent.getToolType(i14);
            if (toolType == 0) {
                i11 = 0;
            } else if (toolType != 1) {
                i13 = 2;
                if (toolType != 2) {
                    if (toolType != 3) {
                        i13 = 4;
                        if (toolType != 4) {
                            i11 = 0;
                        }
                    }
                    i11 = i13;
                } else {
                    i11 = 3;
                }
            } else {
                i11 = 1;
            }
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i12 < historySize) {
                historicalX = motionEvent.getHistoricalX(i14, i12);
                float historicalY2 = motionEvent.getHistoricalY(i14, i12);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c10 = '\n';
                c = '\t';
                jB2 = p000a.a.b(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + CropImageView.DEFAULT_ASPECT_RATIO);
            } else {
                c = '\t';
                c10 = '\n';
                jB2 = F.c.f1550b;
            }
            arrayList.add(new q(jValueAt, motionEvent.getEventTime(), jQ, j2, z12, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i14), false), arrayList3, jB2, jA2));
            i14++;
            z10 = z10;
            z11 = z11;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i10 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i10 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i15 = i10;
                while (true) {
                    if (i15 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i15) == iKeyAt) {
                        break;
                    }
                    i15++;
                }
            }
        }
        motionEvent.getEventTime();
        return new X1.b(17, arrayList, motionEvent);
    }
}
