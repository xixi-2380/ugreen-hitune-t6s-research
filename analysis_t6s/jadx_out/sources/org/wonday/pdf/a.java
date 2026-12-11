package org.wonday.pdf;

import F3.b;
import G1.d;
import J.c;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.github.barteksc.pdfviewer.e;
import com.github.barteksc.pdfviewer.f;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.quick.qt.analytics.pro.j;
import io.legere.pdfiumandroid.PdfDocument;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends f implements b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f36917N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f36918O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f36919P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f36920Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f36921R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public String f36922S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f36923T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f36924U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f36925W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f36926a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f36927b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f36928c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f36929d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public FitPolicy f36930e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f36931f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f36932g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f36933h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f36934i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f36935j0;
    public float k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f36936l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f36937m0;

    private void setTouchesEnabled(boolean z10) {
        w(this, z10);
    }

    public static void w(View view, boolean z10) {
        if (z10) {
            view.setOnTouchListener(null);
        } else {
            view.setOnTouchListener(new M4.f(2));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                w(viewGroup.getChildAt(i3), z10);
            }
        }
    }

    @Override // F3.b
    public final void a(H3.a aVar) {
        PdfDocument.Link link = aVar.f2411a;
        String uri = link.getUri();
        Integer destPageIdx = link.getDestPageIdx();
        if (uri == null || uri.isEmpty()) {
            if (destPageIdx != null) {
                l(destPageIdx.intValue());
                return;
            }
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", "linkPressed|".concat(uri));
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) getContext(), getId());
        De.a aVar2 = new De.a(UIManagerHelper.getSurfaceId(this), getId(), writableMapCreateMap, 0);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(aVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f20522l) {
            v();
        }
    }

    @Override // com.github.barteksc.pdfviewer.f, android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        if ((i3 <= 0 || i10 <= 0) && this.f36936l0 <= 0 && this.f36937m0 <= 0) {
            return;
        }
        super.onSizeChanged(i3, i10, this.f36936l0, this.f36937m0);
        this.f36936l0 = i3;
        this.f36937m0 = i10;
    }

    public void setEnableAnnotationRendering(boolean z10) {
        this.f36925W = z10;
    }

    public void setEnableAntialiasing(boolean z10) {
        this.V = z10;
    }

    public void setEnableDoubleTapZoom(boolean z10) {
        this.f36926a0 = z10;
    }

    public void setEnablePaging(boolean z10) {
        if (z10) {
            this.f36927b0 = true;
            this.f36928c0 = true;
            this.f36929d0 = true;
        } else {
            this.f36927b0 = false;
            this.f36928c0 = false;
            this.f36929d0 = false;
        }
    }

    public void setEnableRTL(boolean z10) {
        this.f36933h0 = z10;
    }

    public void setFitPolicy(int i3) {
        if (i3 == 0) {
            this.f36930e0 = FitPolicy.WIDTH;
        } else if (i3 != 1) {
            this.f36930e0 = FitPolicy.BOTH;
        } else {
            this.f36930e0 = FitPolicy.HEIGHT;
        }
    }

    public void setHorizontal(boolean z10) {
        this.f36918O = z10;
    }

    public void setMaxScale(float f10) {
        this.f36921R = f10;
    }

    public void setMinScale(float f10) {
        this.f36920Q = f10;
    }

    public void setPage(int i3) {
        int iMax = Math.max(i3, 1);
        this.f36917N = iMax;
        l(iMax - 1);
    }

    public void setPassword(String str) {
        this.f36924U = str;
    }

    public void setPath(String str) {
        this.f36922S = str;
    }

    public void setScale(float f10) {
        this.f36919P = f10;
    }

    public void setScrollEnabled(boolean z10) {
        this.f36932g0 = z10;
    }

    public void setSinglePage(boolean z10) {
        this.f36931f0 = z10;
    }

    public void setSpacing(int i3) {
        this.f36923T = i3;
    }

    public final void v() {
        e eVar;
        Log.d("PdfView", "drawPdf path:" + this.f36922S + " " + this.f36917N);
        if (this.f36922S != null) {
            setMinZoom(this.f36920Q);
            setMaxZoom(this.f36921R);
            setMidZoom((this.f36921R + this.f36920Q) / 2.0f);
            c.f2839b = this.f36920Q;
            c.f2838a = this.f36921R;
            if (this.f36922S.startsWith("content://")) {
                try {
                    InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(Uri.parse(this.f36922S));
                    d dVar = new d(8);
                    dVar.f2105b = inputStreamOpenInputStream;
                    eVar = new e(this, dVar);
                } catch (FileNotFoundException e10) {
                    throw new RuntimeException(e10.getMessage());
                }
            } else {
                String str = this.f36922S;
                Uri uriFromFile = Uri.parse(str);
                if (uriFromFile.getScheme() == null || uriFromFile.getScheme().isEmpty()) {
                    uriFromFile = Uri.fromFile(new File(str));
                }
                Ac.e eVar2 = new Ac.e(7, false);
                eVar2.f161b = uriFromFile;
                eVar = new e(this, eVar2);
            }
            eVar.f20490l = this.f36917N - 1;
            eVar.f20491m = this.f36918O;
            eVar.f20488h = this;
            eVar.f20486f = this;
            eVar.f20487g = this;
            eVar.f20485e = this;
            eVar.f20489i = this;
            eVar.f20495q = this.f36923T;
            eVar.f20493o = this.f36924U;
            eVar.f20494p = this.V;
            eVar.f20497s = this.f36930e0;
            eVar.f20499u = this.f36929d0;
            eVar.f20496r = this.f36927b0;
            eVar.f20498t = this.f36928c0;
            boolean z10 = this.f36931f0;
            eVar.c = !z10 && this.f36932g0;
            eVar.f20484d = !z10 && this.f36926a0;
            eVar.f20492n = this.f36925W;
            eVar.k = this;
            if (this.f36933h0) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(new File(this.f36922S), ClientDefaults.MAX_MSG_SIZE);
                    PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptorOpen);
                    int pageCount = pdfRenderer.getPageCount();
                    pdfRenderer.close();
                    parcelFileDescriptorOpen.close();
                    int[] iArr = new int[pageCount];
                    for (int i3 = 0; i3 < pageCount; i3++) {
                        iArr[i3] = (pageCount - 1) - i3;
                    }
                    eVar.f20483b = iArr;
                    if (this.f36917N != 1) {
                        this.f36917N = pageCount;
                    }
                } catch (IOException e11) {
                    Log.e(j.ai, "error while reading PDF", e11);
                }
            }
            if (this.f36931f0) {
                eVar.f20483b = new int[]{this.f36917N - 1};
                setTouchesEnabled(false);
            } else {
                eVar.j = this;
            }
            eVar.a();
        }
    }
}
