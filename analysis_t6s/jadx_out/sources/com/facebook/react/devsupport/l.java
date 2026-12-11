package com.facebook.react.devsupport;

import android.graphics.Bitmap;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.react.devsupport.interfaces.ErrorType;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.tencent.mars.xlog.Log;
import com.ugreen.uikit.dialog.V;
import com.ugreen.uikit.dialog.Y;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20281b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f20284f;

    public /* synthetic */ l(File file, Bitmap bitmap, int i3, com.ugreen.webview.refactor.k kVar, com.ugreen.webview.refactor.i iVar) {
        this.f20280a = 2;
        this.c = file;
        this.f20282d = bitmap;
        this.f20281b = i3;
        this.f20283e = kVar;
        this.f20284f = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f20280a;
        Object obj = this.f20284f;
        Object obj2 = this.f20283e;
        int i10 = this.f20281b;
        Object obj3 = this.f20282d;
        Object obj4 = this.c;
        switch (i3) {
            case 0:
                DevSupportManagerBase.showNewError$lambda$7((DevSupportManagerBase) obj4, (String) obj3, (StackFrame[]) obj2, i10, (ErrorType) obj);
                break;
            case 1:
                Y y6 = (Y) obj4;
                Eb.b bVar = (Eb.b) obj3;
                V v3 = (V) obj2;
                List list = (List) obj;
                if (y6.f29709n == bVar && y6.f29715t == v3) {
                    y6.f29711p = i10;
                    LinearLayout llIndicator = (LinearLayout) bVar.c;
                    kotlin.jvm.internal.h.f(llIndicator, "llIndicator");
                    y6.H(llIndicator, list.size());
                    y6.I(i10);
                    ((ViewPager2) bVar.f1359d).setCurrentItem(i10, false);
                    y6.f29716u = null;
                    break;
                }
                break;
            default:
                Bitmap bitmap = (Bitmap) obj3;
                com.ugreen.webview.refactor.k kVar = (com.ugreen.webview.refactor.k) obj2;
                com.ugreen.webview.refactor.i iVar = (com.ugreen.webview.refactor.i) obj;
                File file = new File((File) obj4, "ugreen.jpg");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    String absolutePath = file.getAbsolutePath();
                    kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
                    if ("".equals(absolutePath)) {
                        boolean z10 = com.ugreen.common.l.f27667a;
                        Log.e("FatFileHelper", "sendWallPaper imagePath is null");
                        iVar.invoke(0);
                    } else {
                        com.ugreen.unisdk.h6magic.utlis.a.f29932b = kVar;
                        com.ugreen.unisdk.h6magic.utlis.a.c = iVar;
                        com.ugreen.unisdk.h6magic.utlis.a.f(i10, 0, absolutePath);
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i3, Object obj4, int i10) {
        this.f20280a = i10;
        this.c = obj;
        this.f20282d = obj2;
        this.f20283e = obj3;
        this.f20281b = i3;
        this.f20284f = obj4;
    }
}
