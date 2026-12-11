package p135k5;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.a;
import com.google.zxing.e;
import com.google.zxing.f;
import com.google.zxing.g;
import com.google.zxing.h;
import java.util.List;
import java.util.Map;
import p208q5.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {
    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[LOOP:0: B:38:0x006c->B:39:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    @Override // com.google.zxing.e
    public final f a(a aVar, Map map) throws NotFoundException, FormatException {
        g[] gVarArr;
        int i3;
        NotFoundException notFoundException;
        g[] gVarArr2;
        int i10;
        FormatException formatException;
        g[] gVarArr3;
        f fVar;
        List list;
        String str;
        h hVar;
        p147l5.a aVar2 = new p147l5.a(aVar.a());
        c cVarA = null;
        try {
            a aVarA = aVar2.a(false);
            gVarArr = aVarA.f33763b;
            try {
                i3 = aVarA.f33766f;
                try {
                    i10 = i3;
                    formatException = null;
                    cVarA = new com.google.zxing.aztec.decoder.b().a(aVarA);
                    gVarArr2 = gVarArr;
                    notFoundException = null;
                } catch (FormatException e10) {
                    e = e10;
                    i10 = i3;
                    formatException = e;
                    gVarArr2 = gVarArr;
                    notFoundException = null;
                } catch (NotFoundException e11) {
                    e = e11;
                    g[] gVarArr4 = gVarArr;
                    notFoundException = e;
                    gVarArr2 = gVarArr4;
                    i10 = i3;
                    formatException = null;
                }
            } catch (FormatException e12) {
                e = e12;
                i3 = 0;
                i10 = i3;
                formatException = e;
                gVarArr2 = gVarArr;
                notFoundException = null;
                if (cVarA == null) {
                    try {
                        a aVarA2 = aVar2.a(true);
                        gVarArr2 = aVarA2.f33763b;
                        i10 = aVarA2.f33766f;
                        cVarA = new com.google.zxing.aztec.decoder.b().a(aVarA2);
                    } catch (FormatException | NotFoundException e13) {
                        if (notFoundException != null) {
                            throw notFoundException;
                        }
                        if (formatException != null) {
                            throw formatException;
                        }
                        throw e13;
                    }
                }
                gVarArr3 = gVarArr2;
                int i11 = i10;
                if (map != null) {
                    for (g gVar : gVarArr3) {
                        hVar.a(gVar);
                    }
                }
                String str2 = cVarA.f37405b;
                byte[] bArr = cVarA.f37404a;
                BarcodeFormat barcodeFormat = BarcodeFormat.AZTEC;
                System.currentTimeMillis();
                fVar = new f(str2, bArr, gVarArr3, barcodeFormat, 0);
                list = cVarA.c;
                if (list != null) {
                    fVar.b(ResultMetadataType.BYTE_SEGMENTS, list);
                }
                str = cVarA.f37406d;
                if (str != null) {
                    fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
                }
                fVar.b(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(cVarA.f37407e.intValue() + i11));
                fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + cVarA.j);
                return fVar;
            } catch (NotFoundException e14) {
                e = e14;
                i3 = 0;
                g[] gVarArr5 = gVarArr;
                notFoundException = e;
                gVarArr2 = gVarArr5;
                i10 = i3;
                formatException = null;
                if (cVarA == null) {
                    a aVarA3 = aVar2.a(true);
                    gVarArr2 = aVarA3.f33763b;
                    i10 = aVarA3.f33766f;
                    cVarA = new com.google.zxing.aztec.decoder.b().a(aVarA3);
                }
                gVarArr3 = gVarArr2;
                int i12 = i10;
                if (map != null) {
                    while (i < r1) {
                        hVar.a(gVar);
                    }
                }
                String str3 = cVarA.f37405b;
                byte[] bArr2 = cVarA.f37404a;
                BarcodeFormat barcodeFormat2 = BarcodeFormat.AZTEC;
                System.currentTimeMillis();
                fVar = new f(str3, bArr2, gVarArr3, barcodeFormat2, 0);
                list = cVarA.c;
                if (list != null) {
                    fVar.b(ResultMetadataType.BYTE_SEGMENTS, list);
                }
                str = cVarA.f37406d;
                if (str != null) {
                    fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
                }
                fVar.b(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(cVarA.f37407e.intValue() + i12));
                fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + cVarA.j);
                return fVar;
            }
        } catch (FormatException e15) {
            e = e15;
            gVarArr = null;
        } catch (NotFoundException e16) {
            e = e16;
            gVarArr = null;
        }
        if (cVarA == null) {
            a aVarA4 = aVar2.a(true);
            gVarArr2 = aVarA4.f33763b;
            i10 = aVarA4.f33766f;
            cVarA = new com.google.zxing.aztec.decoder.b().a(aVarA4);
        }
        gVarArr3 = gVarArr2;
        int i13 = i10;
        if (map != null && (hVar = (h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            while (i < r1) {
                hVar.a(gVar);
            }
        }
        String str4 = cVarA.f37405b;
        byte[] bArr3 = cVarA.f37404a;
        BarcodeFormat barcodeFormat3 = BarcodeFormat.AZTEC;
        System.currentTimeMillis();
        fVar = new f(str4, bArr3, gVarArr3, barcodeFormat3, 0);
        list = cVarA.c;
        if (list != null) {
            fVar.b(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        str = cVarA.f37406d;
        if (str != null) {
            fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        fVar.b(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(cVarA.f37407e.intValue() + i13));
        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + cVarA.j);
        return fVar;
    }

    @Override // com.google.zxing.e
    public final void reset() {
    }
}
