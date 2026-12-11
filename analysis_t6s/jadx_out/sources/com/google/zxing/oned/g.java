package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends h {
    public static final h[] c = new h[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k[] f22184d = new k[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h[] f22186b;

    public g(Map map, int i3) {
        this.f22185a = i3;
        switch (i3) {
            case 1:
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                ArrayList arrayList = new ArrayList();
                if (collection != null) {
                    if (collection.contains(BarcodeFormat.EAN_13)) {
                        arrayList.add(new e(0));
                    } else if (collection.contains(BarcodeFormat.UPC_A)) {
                        arrayList.add(new e(3));
                    }
                    if (collection.contains(BarcodeFormat.EAN_8)) {
                        arrayList.add(new e(2));
                    }
                    if (collection.contains(BarcodeFormat.UPC_E)) {
                        arrayList.add(new e(1));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new e(0));
                    arrayList.add(new e(2));
                    arrayList.add(new e(1));
                }
                this.f22186b = (k[]) arrayList.toArray(f22184d);
                break;
            default:
                Collection collection2 = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                boolean z10 = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
                ArrayList arrayList2 = new ArrayList();
                if (collection2 != null) {
                    if (collection2.contains(BarcodeFormat.EAN_13) || collection2.contains(BarcodeFormat.UPC_A) || collection2.contains(BarcodeFormat.EAN_8) || collection2.contains(BarcodeFormat.UPC_E)) {
                        arrayList2.add(new g(map, 1));
                    }
                    if (collection2.contains(BarcodeFormat.CODE_39)) {
                        arrayList2.add(new c(z10));
                    }
                    if (collection2.contains(BarcodeFormat.CODE_93)) {
                        arrayList2.add(new d());
                    }
                    if (collection2.contains(BarcodeFormat.CODE_128)) {
                        arrayList2.add(new b());
                    }
                    if (collection2.contains(BarcodeFormat.ITF)) {
                        arrayList2.add(new f());
                    }
                    if (collection2.contains(BarcodeFormat.CODABAR)) {
                        arrayList2.add(new a());
                    }
                    if (collection2.contains(BarcodeFormat.RSS_14)) {
                        arrayList2.add(new p279x5.e());
                    }
                    if (collection2.contains(BarcodeFormat.RSS_EXPANDED)) {
                        arrayList2.add(new p291y5.c());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new g(map, 1));
                    arrayList2.add(new c(false));
                    arrayList2.add(new a());
                    arrayList2.add(new d());
                    arrayList2.add(new b());
                    arrayList2.add(new f());
                    arrayList2.add(new p279x5.e());
                    arrayList2.add(new p291y5.c());
                }
                this.f22186b = (h[]) arrayList2.toArray(c);
                break;
        }
    }

    @Override // com.google.zxing.oned.h
    public final com.google.zxing.f b(int i3, p208q5.a aVar, Map map) throws NotFoundException {
        switch (this.f22185a) {
            case 0:
                for (h hVar : this.f22186b) {
                    try {
                        return hVar.b(i3, aVar, map);
                    } catch (ReaderException unused) {
                    }
                }
                throw NotFoundException.getNotFoundInstance();
            default:
                int[] iArrM = k.m(aVar);
                for (k kVar : (k[]) this.f22186b) {
                    try {
                        com.google.zxing.f fVarK = kVar.k(i3, aVar, iArrM, map);
                        boolean z10 = fVarK.f22154d == BarcodeFormat.EAN_13 && fVarK.f22152a.charAt(0) == '0';
                        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                        boolean z11 = collection == null || collection.contains(BarcodeFormat.UPC_A);
                        if (!z10 || !z11) {
                            return fVarK;
                        }
                        com.google.zxing.f fVar = new com.google.zxing.f(fVarK.f22152a.substring(1), fVarK.f22153b, fVarK.c, BarcodeFormat.UPC_A);
                        fVar.a(fVarK.f22155e);
                        return fVar;
                    } catch (ReaderException unused2) {
                    }
                }
                throw NotFoundException.getNotFoundInstance();
        }
    }

    @Override // com.google.zxing.oned.h, com.google.zxing.e
    public final void reset() {
        switch (this.f22185a) {
            case 0:
                for (h hVar : this.f22186b) {
                    hVar.reset();
                }
                break;
            default:
                for (k kVar : (k[]) this.f22186b) {
                    kVar.getClass();
                }
                break;
        }
    }
}
