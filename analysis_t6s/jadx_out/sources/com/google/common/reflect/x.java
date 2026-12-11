package com.google.common.reflect;

import B4.C0165e;
import C4.AbstractC0166a;
import C4.C0168c;
import C4.G;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.ParcelFileDescriptor;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.core.view.C0896t;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.g0;
import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import coil.p039size.Scale;
import coil.request.CachePolicy;
import coil.request.NullRequestDataException;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.PixelUtil;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.P;
import com.google.common.collect.ImmutableList;
import com.google.zxing.FormatException;
import com.swmansion.rnscreens.C1382a;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.E;
import com.ugreen.iot.ui.dialog.F;
import com.ugreen.iot.ui.user.EnvActivity;
import com.ugreen.iot.viewModel.C1640y;
import com.yalantis.ucrop.view.CropImageView;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p003a4.D;
import p045d6.A;
import p045d6.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements Jd.b, X2.a, p003a4.y, androidx.compose.runtime.saveable.f, com.bumptech.glide.load.resource.bitmap.v, E, bleshadow.dagger.internal.b, androidx.core.util.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f22065b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22066d;

    public /* synthetic */ x(int i3, Object obj, Object obj2, Object obj3) {
        this.f22064a = i3;
        this.f22065b = obj;
        this.c = obj2;
        this.f22066d = obj3;
    }

    public static coil.request.e q(coil.request.j jVar, Throwable th) {
        Drawable drawableB;
        if (th instanceof NullRequestDataException) {
            jVar.getClass();
            coil.request.b bVar = jVar.f14390I;
            bVar.getClass();
            coil.request.b bVar2 = coil.util.h.f14460a;
            Drawable drawable = jVar.f14388G;
            Integer num = jVar.f14387F;
            bVar.getClass();
            drawableB = coil.util.h.b(jVar, drawable, num);
        } else {
            Drawable drawable2 = jVar.f14388G;
            Integer num2 = jVar.f14387F;
            jVar.f14390I.getClass();
            drawableB = coil.util.h.b(jVar, drawable2, num2);
        }
        return new coil.request.e(drawableB, jVar, th);
    }

    public static boolean u(coil.request.j jVar, Bitmap.Config config) {
        if (!coil.util.a.b(config)) {
            return true;
        }
        if (!jVar.f14402o) {
            return false;
        }
        p205q1.a aVar = jVar.c;
        if (!(aVar instanceof p205q1.a)) {
            return true;
        }
        ImageView imageView = aVar.f37355b;
        return !imageView.isAttachedToWindow() || imageView.isHardwareAccelerated();
    }

    public boolean A(int i3, int i10, int i11, int i12) {
        if (i3 < 0) {
            i3 += i11;
            i10 += 4 - ((i11 + 4) & 7);
        }
        if (i10 < 0) {
            i10 += i12;
            i3 += 4 - ((i12 + 4) & 7);
        }
        if (i3 >= i11) {
            i3 -= i11;
        }
        ((p208q5.b) this.c).i(i10, i3);
        return ((p208q5.b) this.f22065b).c(i10, i3);
    }

    public int B(int i3, int i10, int i11, int i12) {
        int i13 = i3 - 2;
        int i14 = i10 - 2;
        int i15 = (A(i13, i14, i11, i12) ? 1 : 0) << 1;
        int i16 = i10 - 1;
        if (A(i13, i16, i11, i12)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        int i18 = i3 - 1;
        if (A(i18, i14, i11, i12)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (A(i18, i16, i11, i12)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (A(i18, i10, i11, i12)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (A(i3, i14, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (A(i3, i16, i11, i12)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        return A(i3, i10, i11, i12) ? i23 | 1 : i23;
    }

    public void C(int i3, boolean z10) {
        ((MediaCodec) this.f22065b).releaseOutputBuffer(i3, z10);
    }

    public void D(Bundle bundle) {
        ((MediaCodec) this.f22065b).setParameters(bundle);
    }

    public void E(int i3) {
        ((MediaCodec) this.f22065b).setVideoScalingMode(i3);
    }

    public void F(Y.f fVar, int i3, int i10, int i11) {
        fVar.getClass();
        int i12 = fVar.f5831c0;
        int i13 = fVar.f5833d0;
        fVar.f5831c0 = 0;
        fVar.f5833d0 = 0;
        fVar.O(i10);
        fVar.L(i11);
        if (i12 < 0) {
            fVar.f5831c0 = 0;
        } else {
            fVar.f5831c0 = i12;
        }
        if (i13 < 0) {
            fVar.f5833d0 = 0;
        } else {
            fVar.f5833d0 = i13;
        }
        Y.f fVar2 = (Y.f) this.f22066d;
        fVar2.f5878t0 = i3;
        fVar2.U();
    }

    public void I() {
        LinkedHashMap linkedHashMap = ((androidx.compose.runtime.saveable.h) this.f22065b).c;
        String str = (String) this.c;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((p051dc.a) this.f22066d);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, list);
    }

    public void J(Y.f fVar) {
        ArrayList arrayList = (ArrayList) this.f22065b;
        arrayList.clear();
        int size = fVar.f5875q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            Y.e eVar = (Y.e) fVar.f5875q0.get(i3);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                arrayList.add(eVar);
            }
        }
        fVar.f5877s0.f12577b = true;
    }

    public void K(MenuItem menuItem, N7.b tabScreen) {
        X4.c cVar;
        kotlin.jvm.internal.h.g(tabScreen, "tabScreen");
        N7.n nVar = (N7.n) this.f22066d;
        nVar.getClass();
        if (!kotlin.jvm.internal.h.b(menuItem.getTitle(), tabScreen.getTabTitle())) {
            menuItem.setTitle(tabScreen.getTabTitle());
        }
        if (!kotlin.jvm.internal.h.b(menuItem.getIcon(), tabScreen.getIcon())) {
            menuItem.setIcon(tabScreen.getIcon());
        }
        L4.e eVar = nVar.f3802b;
        Menu menu = eVar.getMenu();
        L4.b bVar = eVar.f5736b;
        kotlin.jvm.internal.h.f(menu, "getMenu(...)");
        C0896t c0896t = new C0896t(menu, 0);
        int i3 = 0;
        while (true) {
            if (!c0896t.hasNext()) {
                i3 = -1;
                break;
            }
            Object next = c0896t.next();
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            if (menuItem.equals(next)) {
                break;
            } else {
                i3++;
            }
        }
        String badgeValue = tabScreen.getBadgeValue();
        if (badgeValue == null) {
            I4.a aVar = (I4.a) bVar.f5725s.get(i3);
            if (aVar != null) {
                I4.c cVar2 = aVar.f2622e;
                I4.b bVar2 = cVar2.f2654a;
                Boolean bool = Boolean.FALSE;
                bVar2.f2649t = bool;
                cVar2.f2655b.f2649t = bool;
                aVar.setVisible(false, false);
                return;
            }
            return;
        }
        Integer numW0 = kotlin.text.x.w0(badgeValue);
        bVar.getClass();
        if (i3 == -1) {
            throw new IllegalArgumentException(i3 + " is not a valid view id");
        }
        SparseArray sparseArray = bVar.f5725s;
        I4.a aVar2 = (I4.a) sparseArray.get(i3);
        if (aVar2 == null) {
            I4.a aVar3 = new I4.a(bVar.getContext(), null);
            sparseArray.put(i3, aVar3);
            aVar2 = aVar3;
        }
        I4.c cVar3 = aVar2.f2622e;
        if (i3 == -1) {
            throw new IllegalArgumentException(i3 + " is not a valid view id");
        }
        X4.c[] cVarArr = bVar.f5714f;
        if (cVarArr == null) {
            cVar = null;
            break;
        }
        int length = cVarArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArr[i10];
            if (cVar.getId() == i3) {
                break;
            } else {
                i10++;
            }
        }
        if (cVar != null) {
            cVar.setBadge(aVar2);
        }
        I4.b bVar3 = cVar3.f2654a;
        Boolean bool2 = Boolean.TRUE;
        bVar3.f2649t = bool2;
        cVar3.f2655b.f2649t = bool2;
        aVar2.setVisible(true, false);
        boolean zA = cVar3.a();
        I4.b bVar4 = cVar3.f2655b;
        I4.b bVar5 = cVar3.f2654a;
        if (zA) {
            bVar5.j = null;
            bVar4.j = null;
            aVar2.h();
        }
        if (bVar4.k != -1) {
            bVar5.k = -1;
            bVar4.k = -1;
            if (!cVar3.a()) {
                aVar2.h();
            }
        }
        if (numW0 != null) {
            int iMax = Math.max(0, numW0.intValue());
            if (bVar4.k != iMax) {
                bVar5.k = iMax;
                bVar4.k = iMax;
                if (!cVar3.a()) {
                    aVar2.h();
                }
            }
        } else if (!badgeValue.equals("") && !TextUtils.equals(bVar4.j, badgeValue)) {
            bVar5.j = badgeValue;
            bVar4.j = badgeValue;
            aVar2.h();
        }
        Integer tabBarItemBadgeTextColor = tabScreen.getTabBarItemBadgeTextColor();
        int iIntValue = tabBarItemBadgeTextColor != null ? tabBarItemBadgeTextColor.intValue() : nVar.a(R.attr.colorOnError);
        if (((TextPaint) aVar2.c.f3056d).getColor() != iIntValue) {
            bVar5.c = Integer.valueOf(iIntValue);
            bVar4.c = Integer.valueOf(iIntValue);
            aVar2.j();
        }
        Integer tabBarItemBadgeBackgroundColor = tabScreen.getTabBarItemBadgeBackgroundColor();
        int iIntValue2 = tabBarItemBadgeBackgroundColor != null ? tabBarItemBadgeBackgroundColor.intValue() : nVar.a(R.attr.colorError);
        bVar5.f2634b = Integer.valueOf(iIntValue2);
        bVar4.f2634b = Integer.valueOf(iIntValue2);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(cVar3.f2655b.f2634b.intValue());
        p031c5.g gVar = aVar2.f2620b;
        if (gVar.f14079a.c != colorStateListValueOf) {
            gVar.k(colorStateListValueOf);
            aVar2.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    public coil.request.m L(coil.request.m mVar) {
        boolean z10;
        boolean z11;
        Bitmap.Config config = mVar.f14415b;
        CachePolicy cachePolicy = mVar.f14425o;
        boolean z12 = true;
        if (!coil.util.a.b(config) || ((coil.util.m) this.f22066d).b()) {
            z10 = false;
        } else {
            config = Bitmap.Config.ARGB_8888;
            z10 = true;
        }
        Bitmap.Config config2 = config;
        if (mVar.f14425o.getReadEnabled()) {
            coil.util.p pVar = (coil.util.p) this.c;
            synchronized (pVar) {
                pVar.a();
                z11 = pVar.f14479e;
            }
            if (z11) {
                z12 = z10;
            } else {
                cachePolicy = CachePolicy.DISABLED;
            }
        } else {
            z12 = z10;
        }
        return z12 ? new coil.request.m(mVar.f14414a, config2, mVar.c, mVar.f14416d, mVar.f14417e, mVar.f14418f, mVar.f14419g, mVar.f14420h, mVar.f14421i, mVar.j, mVar.k, mVar.f14422l, mVar.f14423m, mVar.f14424n, cachePolicy) : mVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0242  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    public void M(N7.m mVar) {
        int i3;
        int iIntValue;
        Integer numW0;
        float dimension;
        float dimension2;
        N7.n nVar = (N7.n) this.f22066d;
        nVar.getClass();
        L4.e eVar = nVar.f3802b;
        eVar.setVisibility(0);
        Integer tabBarBackgroundColor = mVar.getTabBarBackgroundColor();
        eVar.setBackgroundColor(tabBarBackgroundColor != null ? tabBarBackgroundColor.intValue() : nVar.a(R.attr.colorSurfaceContainer));
        int[][] iArr = {new int[]{-16842912}, new int[]{android.R.attr.state_checked}};
        Integer tabBarItemTitleFontColor = mVar.getTabBarItemTitleFontColor();
        int iIntValue2 = tabBarItemTitleFontColor != null ? tabBarItemTitleFontColor.intValue() : nVar.a(R.attr.colorOnSurfaceVariant);
        Integer tabBarItemTitleFontColorActive = mVar.getTabBarItemTitleFontColorActive();
        eVar.setItemTextColor(new ColorStateList(iArr, new int[]{iIntValue2, (tabBarItemTitleFontColorActive == null && (tabBarItemTitleFontColorActive = mVar.getTabBarItemTitleFontColor()) == null) ? nVar.a(R.attr.colorSecondary) : tabBarItemTitleFontColorActive.intValue()}));
        Integer tabBarItemIconColor = mVar.getTabBarItemIconColor();
        int iIntValue3 = tabBarItemIconColor != null ? tabBarItemIconColor.intValue() : nVar.a(R.attr.colorOnSurfaceVariant);
        Integer tabBarItemIconColorActive = mVar.getTabBarItemIconColorActive();
        eVar.setItemIconTintList(new ColorStateList(iArr, new int[]{iIntValue3, (tabBarItemIconColorActive == null && (tabBarItemIconColorActive = mVar.getTabBarItemIconColor()) == null) ? nVar.a(R.attr.colorOnSecondaryContainer) : tabBarItemIconColorActive.intValue()}));
        String tabBarItemLabelVisibilityMode = mVar.getTabBarItemLabelVisibilityMode();
        if (tabBarItemLabelVisibilityMode == null) {
            i3 = -1;
        } else {
            int iHashCode = tabBarItemLabelVisibilityMode.hashCode();
            if (iHashCode != -63201645) {
                if (iHashCode != 1191572123) {
                    if (iHashCode == 1648599514 && tabBarItemLabelVisibilityMode.equals("unlabeled")) {
                        i3 = 2;
                    } else {
                        i3 = -1;
                    }
                } else if (tabBarItemLabelVisibilityMode.equals("selected")) {
                    i3 = 0;
                } else {
                    i3 = -1;
                }
            } else if (tabBarItemLabelVisibilityMode.equals("labeled")) {
                i3 = 1;
            } else {
                i3 = -1;
            }
        }
        eVar.setLabelVisibilityMode(i3);
        Integer tabBarItemRippleColor = mVar.getTabBarItemRippleColor();
        eVar.setItemRippleColor(ColorStateList.valueOf(tabBarItemRippleColor != null ? tabBarItemRippleColor.intValue() : nVar.a(R.attr.itemRippleColor)));
        Integer tabBarItemActiveIndicatorColor = mVar.getTabBarItemActiveIndicatorColor();
        int iIntValue4 = tabBarItemActiveIndicatorColor != null ? tabBarItemActiveIndicatorColor.intValue() : nVar.a(R.attr.colorSecondaryContainer);
        eVar.setItemActiveIndicatorEnabled(((Boolean) mVar.f3791o.getValue(mVar, N7.m.f3778B[2])).booleanValue());
        eVar.setItemActiveIndicatorColor(ColorStateList.valueOf(iIntValue4));
        L4.e eVar2 = (L4.e) this.f22065b;
        Menu menu = eVar2.getMenu();
        kotlin.jvm.internal.h.f(menu, "getMenu(...)");
        int size = menu.size();
        ArrayList arrayList = (ArrayList) this.c;
        if (size != arrayList.size()) {
            eVar2.getMenu().clear();
        }
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            N7.e eVar3 = (N7.e) obj;
            Menu menu2 = eVar2.getMenu();
            kotlin.jvm.internal.h.f(menu2, "getMenu(...)");
            N7.b bVar = eVar3.f3766b;
            MenuItem menuItemFindItem = menu2.findItem(i10);
            if (menuItemFindItem == null) {
                menuItemFindItem = menu2.add(0, i10, 0, bVar.getTabTitle());
                kotlin.jvm.internal.h.f(menuItemFindItem, "add(...)");
            }
            if (menuItemFindItem.getItemId() != i10) {
                throw new IllegalStateException("[RNScreens] Illegal state: menu items are shuffled");
            }
            K(menuItemFindItem, eVar3.f3766b);
            i10 = i11;
        }
        p154m.d dVar = nVar.f3801a;
        View childAt = eVar.getChildAt(0);
        kotlin.jvm.internal.h.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        int i12 = 0;
        while (i12 < viewGroup.getChildCount()) {
            int i13 = i12 + 1;
            View childAt2 = viewGroup.getChildAt(i12);
            if (childAt2 == null) {
                throw new IndexOutOfBoundsException();
            }
            TextView textView = (TextView) childAt2.findViewById(R.id.navigation_bar_item_large_label_view);
            TextView textView2 = (TextView) childAt2.findViewById(R.id.navigation_bar_item_small_label_view);
            boolean zB = kotlin.jvm.internal.h.b(mVar.getTabBarItemTitleFontStyle(), "italic");
            if (kotlin.jvm.internal.h.b(mVar.getTabBarItemTitleFontWeight(), "bold")) {
                iIntValue = ReactFontManager.TypefaceStyle.BOLD;
            } else {
                String tabBarItemTitleFontWeight = mVar.getTabBarItemTitleFontWeight();
                iIntValue = (tabBarItemTitleFontWeight == null || (numW0 = kotlin.text.x.w0(tabBarItemTitleFontWeight)) == null) ? 400 : numW0.intValue();
            }
            ReactFontManager companion = ReactFontManager.INSTANCE.getInstance();
            String tabBarItemTitleFontFamily = mVar.getTabBarItemTitleFontFamily();
            if (tabBarItemTitleFontFamily == null) {
                tabBarItemTitleFontFamily = "";
            }
            Typeface typeface = companion.getTypeface(tabBarItemTitleFontFamily, iIntValue, zB, dVar.getAssets());
            Float tabBarItemTitleFontSize = mVar.getTabBarItemTitleFontSize();
            if (tabBarItemTitleFontSize == null) {
                dimension = dVar.getResources().getDimension(R.dimen.design_bottom_navigation_text_size);
            } else {
                if (tabBarItemTitleFontSize.floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    tabBarItemTitleFontSize = null;
                }
                if (tabBarItemTitleFontSize != null) {
                    dimension = PixelUtil.toPixelFromSP$default(tabBarItemTitleFontSize.floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 2, null);
                } else {
                    dimension = dVar.getResources().getDimension(R.dimen.design_bottom_navigation_text_size);
                }
            }
            Float tabBarItemTitleFontSizeActive = mVar.getTabBarItemTitleFontSizeActive();
            if (tabBarItemTitleFontSizeActive == null) {
                dimension2 = dVar.getResources().getDimension(R.dimen.design_bottom_navigation_text_size);
            } else {
                if (tabBarItemTitleFontSizeActive.floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    tabBarItemTitleFontSizeActive = null;
                }
                if (tabBarItemTitleFontSizeActive != null) {
                    dimension2 = PixelUtil.toPixelFromSP$default(tabBarItemTitleFontSizeActive.floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 2, null);
                } else {
                    dimension2 = dVar.getResources().getDimension(R.dimen.design_bottom_navigation_text_size);
                }
            }
            textView2.setTextSize(0, dimension);
            textView2.setTypeface(typeface);
            textView.setTextSize(0, dimension2);
            textView.setTypeface(typeface);
            i12 = i13;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public Bitmap a(BitmapFactory.Options options) {
        switch (this.f22064a) {
            case 16:
                return BitmapFactory.decodeStream(new coil.decode.k(p071f2.a.c((ByteBuffer) this.f22065b)), null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.h) this.f22066d).e().getFileDescriptor(), null, options);
        }
    }

    @Override // androidx.core.util.d
    public Object acquire() {
        Object objAcquire = ((androidx.core.util.e) this.f22066d).acquire();
        if (objAcquire == null) {
            objAcquire = ((p083g2.a) this.f22065b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof p083g2.b) {
            ((p083g2.b) objAcquire).b().f30477a = false;
        }
        return objAcquire;
    }

    @Override // p003a4.y
    public void b(C4.w wVar) {
        long jC;
        long j;
        AbstractC0166a.j((C4.E) this.c);
        int i3 = G.f575a;
        C4.E e10 = (C4.E) this.c;
        synchronized (e10) {
            try {
                long j2 = e10.c;
                jC = j2 != -9223372036854775807L ? j2 + e10.f571b : e10.c();
            } catch (Throwable th) {
                throw th;
            }
        }
        C4.E e11 = (C4.E) this.c;
        synchronized (e11) {
            j = e11.f571b;
        }
        if (jC == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        C1155y c1155y = (C1155y) this.f22065b;
        if (j != c1155y.f20973p) {
            C1154x c1154xA = c1155y.a();
            c1154xA.f20945o = j;
            C1155y c1155y2 = new C1155y(c1154xA);
            this.f22065b = c1155y2;
            ((R3.v) this.f22066d).a(c1155y2);
        }
        int iB = wVar.b();
        ((R3.v) this.f22066d).c(iB, wVar);
        ((R3.v) this.f22066d).d(jC, 1, iB, 0, null);
    }

    @Override // p003a4.y
    public void c(C4.E e10, R3.l lVar, D d10) {
        this.c = e10;
        d10.b();
        d10.c();
        R3.v vVarN = lVar.n(d10.c, 5);
        this.f22066d = vVarN;
        vVarN.a((C1155y) this.f22065b);
    }

    @Override // Jd.b
    public Kd.c d(Jd.c cVar) {
        Dd.k kVar = (Dd.k) this.f22065b;
        byte[] bArr = (byte[]) this.f22066d;
        byte[] bArr2 = (byte[]) this.c;
        Kd.b bVar = new Kd.b();
        if (256 > ((Integer) Kd.d.f3138a.get(MessageDigestAlgorithms.SHA_512)).intValue()) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (cVar.j() < 256) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        bVar.f3132a = kVar;
        bVar.f3135e = cVar;
        bVar.f3136f = 256;
        int iIntValue = ((Integer) Kd.b.f3131i.get(MessageDigestAlgorithms.SHA_512)).intValue();
        bVar.f3137g = iIntValue;
        byte[] bArrF = cVar.f();
        if (bArrF.length < (256 + 7) / 8) {
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        }
        byte[] bArrA = Kd.d.a(kVar, org.bouncycastle.util.d.e(bArrF, bArr2, bArr), iIntValue);
        bVar.f3133b = bArrA;
        byte[] bArr3 = new byte[bArrA.length + 1];
        System.arraycopy(bArrA, 0, bArr3, 1, bArrA.length);
        bVar.c = Kd.d.a(kVar, bArr3, iIntValue);
        bVar.f3134d = 1L;
        return bVar;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public void e() {
        int i3 = this.f22064a;
    }

    public boolean equals(Object obj) {
        switch (this.f22064a) {
            case 0:
                GenericDeclaration genericDeclaration = (GenericDeclaration) this.f22065b;
                String str = (String) this.c;
                if (v.f22062a) {
                    if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof y)) {
                        x xVar = ((y) Proxy.getInvocationHandler(obj)).f22068a;
                        if (str.equals((String) xVar.c) && genericDeclaration.equals((GenericDeclaration) xVar.f22065b) && ((ImmutableList) this.f22066d).equals((ImmutableList) xVar.f22066d)) {
                            return true;
                        }
                    }
                } else if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (str.equals(typeVariable.getName()) && genericDeclaration.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ugreen.iot.ui.dialog.E
    public void f() {
        ((F) ((Ref$ObjectRef) this.f22065b).element).dismiss();
        EnvActivity envActivity = (EnvActivity) this.c;
        int i3 = EnvActivity.f28878l;
        ((C1640y) envActivity.j.getValue()).n((EnvData) this.f22066d);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public int g() throws Throwable {
        switch (this.f22064a) {
            case 16:
                List list = (List) this.c;
                ByteBuffer byteBufferC = p071f2.a.c((ByteBuffer) this.f22065b);
                com.bumptech.glide.load.engine.bitmap_recycle.f fVar = (com.bumptech.glide.load.engine.bitmap_recycle.f) this.f22066d;
                if (byteBufferC == null) {
                    return -1;
                }
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    try {
                        int iC = ((N1.c) list.get(i3)).c(byteBufferC, fVar);
                        if (iC != -1) {
                            return iC;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return -1;
            default:
                List list2 = (List) this.c;
                com.bumptech.glide.load.data.h hVar = (com.bumptech.glide.load.data.h) this.f22066d;
                com.bumptech.glide.load.engine.bitmap_recycle.f fVar2 = (com.bumptech.glide.load.engine.bitmap_recycle.f) this.f22065b;
                int size2 = list2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    N1.c cVar = (N1.c) list2.get(i10);
                    com.bumptech.glide.load.resource.bitmap.w wVar = null;
                    try {
                        com.bumptech.glide.load.resource.bitmap.w wVar2 = new com.bumptech.glide.load.resource.bitmap.w(new FileInputStream(hVar.e().getFileDescriptor()), fVar2);
                        try {
                            int iA = cVar.a(wVar2, fVar2);
                            wVar2.c();
                            hVar.e();
                            if (iA != -1) {
                                return iA;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            wVar = wVar2;
                            if (wVar != null) {
                                wVar.c();
                            }
                            hVar.e();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return -1;
        }
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f22064a) {
            case 26:
                return new p045d6.d((p098h6.a) ((p123j1.a) this.f22065b).get(), (U2.a) ((Ac.e) this.c).get(), (Nb.x) ((p123j1.a) this.f22066d).get());
            case 27:
                return new C((p098h6.e) ((p123j1.a) this.f22065b).get(), (BluetoothGatt) ((p123j1.a) this.c).get(), (p074f6.j) ((U2.a) this.f22066d).get());
            default:
                A a2 = (A) ((p123j1.a) this.f22065b).get();
                return new p074f6.i((BluetoothGatt) ((p123j1.a) this.c).get(), a2, p005a6.a.f7359i, (p074f6.o) ((p056e1.h) this.f22066d).get(), 1);
        }
    }

    @Override // Jd.b
    public String getAlgorithm() {
        return "HASH-DRBG-" + G2.a.b((Dd.k) this.f22065b);
    }

    @Override // X2.a
    public Z2.b h(Z2.g gVar, int i3, Z2.k kVar, T2.b bVar) throws Throwable {
        InputStream inputStreamM;
        bVar.getClass();
        gVar.C();
        Q2.c cVar = gVar.f6488b;
        if ((cVar == null || cVar == Q2.c.c) && (inputStreamM = gVar.m()) != null) {
            Object obj = Q2.d.f4189d;
            try {
                gVar.f6488b = p058e3.a.o(inputStreamM);
            } catch (IOException e10) {
                p242t2.g.h(e10);
                throw null;
            }
        }
        return ((G1.b) this.f22066d).h(gVar, i3, kVar, bVar);
    }

    public int hashCode() {
        switch (this.f22064a) {
            case 0:
                return ((GenericDeclaration) this.f22065b).hashCode() ^ ((String) this.c).hashCode();
            default:
                return super.hashCode();
        }
    }

    public io.reactivex.rxjava3.internal.operators.completable.a i(BluetoothDevice bluetoothDevice) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(dVar, "scheduler is null");
        return new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.f(new io.reactivex.rxjava3.internal.operators.completable.j(3L, dVar), Mb.b.a(), 0).b(new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.b(0, bluetoothDevice, this), 3)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public ImageHeaderParser$ImageType j() throws Throwable {
        switch (this.f22064a) {
            case 16:
                return G2.a.y((List) this.c, p071f2.a.c((ByteBuffer) this.f22065b));
            default:
                List list = (List) this.c;
                com.bumptech.glide.load.data.h hVar = (com.bumptech.glide.load.data.h) this.f22066d;
                com.bumptech.glide.load.engine.bitmap_recycle.f fVar = (com.bumptech.glide.load.engine.bitmap_recycle.f) this.f22065b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    N1.c cVar = (N1.c) list.get(i3);
                    com.bumptech.glide.load.resource.bitmap.w wVar = null;
                    try {
                        com.bumptech.glide.load.resource.bitmap.w wVar2 = new com.bumptech.glide.load.resource.bitmap.w(new FileInputStream(hVar.e().getFileDescriptor()), fVar);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = cVar.d(wVar2);
                            wVar2.c();
                            hVar.e();
                            if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeD;
                            }
                        } catch (Throwable th) {
                            th = th;
                            wVar = wVar2;
                            if (wVar != null) {
                                wVar.c();
                            }
                            hVar.e();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public void k(long j, String str) {
        m(str, String.valueOf(j));
    }

    public void l(Object obj, String str) {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
        ((com.ugreen.unisdk.h6magic.jl.operate.c) this.f22066d).f29911d = cVar;
        this.f22066d = cVar;
        cVar.c = obj;
        cVar.f29910b = str;
    }

    public void m(String str, String str2) {
        com.google.common.base.u uVar = new com.google.common.base.u(20, false);
        ((com.ugreen.unisdk.h6magic.jl.operate.c) this.f22066d).f29911d = uVar;
        this.f22066d = uVar;
        uVar.c = str2;
        uVar.f29910b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(boolean z10) {
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        com.ugreen.unisdk.h6magic.jl.operate.g.c("convertBGPWCallBack ： " + z10);
        G1.b bVar = ((p185oa.b) this.f22065b).c;
        if (bVar != null) {
            bVar.l((String) ((Ref$ObjectRef) this.c).element, new P((p257ua.a) this.f22066d, 5));
        }
    }

    public Z2.e o(Z2.g gVar, T2.b bVar) {
        p276x2.b bVarB = ((p029c3.d) this.c).b(gVar, bVar.f4812a);
        try {
            bVarB.getClass();
            Z2.j jVar = Z2.j.f6497d;
            gVar.C();
            int i3 = gVar.c;
            gVar.C();
            int i10 = gVar.f6489d;
            int i11 = Z2.e.f6479i;
            Z2.e eVar = new Z2.e(bVarB, jVar, i3, i10);
            Boolean bool = Boolean.FALSE;
            if (Z2.a.c.contains("is_rounded")) {
                eVar.f6477a.put("is_rounded", bool);
            }
            bVarB.close();
            return eVar;
        } catch (Throwable th) {
            p276x2.b.m(bVarB);
            throw th;
        }
    }

    public int p(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        MediaCodec mediaCodec = (MediaCodec) this.f22065b;
        do {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && G.f575a < 21) {
                this.f22066d = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    public S.b r() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((com.facebook.imagepipeline.cache.m) this.f22066d)) {
            try {
                S.b bVar = (S.b) this.c;
                if (bVar != null && localeList == ((LocaleList) this.f22065b)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(new S.a(new C0165e(localeList.get(i3), 13)));
                }
                S.b bVar2 = new S.b(arrayList);
                this.f22065b = localeList;
                this.c = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.util.d
    public boolean release(Object obj) {
        if (obj instanceof p083g2.b) {
            ((p083g2.b) obj).b().f30477a = true;
        }
        ((p083g2.c) this.c).g(obj);
        return ((androidx.core.util.e) this.f22066d).release(obj);
    }

    public EditText s() {
        View viewFindViewById = ((C1382a) this.f22065b).findViewById(R.id.search_src_text);
        if (viewFindViewById instanceof EditText) {
            return (EditText) viewFindViewById;
        }
        return null;
    }

    public i0 t(InterfaceC1944d modelClass, String key) {
        i0 viewModel;
        k0 factory = (k0) this.c;
        kotlin.jvm.internal.h.g(modelClass, "modelClass");
        kotlin.jvm.internal.h.g(key, "key");
        n0 n0Var = (n0) this.f22065b;
        n0Var.getClass();
        LinkedHashMap linkedHashMap = n0Var.f13217a;
        i0 i0Var = (i0) linkedHashMap.get(key);
        if (modelClass.u(i0Var)) {
            if (factory instanceof g0) {
                g0 g0Var = (g0) factory;
                kotlin.jvm.internal.h.d(i0Var);
                g0Var.getClass();
                AbstractC0960s abstractC0960s = g0Var.f13206d;
                if (abstractC0960s != null) {
                    androidx.p012savedstate.f fVar = g0Var.f13207e;
                    kotlin.jvm.internal.h.d(fVar);
                    androidx.p011lifecycle.A.a(i0Var, fVar, abstractC0960s);
                }
            }
            kotlin.jvm.internal.h.e(i0Var, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return i0Var;
        }
        C0.f fVar2 = new C0.f((C0.c) this.f22066d);
        fVar2.f522a.put(D0.e.f795a, key);
        kotlin.jvm.internal.h.g(factory, "factory");
        try {
            try {
                viewModel = factory.a(modelClass, fVar2);
            } catch (AbstractMethodError unused) {
                viewModel = factory.c(ve.a.C(modelClass), fVar2);
            }
        } catch (AbstractMethodError unused2) {
            viewModel = factory.b(ve.a.C(modelClass));
        }
        kotlin.jvm.internal.h.g(viewModel, "viewModel");
        i0 i0Var2 = (i0) linkedHashMap.put(key, viewModel);
        if (i0Var2 != null) {
            i0Var2.b();
        }
        return viewModel;
    }

    public String toString() {
        switch (this.f22064a) {
            case 0:
                return (String) this.c;
            case 18:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.c);
                sb2.append('{');
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) ((com.ugreen.unisdk.h6magic.jl.operate.c) this.f22065b).f29911d;
                String str = "";
                while (cVar != null) {
                    Object obj = cVar.c;
                    sb2.append(str);
                    String str2 = (String) cVar.f29910b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) cVar.f29911d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public boolean v(int i3, Y.e eVar, p001a0.f fVar) {
        androidx.constraintlayout.core.widgets.analyzer.b bVar = (androidx.constraintlayout.core.widgets.analyzer.b) this.c;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        int[] iArr = eVar.f5858t;
        bVar.f12567a = constraintWidget$DimensionBehaviourArr[0];
        bVar.f12568b = constraintWidget$DimensionBehaviourArr[1];
        bVar.c = eVar.q();
        bVar.f12569d = eVar.k();
        bVar.f12574i = false;
        bVar.j = i3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f12567a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z11 = bVar.f12568b == constraintWidget$DimensionBehaviour2;
        boolean z12 = z10 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        boolean z13 = z11 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        if (z12 && iArr[0] == 4) {
            bVar.f12567a = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            bVar.f12568b = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        fVar.b(eVar, bVar);
        eVar.O(bVar.f12570e);
        eVar.L(bVar.f12571f);
        eVar.f5806E = bVar.f12573h;
        eVar.I(bVar.f12572g);
        bVar.j = 0;
        return bVar.f12574i;
    }

    public void w() {
        ((com.ugreen.unisdk.h6magic.jl.operate.c) this.f22065b).getClass();
        com.ugreen.unisdk.h6magic.jl.operate.c.x("convertBGPW() onFailed");
        ((x) this.f22066d).n(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x(X1.b scope, ArrayList arrayList) {
        Boolean bool = Boolean.FALSE;
        kotlin.jvm.internal.h.g(scope, "scope");
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f22065b;
        com.ugreen.commonui.dialog.permission.g gVar = (com.ugreen.commonui.dialog.permission.g) ref$ObjectRef.element;
        if (gVar != null) {
            gVar.dismiss();
        }
        ref$ObjectRef.element = null;
        com.ugreen.commonui.utils.g gVar2 = (com.ugreen.commonui.utils.g) this.c;
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f22066d;
        String string = ((Context) ref$ObjectRef2.element).getString(gVar2.f27751d);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = ((Context) ref$ObjectRef2.element).getString(gVar2.f27752e);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String string3 = ((Context) ref$ObjectRef2.element).getString(R.string.permission_rationale_allow);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String string4 = ((Context) ref$ObjectRef2.element).getString(R.string.permission_rationale_cancel);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        com.ugreen.commonui.dialog.permission.c cVar = new com.ugreen.commonui.dialog.permission.c();
        Bundle arguments = cVar.getArguments();
        if (arguments == null) {
            arguments = new Bundle(0);
        }
        arguments.putAll(com.bumptech.glide.c.d(new Pair("title", string), new Pair("content", string2), new Pair("positive", string3), new Pair("negative", string4), new Pair("dialogGravity", 80), new Pair("cancelable", bool), new Pair("cancelOutside", bool), new Pair("showClose", Boolean.TRUE)));
        cVar.setArguments(arguments);
        com.ugreen.commonui.dialog.permission.f fVar = new com.ugreen.commonui.dialog.permission.f(cVar, arrayList);
        Y5.l lVar = (Y5.l) scope.f5600b;
        Y5.a aVar = (Y5.a) scope.c;
        lVar.f6275g = true;
        ArrayList arrayList2 = fVar.c;
        kotlin.jvm.internal.h.f(arrayList2, "getPermissionsToRequest(...)");
        if (arrayList2.isEmpty()) {
            aVar.b();
            return;
        }
        fVar.showNow(lVar.b(), "PermissionXRationaleDialogFragment");
        View view = (View) fVar.f27740d.getValue();
        kotlin.jvm.internal.h.f(view, "getPositiveButton(...)");
        View view2 = (View) fVar.f27741e.getValue();
        fVar.setCancelable(false);
        view.setClickable(true);
        view.setOnClickListener(new Y5.j(fVar, aVar, arrayList2, lVar));
        if (view2 != null) {
            view2.setClickable(true);
            view2.setOnClickListener(new Y5.k(0, fVar, aVar));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public coil.request.m y(coil.request.j jVar, coil.p039size.f fVar) {
        List list = jVar.j;
        Bitmap.Config config = jVar.f14396g;
        if (!list.isEmpty() && !kotlin.collections.p.c0(config, coil.util.k.f14464a)) {
            config = Bitmap.Config.ARGB_8888;
        } else if (coil.util.a.b(config)) {
            if (u(jVar, config)) {
                if (!((coil.util.m) this.f22066d).a(fVar)) {
                }
            }
            config = Bitmap.Config.ARGB_8888;
        }
        p000a.a aVar = fVar.f14449a;
        coil.p039size.b bVar = coil.p039size.b.f14445e;
        return new coil.request.m(jVar.f14391a, config, null, fVar, (aVar.equals(bVar) || fVar.f14450b.equals(bVar)) ? Scale.FIT : jVar.f14382A, coil.util.h.a(jVar), jVar.f14403p && jVar.j.isEmpty() && config != Bitmap.Config.ALPHA_8, jVar.f14404q, jVar.f14395f, jVar.f14399l, jVar.f14400m, jVar.f14383B, jVar.f14405r, jVar.f14406s, jVar.f14407t);
    }

    public void z(int i3, int i10, int i11, long j) {
        ((MediaCodec) this.f22065b).queueInputBuffer(i3, 0, i10, j, i11);
    }

    public /* synthetic */ x(int i3, boolean z10) {
        this.f22064a = i3;
    }

    public x(Context context, BluetoothAdapter bluetoothAdapter) {
        this.f22064a = 4;
        kotlin.jvm.internal.h.g(context, "context");
        this.f22065b = context;
        this.c = "Fc#".concat("BondProfileHelper");
        B6.a aVar = new B6.a(this, 9);
        Q8.j jVar = new Q8.j(this, 0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
        intentFilter.addAction("android.bluetooth.device.action.PAIRING_CANCEL");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
        context.registerReceiver(aVar, intentFilter);
        if (bluetoothAdapter != null) {
            bluetoothAdapter.getProfileProxy(context, jVar, 1);
        }
    }

    public x(p154m.d dVar, L4.e eVar, ArrayList arrayList) {
        this.f22064a = 3;
        this.f22065b = eVar;
        this.c = arrayList;
        this.f22066d = new N7.n(dVar, eVar);
    }

    public x(coil.i iVar, coil.util.p pVar) {
        Object c0168c;
        this.f22064a = 14;
        this.f22065b = iVar;
        this.c = pVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            boolean z10 = coil.util.d.f14457a;
        } else {
            if (!coil.util.d.f14457a) {
                if (i3 != 26 && i3 != 27) {
                    c0168c = new C0168c(true);
                } else {
                    c0168c = new coil.util.o();
                }
            }
            this.f22066d = c0168c;
        }
        c0168c = new C0168c(false);
        this.f22066d = c0168c;
    }

    public x(n0 store, k0 factory, C0.c extras) {
        this.f22064a = 1;
        kotlin.jvm.internal.h.g(store, "store");
        kotlin.jvm.internal.h.g(factory, "factory");
        kotlin.jvm.internal.h.g(extras, "extras");
        this.f22065b = store;
        this.c = factory;
        this.f22066d = extras;
    }

    private final void G() {
    }

    private final void H() {
    }

    public x(p208q5.b bVar) throws FormatException {
        int i3;
        int i10;
        this.f22064a = 19;
        int i11 = bVar.f37402b;
        if (i11 >= 8 && i11 <= 144 && (i3 = i11 & 1) == 0) {
            int i12 = bVar.f37401a;
            com.google.zxing.datamatrix.decoder.e[] eVarArr = com.google.zxing.datamatrix.decoder.e.f22145h;
            if (i3 == 0 && (i12 & 1) == 0) {
                com.google.zxing.datamatrix.decoder.e[] eVarArr2 = com.google.zxing.datamatrix.decoder.e.f22145h;
                for (int i13 = 0; i13 < 48; i13++) {
                    com.google.zxing.datamatrix.decoder.e eVar = eVarArr2[i13];
                    int i14 = eVar.f22147b;
                    if (i14 == i11 && (i10 = eVar.c) == i12) {
                        this.f22066d = eVar;
                        if (bVar.f37402b == i14) {
                            int i15 = eVar.f22148d;
                            int i16 = eVar.f22149e;
                            int i17 = i14 / i15;
                            int i18 = i10 / i16;
                            p208q5.b bVar2 = new p208q5.b(i18 * i16, i17 * i15);
                            for (int i19 = 0; i19 < i17; i19++) {
                                int i20 = i19 * i15;
                                for (int i21 = 0; i21 < i18; i21++) {
                                    int i22 = i21 * i16;
                                    for (int i23 = 0; i23 < i15; i23++) {
                                        int i24 = ((i15 + 2) * i19) + 1 + i23;
                                        int i25 = i20 + i23;
                                        for (int i26 = 0; i26 < i16; i26++) {
                                            if (bVar.c(((i16 + 2) * i21) + 1 + i26, i24)) {
                                                bVar2.i(i22 + i26, i25);
                                            }
                                        }
                                    }
                                }
                            }
                            this.f22065b = bVar2;
                            this.c = new p208q5.b(bVar2.f37401a, bVar2.f37402b);
                            return;
                        }
                        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                    }
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    public x(com.ugreen.unisdk.h6magic.jl.operate.c cVar, x xVar, String str) {
        this.f22064a = 24;
        this.f22065b = cVar;
        this.f22066d = xVar;
        this.c = str;
    }

    public x(String str, int i3) {
        this.f22064a = i3;
        switch (i3) {
            case 18:
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
                this.f22065b = cVar;
                this.f22066d = cVar;
                this.c = str;
                break;
            default:
                C1154x c1154x = new C1154x();
                c1154x.k = str;
                this.f22065b = new C1155y(c1154x);
                break;
        }
    }

    public x(W4.b bVar, View view) {
        Object dVar;
        this.f22064a = 7;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            dVar = new W4.f();
        } else {
            dVar = i3 >= 33 ? new W4.d() : null;
        }
        this.f22065b = dVar;
        this.c = bVar;
        this.f22066d = view;
    }

    public x(int i3) {
        this.f22064a = i3;
        switch (i3) {
            case 21:
                U0 u0C = AbstractC2086k.c(Boolean.FALSE);
                this.f22065b = u0C;
                this.c = new LinkedHashSet();
                this.f22066d = u0C;
                break;
            default:
                this.f22066d = new com.facebook.imagepipeline.cache.m(10);
                break;
        }
    }

    public x(Y.f fVar) {
        this.f22064a = 12;
        this.f22065b = new ArrayList();
        this.c = new androidx.constraintlayout.core.widgets.analyzer.b();
        this.f22066d = fVar;
    }

    public x(MediaCodec mediaCodec) {
        this.f22064a = 13;
        this.f22065b = mediaCodec;
        if (G.f575a < 21) {
            this.c = mediaCodec.getInputBuffers();
            this.f22066d = mediaCodec.getOutputBuffers();
        }
    }

    public x(com.bumptech.glide.load.resource.bitmap.y yVar, p029c3.d dVar) {
        this.f22064a = 8;
        this.f22066d = new G1.b(this, 13);
        this.f22065b = yVar;
        this.c = dVar;
    }

    public x(androidx.core.util.e eVar, p083g2.a aVar, p083g2.c cVar) {
        this.f22064a = 29;
        this.f22066d = eVar;
        this.f22065b = aVar;
        this.c = cVar;
    }

    public x(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f22064a = 17;
        p071f2.f.c(fVar, "Argument must not be null");
        this.f22065b = fVar;
        p071f2.f.c(arrayList, "Argument must not be null");
        this.c = arrayList;
        this.f22066d = new com.bumptech.glide.load.data.h(parcelFileDescriptor);
    }

    public x(Context context, String str, Y6.a callback) {
        this.f22064a = 6;
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(callback, "callback");
        this.f22065b = context;
        this.c = str;
        this.f22066d = callback;
    }

    public x(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        this.f22064a = 0;
        z.b("bound for type variable", typeArr);
        genericDeclaration.getClass();
        this.f22065b = genericDeclaration;
        str.getClass();
        this.c = str;
        this.f22066d = ImmutableList.copyOf(typeArr);
    }
}
