package P5;

import C4.w;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.r;
import com.journeyapps.barcodescanner.s;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4031b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f4030a = i3;
        this.f4031b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        B5.b bVar;
        com.google.zxing.d dVar;
        com.google.zxing.f fVarB;
        switch (this.f4030a) {
            case 0:
                int i3 = message.what;
                c cVar = (c) this.f4031b;
                cVar.getClass();
                if (i3 != 1) {
                    return false;
                }
                cVar.b();
                return true;
            case 1:
                X1.h hVar = (X1.h) this.f4031b;
                int i10 = message.what;
                if (i10 == 1) {
                    hVar.b((X1.f) message.obj);
                    return true;
                }
                if (i10 == 2) {
                    hVar.f5620d.f((X1.f) message.obj);
                }
                return false;
            case 2:
                BarcodeView barcodeView = (BarcodeView) this.f4031b;
                com.journeyapps.barcodescanner.f fVar = barcodeView.f23649y;
                int i11 = message.what;
                if (i11 != R.id.zxing_prewiew_size_ready) {
                    if (i11 == R.id.zxing_camera_error) {
                        Exception exc = (Exception) message.obj;
                        if (barcodeView.f23630a != null) {
                            barcodeView.g();
                            fVar.c(exc);
                        }
                    } else if (i11 == R.id.zxing_camera_closed) {
                        fVar.a();
                    }
                    return false;
                }
                r rVar = (r) message.obj;
                barcodeView.f23640n = rVar;
                r rVar2 = barcodeView.f23639m;
                if (rVar2 != null) {
                    if (rVar == null || (bVar = barcodeView.k) == null) {
                        barcodeView.f23644r = null;
                        barcodeView.f23643q = null;
                        barcodeView.f23641o = null;
                        throw new IllegalStateException("containerSize or previewSize is not set yet");
                    }
                    int i12 = rVar.f23670a;
                    int i13 = rVar.f23671b;
                    int i14 = rVar2.f23670a;
                    int i15 = rVar2.f23671b;
                    Rect rectB = ((l) bVar.c).b(rVar, (r) bVar.f320b);
                    if (rectB.width() > 0 && rectB.height() > 0) {
                        barcodeView.f23641o = rectB;
                        Rect rect = new Rect(0, 0, i14, i15);
                        Rect rect2 = barcodeView.f23641o;
                        Rect rect3 = new Rect(rect);
                        rect3.intersect(rect2);
                        if (barcodeView.f23645s != null) {
                            rect3.inset(Math.max(0, (rect3.width() - barcodeView.f23645s.f23670a) / 2), Math.max(0, (rect3.height() - barcodeView.f23645s.f23671b) / 2));
                        } else {
                            int iMin = (int) Math.min(((double) rect3.width()) * barcodeView.f23646t, ((double) rect3.height()) * barcodeView.f23646t);
                            rect3.inset(iMin, iMin);
                            if (rect3.height() > rect3.width()) {
                                rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                            }
                        }
                        barcodeView.f23643q = rect3;
                        Rect rect4 = new Rect(barcodeView.f23643q);
                        Rect rect5 = barcodeView.f23641o;
                        rect4.offset(-rect5.left, -rect5.top);
                        Rect rect6 = new Rect((rect4.left * i12) / barcodeView.f23641o.width(), (rect4.top * i13) / barcodeView.f23641o.height(), (rect4.right * i12) / barcodeView.f23641o.width(), (rect4.bottom * i13) / barcodeView.f23641o.height());
                        barcodeView.f23644r = rect6;
                        if (rect6.width() <= 0 || barcodeView.f23644r.height() <= 0) {
                            barcodeView.f23644r = null;
                            barcodeView.f23643q = null;
                            Log.w("g", "Preview frame is too small");
                        } else {
                            fVar.e();
                        }
                    }
                    barcodeView.requestLayout();
                    barcodeView.e();
                }
                return true;
            case 3:
                L8.a aVar = (L8.a) this.f4031b;
                org.bouncycastle.jcajce.util.a aVar2 = (org.bouncycastle.jcajce.util.a) aVar.j;
                f fVar2 = (f) aVar.f3205b;
                int i16 = message.what;
                if (i16 != R.id.zxing_decode) {
                    int i17 = 0;
                    if (i16 != R.id.zxing_preview_failed) {
                        return true;
                    }
                    fVar2.f4050h.post(new d(fVar2, aVar2, i17));
                    return true;
                }
                s sVar = (s) message.obj;
                Handler handler = (Handler) aVar.f3208f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Rect rect7 = (Rect) aVar.f3209g;
                sVar.f23674d = rect7;
                w wVar = sVar.f23672a;
                int i18 = wVar.c;
                if (rect7 == null) {
                    dVar = null;
                } else {
                    int i19 = sVar.c;
                    byte[] bArr = wVar.f646b;
                    int i20 = wVar.f647d;
                    if (i19 == 90) {
                        byte[] bArr2 = new byte[i18 * i20];
                        int i21 = 0;
                        for (int i22 = 0; i22 < i18; i22++) {
                            for (int i23 = i20 - 1; i23 >= 0; i23--) {
                                bArr2[i21] = bArr[(i23 * i18) + i22];
                                i21++;
                            }
                        }
                        wVar = new w(i20, i18, 1, bArr2);
                    } else if (i19 == 180) {
                        int i24 = i18 * i20;
                        byte[] bArr3 = new byte[i24];
                        int i25 = i24 - 1;
                        for (int i26 = 0; i26 < i24; i26++) {
                            bArr3[i25] = bArr[i26];
                            i25--;
                        }
                        wVar = new w(i18, i20, 1, bArr3);
                    } else if (i19 == 270) {
                        int i27 = i18 * i20;
                        byte[] bArr4 = new byte[i27];
                        int i28 = i27 - 1;
                        for (int i29 = 0; i29 < i18; i29++) {
                            for (int i30 = i20 - 1; i30 >= 0; i30--) {
                                bArr4[i28] = bArr[(i30 * i18) + i29];
                                i28--;
                            }
                        }
                        wVar = new w(i20, i18, 1, bArr4);
                    }
                    Rect rect8 = sVar.f23674d;
                    byte[] bArr5 = wVar.f646b;
                    int i31 = wVar.c;
                    int iWidth = rect8.width();
                    int iHeight = rect8.height();
                    byte[] bArr6 = new byte[iWidth * iHeight];
                    int i32 = (rect8.top * i31) + rect8.left;
                    int i33 = 0;
                    while (i33 < iHeight) {
                        int i34 = i33;
                        System.arraycopy(bArr5, i32, bArr6, i34 * iWidth, iWidth);
                        i32 += i31;
                        i33 = i34 + 1;
                    }
                    dVar = new com.google.zxing.d(bArr6, iWidth, iHeight, 0, 0, iWidth, iHeight);
                }
                if (dVar != null) {
                    com.journeyapps.barcodescanner.l lVar = (com.journeyapps.barcodescanner.l) aVar.f3207e;
                    com.google.zxing.a aVarB = lVar.b(dVar);
                    com.google.zxing.c cVar2 = lVar.f23667a;
                    lVar.f23668b.clear();
                    try {
                        if (cVar2 != null) {
                            if (cVar2.f22131b == null) {
                                cVar2.c(null);
                            }
                            fVarB = cVar2.b(aVarB);
                        } else {
                            cVar2.c(null);
                            fVarB = cVar2.b(aVarB);
                        }
                        cVar2.reset();
                    } catch (Exception unused) {
                        cVar2.reset();
                        fVarB = null;
                    } catch (Throwable th) {
                        cVar2.reset();
                        throw th;
                    }
                } else {
                    fVarB = null;
                }
                if (fVarB != null) {
                    Log.d(az.av, "Found barcode in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    if (handler != null) {
                        com.journeyapps.barcodescanner.b bVar2 = new com.journeyapps.barcodescanner.b();
                        bVar2.f23622a = fVarB;
                        bVar2.f23623b = sVar;
                        Message messageObtain = Message.obtain(handler, R.id.zxing_decode_succeeded, bVar2);
                        messageObtain.setData(new Bundle());
                        messageObtain.sendToTarget();
                    }
                } else if (handler != null) {
                    Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
                }
                if (handler != null) {
                    com.journeyapps.barcodescanner.l lVar2 = (com.journeyapps.barcodescanner.l) aVar.f3207e;
                    lVar2.getClass();
                    ArrayList<com.google.zxing.g> arrayList = new ArrayList(lVar2.f23668b);
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    for (com.google.zxing.g gVar : arrayList) {
                        float f10 = 1;
                        float f11 = gVar.f22156a * f10;
                        Rect rect9 = sVar.f23674d;
                        float f12 = f11 + rect9.left;
                        float f13 = (gVar.f22157b * f10) + rect9.top;
                        if (sVar.f23675e) {
                            f12 = i18 - f12;
                        }
                        arrayList2.add(new com.google.zxing.g(f12, f13));
                    }
                    Message.obtain(handler, R.id.zxing_possible_result_points, arrayList2).sendToTarget();
                }
                fVar2.f4050h.post(new d(fVar2, aVar2, 0));
                return true;
            default:
                if (message.what != 0) {
                    return false;
                }
                D1.e eVar = (D1.e) this.f4031b;
                p060e5.i iVar = (p060e5.i) message.obj;
                synchronized (eVar.f801b) {
                    if (((p060e5.i) eVar.f802d) == iVar || ((p060e5.i) eVar.f803e) == iVar) {
                        eVar.p(iVar, 2);
                    }
                    break;
                }
                return true;
        }
    }
}
