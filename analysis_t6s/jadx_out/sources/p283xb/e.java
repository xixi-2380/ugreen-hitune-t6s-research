package p283xb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import p272wb.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p272wb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f38478b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pair[] f38479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f38480e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.ArrayList] */
    public e(d transformer, List dataPoints, String str, b style) {
        ?? arrayList;
        h.g(transformer, "transformer");
        h.g(dataPoints, "dataPoints");
        h.g(style, "style");
        this.f38477a = str;
        this.f38478b = style;
        this.c = new Rect();
        ArrayList arrayList2 = new ArrayList(dataPoints.size());
        ArrayList arrayList3 = new ArrayList(dataPoints.size() * 4);
        if (dataPoints.isEmpty()) {
            arrayList = EmptyList.INSTANCE;
        } else {
            List<MimiTestResults.PTTDataPoint> listY0 = s.Y0(dataPoints, f.f38482b);
            ArrayList arrayList4 = new ArrayList();
            Iterator it = f.f38481a.iterator();
            int iIntValue = Integer.MIN_VALUE;
            int i3 = 0;
            for (MimiTestResults.PTTDataPoint pTTDataPoint : listY0) {
                int i10 = i3 + 1;
                if (pTTDataPoint.getFrequency() > iIntValue) {
                    List list = f.f38481a;
                    iIntValue = it.hasNext() ? ((Number) it.next()).intValue() : Integer.MAX_VALUE;
                    if (pTTDataPoint.getFrequency() > iIntValue || i3 == 0) {
                        arrayList4.add(Integer.valueOf(i3));
                    }
                    while (pTTDataPoint.getFrequency() > iIntValue) {
                        List list2 = f.f38481a;
                        iIntValue = it.hasNext() ? ((Number) it.next()).intValue() : Integer.MAX_VALUE;
                    }
                }
                i3 = i10;
            }
            arrayList4.add(Integer.valueOf(t.a0(listY0) + 1));
            List<Pair> listM1 = s.m1(arrayList4);
            arrayList = new ArrayList(u.h0(listM1));
            for (Pair pair : listM1) {
                arrayList.add(listY0.subList(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue()));
            }
        }
        for (List<MimiTestResults.PTTDataPoint> list3 : arrayList) {
            ArrayList arrayList5 = new ArrayList(u.h0(list3));
            for (MimiTestResults.PTTDataPoint point : list3) {
                h.g(point, "point");
                arrayList5.add(new Pair(Float.valueOf(transformer.f38247a.a(Integer.valueOf(point.getFrequency()))), Float.valueOf(transformer.f38248b.a(Double.valueOf(point.getThreshold())))));
            }
            arrayList2.addAll(arrayList5);
            for (Pair pair2 : s.m1(arrayList5)) {
                Pair pair3 = (Pair) pair2.component1();
                Pair pair4 = (Pair) pair2.component2();
                h.g(pair3, "<this>");
                arrayList3.add(Float.valueOf(((Number) pair3.getFirst()).floatValue()));
                arrayList3.add(Float.valueOf(((Number) pair3.getSecond()).floatValue()));
                h.g(pair4, "<this>");
                arrayList3.add(Float.valueOf(((Number) pair4.getFirst()).floatValue()));
                arrayList3.add(Float.valueOf(((Number) pair4.getSecond()).floatValue()));
            }
        }
        this.f38479d = (Pair[]) arrayList2.toArray(new Pair[0]);
        this.f38480e = s.c1(arrayList3);
    }

    @Override // p272wb.e
    public final void c(Canvas canvas) {
        Pair[] pairArr = this.f38479d;
        if (pairArr.length == 0) {
            return;
        }
        b bVar = this.f38478b;
        Paint paint = bVar.f38467a;
        Paint paint2 = bVar.f38468b;
        canvas.drawLines(this.f38480e, paint);
        Pair pair = pairArr[0];
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        String str = this.f38477a;
        int length = str.length();
        Rect rect = this.c;
        paint2.getTextBounds(str, 0, length, rect);
        canvas.drawCircle(fFloatValue, fFloatValue2, bVar.f38469d, bVar.f38467a);
        canvas.drawText(str, fFloatValue - (rect.width() / 2.0f), (rect.height() / 2.0f) + fFloatValue2, paint2);
    }
}
