package com.google.zxing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {
    public static final e[] c = new e[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f22130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e[] f22131b;

    @Override // com.google.zxing.e
    public final f a(a aVar, Map map) {
        c(map);
        return b(aVar);
    }

    public final f b(a aVar) throws NotFoundException {
        e[] eVarArr = this.f22131b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                try {
                    return eVar.a(aVar, this.f22130a);
                } catch (ReaderException unused) {
                }
            }
            Map map = this.f22130a;
            if (map != null && map.containsKey(DecodeHintType.ALSO_INVERTED)) {
                p208q5.b bVarA = aVar.a();
                int length = bVarA.f37403d.length;
                for (int i3 = 0; i3 < length; i3++) {
                    int[] iArr = bVarA.f37403d;
                    iArr[i3] = ~iArr[i3];
                }
                for (e eVar2 : this.f22131b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    try {
                        return eVar2.a(aVar, this.f22130a);
                    } catch (ReaderException unused2) {
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void c(Map map) {
        this.f22130a = map;
        boolean z10 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z11 = collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF) || collection.contains(BarcodeFormat.RSS_14) || collection.contains(BarcodeFormat.RSS_EXPANDED);
            if (z11 && !z10) {
                arrayList.add(new com.google.zxing.oned.g(map, 0));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new C5.a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new p244t5.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new p135k5.b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new p302z5.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new p261v5.a());
            }
            if (z11 && z10) {
                arrayList.add(new com.google.zxing.oned.g(map, 0));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new com.google.zxing.oned.g(map, 0));
            }
            arrayList.add(new C5.a());
            arrayList.add(new p244t5.a());
            arrayList.add(new p135k5.b());
            arrayList.add(new p302z5.b());
            arrayList.add(new p261v5.a());
            if (z10) {
                arrayList.add(new com.google.zxing.oned.g(map, 0));
            }
        }
        this.f22131b = (e[]) arrayList.toArray(c);
    }

    @Override // com.google.zxing.e
    public final void reset() {
        e[] eVarArr = this.f22131b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                eVar.reset();
            }
        }
    }
}
