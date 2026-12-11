package Ba;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.lazy.staggeredgrid.n;
import androidx.core.view.D;
import androidx.recyclerview.widget.AbstractC0995n0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.G;
import androidx.recyclerview.widget.K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.M0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f401b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f402d;

    public l(int i3, b bVar, i iVar) {
        this.f400a = 0;
        this.c = iVar;
        this.f401b = i3;
        this.f402d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i3;
        switch (this.f400a) {
            case 0:
                i iVar = (i) this.c;
                File file = new File(k.f398a);
                if (!file.exists()) {
                    boolean zMkdirs = file.mkdirs();
                    StringBuilder sb2 = new StringBuilder("文件创建");
                    sb2.append(zMkdirs ? "成功" : "失败");
                    sb2.append("-");
                    sb2.append(k.f398a);
                    p169n2.a.e("HttpUtil", sb2.toString());
                }
                j jVar = k.f399b;
                if (jVar != null) {
                    jVar.c();
                }
                int iLastIndexOf = iVar.c.lastIndexOf("/");
                String strReplace = iVar.f394d;
                boolean zIsEmpty = TextUtils.isEmpty(strReplace);
                int i10 = this.f401b;
                if (zIsEmpty) {
                    String str = iVar.c;
                    strReplace = str.substring(iLastIndexOf + 1, str.length());
                } else if (strReplace.endsWith("bin") && i10 == 1004) {
                    strReplace = strReplace.replace("bin", "jpg");
                }
                String strP = d1.p(k.f398a, strReplace, new StringBuilder());
                if (i10 == 1004) {
                    k.f398a = d1.p(k.f398a, "js_download/", new StringBuilder());
                    strP = d1.p(k.f398a, strReplace, new StringBuilder());
                }
                File file2 = new File(k.f398a);
                if (!file2.exists()) {
                    boolean zMkdirs2 = file2.mkdirs();
                    StringBuilder sb3 = new StringBuilder("文件创建");
                    sb3.append(zMkdirs2 ? "成功" : "失败");
                    sb3.append("-");
                    sb3.append(k.f398a);
                    p169n2.a.e("HttpUtil", sb3.toString());
                }
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(iVar.c).openConnection();
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    int contentLength = httpURLConnection.getContentLength();
                    p169n2.a.e("HttpUtil", "---下载中---lenth--" + contentLength);
                    FileOutputStream fileOutputStream = new FileOutputStream(strP);
                    byte[] bArr = new byte[contentLength];
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int i13 = inputStream.read(bArr);
                        if (i13 != -1) {
                            fileOutputStream.write(bArr, i11, i13);
                            i12 += i13;
                            int i14 = (int) ((i12 / contentLength) * 100.0f);
                            if (i14 % 10 == 0) {
                                p169n2.a.e("HttpUtil", "---下载进度---" + i14);
                            }
                            j jVar2 = k.f399b;
                            if (jVar2 != null) {
                                jVar2.c();
                            }
                            i11 = 0;
                        } else {
                            p169n2.a.e("HttpUtil", "---下载完成---" + strP);
                            inputStream.close();
                            fileOutputStream.close();
                            fileOutputStream.flush();
                            if (i10 == 1004) {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(new File(strP)));
                                strP = k.f398a + iVar.f394d;
                                p169n2.a.e("HttpUtil", "存储地址--" + strP);
                                if (p192p2.c.f36970b == null) {
                                    p192p2.c.f36970b = new p192p2.c();
                                }
                                p192p2.c.f36970b.getClass();
                                p192p2.c.b(bitmapDecodeStream, strP);
                            }
                            i3 = 3001;
                        }
                        StringBuffer stringBuffer = new StringBuffer(p078fc.b.f(p078fc.b.h(iVar.f392a, 1)));
                        if (i3 == 3001) {
                            stringBuffer.append(p078fc.b.f(iVar.c.getBytes()));
                            stringBuffer.append("00");
                            stringBuffer.append(p078fc.b.f(strP.getBytes()));
                        } else {
                            stringBuffer.append(p078fc.b.f(p078fc.b.q(i3, 4)));
                            stringBuffer.append("00");
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = i10;
                        Bundle bundle = new Bundle();
                        bundle.putString("reqAck", stringBuffer.toString());
                        messageObtain.obj = strP + "&&&" + iVar.f395e;
                        messageObtain.arg1 = iVar.f397g;
                        messageObtain.arg2 = i3;
                        messageObtain.setData(bundle);
                        ((Handler) this.f402d).sendMessage(messageObtain);
                    }
                } catch (IOException e10) {
                    p169n2.a.e("HttpUtil", "文件读取异常--" + e10.getMessage());
                    e10.printStackTrace();
                    i3 = -3000;
                }
                break;
            case 1:
                H9.f fVar = (H9.f) this.c;
                RecyclerView recyclerView = (RecyclerView) this.f402d;
                int i15 = this.f401b;
                if (H9.f.e(fVar, recyclerView, i15)) {
                    AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
                    kotlin.jvm.internal.h.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                    D.a(recyclerView, new H9.d(recyclerView, fVar, recyclerView, i15, 0));
                    break;
                }
                break;
            case 2:
                ((BottomSheetBehavior) this.f402d).Q((View) this.c, this.f401b, false);
                break;
            case 3:
                ((TextView) this.c).setTypeface((Typeface) this.f402d, this.f401b);
                break;
            case 4:
                G g3 = (G) this.c;
                M0 m2 = g3.f13293e;
                K k = (K) this.f402d;
                RecyclerView recyclerView2 = k.f13342r;
                if (recyclerView2 != null && recyclerView2.isAttachedToWindow() && !g3.k && m2.getAbsoluteAdapterPosition() != -1) {
                    AbstractC0995n0 itemAnimator = k.f13342r.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.f()) {
                        ArrayList arrayList = k.f13340p;
                        int size = arrayList.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            if (((G) arrayList.get(i16)).f13298l) {
                            }
                        }
                        k.f13337m.onSwiped(m2, this.f401b);
                    }
                    k.f13342r.post(this);
                    break;
                }
                break;
            default:
                ((RecyclerView) this.c).scrollBy(0, this.f401b);
                ((Handler) ((n) this.f402d).f9048f).postDelayed(this, 16L);
                break;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, int i3, int i10) {
        this.f400a = i10;
        this.c = obj;
        this.f402d = obj2;
        this.f401b = i3;
    }

    public /* synthetic */ l(Object obj, Object obj2, int i3, int i10, boolean z10) {
        this.f400a = i10;
        this.f402d = obj;
        this.c = obj2;
        this.f401b = i3;
    }

    public l(RecyclerView recyclerView, int i3, n nVar) {
        this.f400a = 5;
        this.c = recyclerView;
        this.f401b = i3;
        this.f402d = nVar;
    }
}
