package P7;

import N7.i;
import Z2.e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.facebook.datasource.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.facebook.datasource.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f4106b;
    public final /* synthetic */ String c;

    public c(Context context, i iVar, String str) {
        this.f4105a = context;
        this.f4106b = iVar;
        this.c = str;
    }

    @Override // com.facebook.datasource.c
    public final void onFailureImpl(d dataSource) {
        h.g(dataSource, "dataSource");
        Log.e("[RNScreens]", D0.c.k("Error loading image: ", this.c), ((com.facebook.datasource.b) dataSource).c());
    }

    @Override // com.facebook.datasource.c
    public final void onNewResultImpl(d dataSource) {
        p276x2.b bVar;
        h.g(dataSource, "dataSource");
        if (((com.facebook.datasource.b) dataSource).f() && (bVar = (p276x2.b) dataSource.getResult()) != null) {
            Z2.b bVar2 = (Z2.b) bVar.n();
            if (bVar2 instanceof Z2.c) {
                Bitmap bitmap = ((e) ((Z2.c) bVar2)).f6481e;
                h.f(bitmap, "getUnderlyingBitmap(...)");
                Resources resources = this.f4105a.getResources();
                h.f(resources, "getResources(...)");
                this.f4106b.invoke(new BitmapDrawable(resources, bitmap));
            }
            bVar.close();
        }
    }
}
