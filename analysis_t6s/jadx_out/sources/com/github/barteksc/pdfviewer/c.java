package com.github.barteksc.pdfviewer;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.Log;
import android.util.SizeF;
import androidx.appcompat.widget.y1;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.gson.Gson;
import com.yalantis.ucrop.view.CropImageView;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.util.Size;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f20471b;
    public PdfiumCore c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J3.a f20473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f20474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f20475g;

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        try {
            f fVar = (f) this.f20471b.get();
            if (fVar == null) {
                return new NullPointerException("pdfView == null");
            }
            this.f20475g = new i(this.c, this.f20473e.r(fVar.getContext(), this.c, this.f20472d), fVar.getPageFitPolicy(), new Size(fVar.getWidth(), fVar.getHeight()), this.f20474f, fVar.w, fVar.f20533y, fVar.getSpacingPx(), fVar.f20509I, fVar.f20531u, fVar.x);
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.f20470a = true;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Throwable th = (Throwable) obj;
        f fVar = (f) this.f20471b.get();
        if (fVar != null) {
            if (th != null) {
                fVar.f20523m = PDFView$State.ERROR;
                org.wonday.pdf.a aVar = (org.wonday.pdf.a) fVar.f20528r.f8008b;
                fVar.r();
                fVar.invalidate();
                if (aVar == null) {
                    Log.e("PDFView", "load pdf error", th);
                    return;
                }
                WritableMap writableMapCreateMap = Arguments.createMap();
                if (th.getMessage().contains("Password required or incorrect password")) {
                    writableMapCreateMap.putString("message", "error|Password required or incorrect password.");
                } else {
                    writableMapCreateMap.putString("message", "error|" + th.getMessage());
                }
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) aVar.getContext(), aVar.getId());
                De.a aVar2 = new De.a(UIManagerHelper.getSurfaceId(aVar), aVar.getId(), writableMapCreateMap, 0);
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(aVar2);
                    return;
                }
                return;
            }
            if (this.f20470a) {
                return;
            }
            i iVar = this.f20475g;
            fVar.f20523m = PDFView$State.LOADED;
            fVar.f20519g = iVar;
            if (fVar.f20525o == null) {
                fVar.f20525o = new HandlerThread("PDF renderer");
            }
            if (!fVar.f20525o.isAlive()) {
                fVar.f20525o.start();
            }
            l lVar = new l(fVar.f20525o.getLooper());
            lVar.f20574b = new RectF();
            lVar.c = new Rect();
            lVar.f20575d = new Matrix();
            lVar.f20573a = fVar;
            fVar.f20526p = lVar;
            lVar.f20576e = true;
            fVar.f20518f.f20481g = true;
            y1 y1Var = fVar.f20528r;
            int i3 = iVar.c;
            org.wonday.pdf.a aVar3 = (org.wonday.pdf.a) y1Var.f8007a;
            if (aVar3 != null) {
                i iVar2 = aVar3.f20519g;
                SizeF sizeF = iVar2 == null ? new SizeF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) : iVar2.g(0);
                float width = sizeF.getWidth();
                float height = sizeF.getHeight();
                aVar3.k = aVar3.f36919P;
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString("message", "loadComplete|" + i3 + "|" + width + "|" + height + "|" + new Gson().toJson(aVar3.getTableOfContents()));
                EventDispatcher eventDispatcherForReactTag2 = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) aVar3.getContext(), aVar3.getId());
                De.a aVar4 = new De.a(UIManagerHelper.getSurfaceId(aVar3), aVar3.getId(), writableMapCreateMap2, 0);
                if (eventDispatcherForReactTag2 != null) {
                    eventDispatcherForReactTag2.dispatchEvent(aVar4);
                }
            }
            fVar.l(fVar.f20532v);
        }
    }
}
