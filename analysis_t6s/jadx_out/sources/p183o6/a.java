package p183o6;

import L7.c;
import Ob.g;
import R1.A;
import R1.h;
import R1.r;
import R1.s;
import R1.x;
import Z1.e;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.view.View;
import androidx.collection.t;
import androidx.collection.w;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import bleshadow.dagger.internal.b;
import com.bumptech.glide.load.resource.bitmap.C;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;
import com.google.android.material.internal.k;
import com.google.android.material.internal.n;
import com.google.android.material.internal.o;
import com.google.android.material.tabs.TabLayout;
import com.ugreen.common.base.f;
import io.reactivex.rxjava3.internal.schedulers.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import p045d6.AbstractC1746b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements IFgsStateCheckCallback, n, c, s, e, b, C0.b, C, f, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f36290b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36291a;

    public /* synthetic */ a(int i3) {
        this.f36291a = i3;
    }

    public static RectF b(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f21364D || !(view instanceof f5.g)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        f5.g gVar = (f5.g) view;
        int contentWidth = gVar.getContentWidth();
        int contentHeight = gVar.getContentHeight();
        int iE = (int) k.e(24, gVar.getContext());
        if (contentWidth < iE) {
            contentWidth = iE;
        }
        int right = (gVar.getRight() + gVar.getLeft()) / 2;
        int bottom = (gVar.getBottom() + gVar.getTop()) / 2;
        int i3 = contentWidth / 2;
        return new RectF(right - i3, bottom - (contentHeight / 2), i3 + right, (right / 2) + bottom);
    }

    public static a d(int i3, Context context) {
        com.bumptech.glide.e.e(i3 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, F4.a.f1712u);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 4);
        com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 9);
        com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        p031c5.k.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new p031c5.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        a aVar = new a(16);
        com.bumptech.glide.e.f(rect.left);
        com.bumptech.glide.e.f(rect.top);
        com.bumptech.glide.e.f(rect.right);
        com.bumptech.glide.e.f(rect.bottom);
        return aVar;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new A(xVar.a(h.class, InputStream.class), 1);
    }

    @Override // com.ugreen.common.base.f
    public boolean a(Object obj, Object obj2) {
        p008a9.c oldItem = (p008a9.c) obj;
        p008a9.c newItem = (p008a9.c) obj2;
        kotlin.jvm.internal.h.g(oldItem, "oldItem");
        kotlin.jvm.internal.h.g(newItem, "newItem");
        return kotlin.jvm.internal.h.b(oldItem.a(), newItem.a());
    }

    @Override // com.ugreen.common.base.f
    public boolean c(Object obj, Object obj2) {
        p008a9.c oldItem = (p008a9.c) obj;
        p008a9.c newItem = (p008a9.c) obj2;
        kotlin.jvm.internal.h.g(oldItem, "oldItem");
        kotlin.jvm.internal.h.g(newItem, "newItem");
        return oldItem.equals(newItem);
    }

    @Override // com.google.android.material.internal.n
    public L0 e(View view, L0 l3, o oVar) {
        oVar.f21332d = l3.a() + oVar.f21332d;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z10 = view.getLayoutDirection() == 1;
        int iB = l3.b();
        int iC = l3.c();
        int i3 = oVar.f21330a + (z10 ? iC : iB);
        oVar.f21330a = i3;
        int i10 = oVar.c;
        if (!z10) {
            iB = iC;
        }
        int i11 = i10 + iB;
        oVar.c = i11;
        view.setPaddingRelative(i3, oVar.f21331b, i11, oVar.f21332d);
        return l3;
    }

    public Signature[] f(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public void g(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        RectF rectFB = b(tabLayout, view);
        RectF rectFB2 = b(tabLayout, view2);
        drawable.setBounds(G4.a.c((int) rectFB.left, f10, (int) rectFB2.left), drawable.getBounds().top, G4.a.c((int) rectFB.right, f10, (int) rectFB2.right), drawable.getBounds().bottom);
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f36291a) {
            case 8:
                byte[] bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
                p289y3.a.n(bArr);
                return bArr;
            case 12:
                d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                p289y3.a.n(dVar);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return new p074f6.o(10L, dVar);
            case 18:
                return new com.ugreen.unisdk.h6magic.utlis.g((com.ugreen.unisdk.h6magic.utlis.f) AbstractC1746b.f30041b.get(), 1);
            default:
                d dVar2 = io.reactivex.rxjava3.schedulers.e.f33111b;
                p289y3.a.n(dVar2);
                return new D1.e(dVar2, 20);
        }
    }

    @Override // L7.c
    public String getEventName() {
        return "topNativeFocusChange";
    }

    @Override // L7.c
    public String m() {
        return "onNativeFocusChange";
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckSuccess() {
        AiAgentSdk.getInstance().getAgent().connectLp();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void p(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void q(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    public String toString() {
        switch (this.f36291a) {
            case 23:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    public a() {
        this.f36291a = 9;
        long[] jArr = androidx.collection.A.f8026a;
        new t();
        int i3 = androidx.collection.C.f8030a;
        new w();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    @Override // Ob.g
    public void accept(Object obj) {
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckError(String str, int i3) {
    }
}
