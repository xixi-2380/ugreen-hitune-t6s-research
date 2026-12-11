package He;

import He.d;
import U2.k;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import androidx.appcompat.widget.C0353u;
import androidx.appcompat.widget.N0;
import androidx.appcompat.widget.i1;
import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.i0;
import com.google.common.base.y;
import com.google.common.collect.C1216g1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.ux.util.f;
import io.reactivex.rxjava3.internal.schedulers.i;
import io.reactivex.rxjava3.internal.schedulers.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.h;
import kotlin.m;
import p146l4.q;
import p272wb.e;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements p126j6.b, e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile d f2551g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2553b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2556f;

    public d(int i3) {
        switch (i3) {
            case 6:
                this.f2552a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.f2553b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.f2554d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.f2555e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f2556f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
            case 7:
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new k("OperationQueue", 1));
                h.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(Cust…actory(\"OperationQueue\"))");
                this.f2552a = executorServiceNewCachedThreadPool;
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new k("OperationCallback", 1));
                h.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(…ory(\"OperationCallback\"))");
                this.f2553b = executorServiceNewSingleThreadExecutor;
                u uVar = io.reactivex.rxjava3.schedulers.e.f33110a;
                this.c = new i(executorServiceNewSingleThreadExecutor);
                ExecutorService executorServiceNewCachedThreadPool2 = Executors.newCachedThreadPool(new k("ProtocolReceiveQueue", 1));
                h.f(executorServiceNewCachedThreadPool2, "newCachedThreadPool(Cust…(\"ProtocolReceiveQueue\"))");
                this.f2554d = executorServiceNewCachedThreadPool2;
                ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor(new k("ProtocolReceiveCallback", 1));
                h.f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(…rotocolReceiveCallback\"))");
                this.f2555e = executorServiceNewSingleThreadExecutor2;
                this.f2556f = new i(executorServiceNewSingleThreadExecutor2);
                break;
            default:
                this.f2552a = new a("udid");
                this.f2553b = new a("oaid");
                this.f2554d = new a("vaid");
                this.c = new a("aaid");
                this.f2555e = new A3.a(15, false);
                break;
        }
    }

    public static b g(Cursor cursor) {
        b bVar = new b(0);
        bVar.f2549d = null;
        bVar.f2548b = 0;
        bVar.c = System.currentTimeMillis() + 86400000;
        if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex(TmpConstant.PROPERTY_VALUE);
            if (columnIndex >= 0) {
                bVar.f2549d = cursor.getString(columnIndex);
            }
            int columnIndex2 = cursor.getColumnIndex(TmpConstant.PAYLOAD_CODE);
            if (columnIndex2 >= 0) {
                bVar.f2548b = cursor.getInt(columnIndex2);
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                bVar.c = cursor.getLong(columnIndex3);
            }
        }
        return bVar;
    }

    public static final d h() {
        if (f2551g == null) {
            synchronized (d.class) {
                try {
                    if (f2551g == null) {
                        f2551g = new d(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2551g;
    }

    public static void j(Menu menu, MenuItemOption menuItemOption) {
        menu.add(0, menuItemOption.getId(), menuItemOption.getOrder(), menuItemOption.getTitleResource()).setShowAsAction(1);
    }

    public static void k(Menu menu, MenuItemOption menuItemOption, p051dc.a aVar) {
        if (aVar != null && menu.findItem(menuItemOption.getId()) == null) {
            j(menu, menuItemOption);
        } else {
            if (aVar != null || menu.findItem(menuItemOption.getId()) == null) {
                return;
            }
            menu.removeItem(menuItemOption.getId());
        }
    }

    public static boolean m(int[] iArr, int i3) {
        for (int i10 : iArr) {
            if (i10 == i3) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList p(int i3, Context context) {
        int iC = i1.c(R.attr.colorControlHighlight, context);
        int iB = i1.b(R.attr.colorButtonNormal, context);
        int[] iArr = i1.f7878b;
        int[] iArr2 = i1.f7879d;
        int iG = p093h0.b.g(iC, i3);
        return new ColorStateList(new int[][]{iArr, iArr2, i1.c, i1.f7881f}, new int[]{iB, iG, p093h0.b.g(iC, i3), i3});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q q(Ac.c cVar, ImmutableList immutableList, q qVar, g0 g0Var) {
        i0 i0VarH1 = cVar.h1();
        int iF1 = cVar.f1();
        Object objL = i0VarH1.o() ? null : i0VarH1.l(iF1);
        int iB = (cVar.s1() || i0VarH1.o()) ? -1 : i0VarH1.f(iF1, g0Var, false).b(AbstractC1137f.b(cVar.g1()) - g0Var.f20799e);
        for (int i3 = 0; i3 < immutableList.size(); i3++) {
            q qVar2 = (q) immutableList.get(i3);
            if (t(qVar2, objL, cVar.s1(), cVar.d1(), cVar.e1(), iB)) {
                return qVar2;
            }
        }
        if (immutableList.isEmpty() && qVar != null && t(qVar, objL, cVar.s1(), cVar.d1(), cVar.e1(), iB)) {
            return qVar;
        }
        return null;
    }

    public static LayerDrawable r(N0 n6, Context context, int i3) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i3);
        Drawable drawableC = n6.c(R.drawable.abc_star_black_48dp, context);
        Drawable drawableC2 = n6.c(R.drawable.abc_star_half_black_48dp, context);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean t(q qVar, Object obj, boolean z10, int i3, int i10, int i11) {
        Object obj2 = qVar.f35603a;
        int i12 = qVar.f35604b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z10 && i12 == i3 && qVar.c == i10) {
            return true;
        }
        return !z10 && i12 == -1 && qVar.f35606e == i11;
    }

    public static void u(Drawable drawable, int i3, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0353u.f7956b;
        }
        drawableMutate.setColorFilter(C0353u.c(i3, mode));
    }

    @Override // p126j6.b
    public byte[] a(int i3) {
        return (byte[]) ((SparseArray) this.c).get(i3);
    }

    @Override // p126j6.b
    public SparseArray b() {
        return (SparseArray) this.c;
    }

    @Override // p272wb.e
    public void c(Canvas canvas) {
        p283xb.a aVar = (p283xb.a) this.f2554d;
        Paint paint = aVar.f38466a;
        String str = (String) this.f2553b;
        int length = str.length();
        Rect rect = (Rect) this.f2555e;
        paint.getTextBounds(str, 0, length, rect);
        Paint paint2 = aVar.f38466a;
        Paint.FontMetrics fontMetrics = (Paint.FontMetrics) this.f2556f;
        paint2.getFontMetrics(fontMetrics);
        RectF rectF = (RectF) this.f2552a;
        canvas.drawText(str, (rectF.right / 2.0f) + f.b(34), rectF.bottom + f.b(8), paint2);
        String str2 = (String) this.c;
        paint2.getTextBounds(str2, 0, str2.length(), rect);
        paint2.getFontMetrics(fontMetrics);
        h.g(fontMetrics, "<this>");
        float f10 = (-fontMetrics.top) + CropImageView.DEFAULT_ASPECT_RATIO;
        float f11 = rectF.top;
        h.g(rect, "<this>");
        float fWidth = f11 + ((int) (rect.width() + 2.0f));
        int iSave = canvas.save();
        canvas.rotate(-90.0f, f10, fWidth);
        try {
            canvas.drawText(str2, f10, fWidth, paint2);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // p126j6.b
    public List d() {
        return (List) this.f2552a;
    }

    @Override // p126j6.b
    public List e() {
        return (List) this.f2553b;
    }

    @Override // p126j6.b
    public byte[] f(ParcelUuid parcelUuid) {
        if (parcelUuid == null) {
            return null;
        }
        return (byte[]) ((Map) this.f2554d).get(parcelUuid);
    }

    @Override // p126j6.b
    public byte[] getBytes() {
        return (byte[]) this.f2556f;
    }

    @Override // p126j6.b
    public String getDeviceName() {
        return (String) this.f2555e;
    }

    public boolean i(Context context, boolean z10) {
        String str;
        A3.a aVar = (A3.a) this.f2555e;
        boolean z11 = false;
        if (aVar.t0() && !z10) {
            Boolean bool = (Boolean) aVar.c;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0);
            Cursor cursorQuery = null;
            String str2 = (providerInfoResolveContentProvider == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) ? null : providerInfoResolveContentProvider.packageName;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str2, 0);
                    str = packageInfo != null ? packageInfo.versionName : null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    e10.getMessage();
                }
                if (aVar.t0()) {
                    if (TextUtils.isEmpty(str) ? false : TextUtils.equals((String) aVar.f49b, str)) {
                        "use same version cache, safeVersion : ".concat(String.valueOf(str));
                        Boolean bool2 = (Boolean) aVar.c;
                        if (bool2 != null) {
                            return bool2.booleanValue();
                        }
                        return false;
                    }
                }
                aVar.f49b = str;
                try {
                    try {
                        cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                        if (cursorQuery == null) {
                            if (cursorQuery != null) {
                            }
                            "query support, result : ".concat(String.valueOf(z11));
                            aVar.c = Boolean.valueOf(z11);
                            return z11;
                        }
                        b bVarG = g(cursorQuery);
                        if (1000 != bVarG.f2548b || "0".equals((String) bVarG.f2549d)) {
                            z11 = true;
                        }
                    } catch (Exception e11) {
                        e11.getMessage();
                        if (cursorQuery != null) {
                        }
                    }
                    cursorQuery.close();
                    "query support, result : ".concat(String.valueOf(z11));
                    aVar.c = Boolean.valueOf(z11);
                    return z11;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        return false;
    }

    public void l(C1216g1 c1216g1, q qVar, i0 i0Var) {
        if (qVar == null) {
            return;
        }
        if (i0Var.b(qVar.f35603a) != -1) {
            c1216g1.g(qVar, i0Var);
            return;
        }
        i0 i0Var2 = (i0) ((ImmutableMap) this.c).get(qVar);
        if (i0Var2 != null) {
            c1216g1.g(qVar, i0Var2);
        }
    }

    public synchronized void n(Context context) {
        if (((c) this.f2556f) != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        c cVar = new c(0);
        this.f2556f = cVar;
        context.registerReceiver(cVar, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    public G o() {
        com.ugreen.aiaudio.platform.android.k kVar;
        if (!((AtomicBoolean) this.f2556f).compareAndSet(false, true)) {
            return new F(m.f33901a);
        }
        synchronized (this.f2554d) {
            kVar = (com.ugreen.aiaudio.platform.android.k) this.f2555e;
            this.f2555e = null;
        }
        G g3 = kVar != null ? kVar.g() : new F(m.f33901a);
        return g3 instanceof E ? g3 : kVar != null ? kVar.a() : new F(m.f33901a);
    }

    public ColorStateList s(int i3, Context context) {
        if (i3 == R.drawable.abc_edit_text_material) {
            return T4.c.d(R.color.abc_tint_edittext, context);
        }
        if (i3 == R.drawable.abc_switch_track_mtrl_alpha) {
            return T4.c.d(R.color.abc_tint_switch_track, context);
        }
        if (i3 != R.drawable.abc_switch_thumb_material) {
            if (i3 == R.drawable.abc_btn_default_mtrl_shape) {
                return p(i1.c(R.attr.colorButtonNormal, context), context);
            }
            if (i3 == R.drawable.abc_btn_borderless_material) {
                return p(0, context);
            }
            if (i3 == R.drawable.abc_btn_colored_material) {
                return p(i1.c(R.attr.colorAccent, context), context);
            }
            if (i3 == R.drawable.abc_spinner_mtrl_am_alpha || i3 == R.drawable.abc_spinner_textfield_background_material) {
                return T4.c.d(R.color.abc_tint_spinner, context);
            }
            if (m((int[]) this.f2553b, i3)) {
                return i1.d(R.attr.colorControlNormal, context);
            }
            if (m((int[]) this.f2555e, i3)) {
                return T4.c.d(R.color.abc_tint_default, context);
            }
            if (m((int[]) this.f2556f, i3)) {
                return T4.c.d(R.color.abc_tint_btn_checkable, context);
            }
            if (i3 == R.drawable.abc_seekbar_thumb_material) {
                return T4.c.d(R.color.abc_tint_seek_thumb, context);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = i1.d(R.attr.colorSwitchThumbNormal, context);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = i1.f7878b;
            iArr2[0] = i1.b(R.attr.colorSwitchThumbNormal, context);
            iArr[1] = i1.f7880e;
            iArr2[1] = i1.c(R.attr.colorControlActivated, context);
            iArr[2] = i1.f7881f;
            iArr2[2] = i1.c(R.attr.colorSwitchThumbNormal, context);
        } else {
            int[] iArr3 = i1.f7878b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = i1.f7880e;
            iArr2[1] = i1.c(R.attr.colorControlActivated, context);
            iArr[2] = i1.f7881f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void v(i0 i0Var) {
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        if (((ImmutableList) this.f2553b).isEmpty()) {
            l(c1216g1Builder, (q) this.f2555e, i0Var);
            if (!y.u((q) this.f2556f, (q) this.f2555e)) {
                l(c1216g1Builder, (q) this.f2556f, i0Var);
            }
            if (!y.u((q) this.f2554d, (q) this.f2555e) && !y.u((q) this.f2554d, (q) this.f2556f)) {
                l(c1216g1Builder, (q) this.f2554d, i0Var);
            }
        } else {
            for (int i3 = 0; i3 < ((ImmutableList) this.f2553b).size(); i3++) {
                l(c1216g1Builder, (q) ((ImmutableList) this.f2553b).get(i3), i0Var);
            }
            if (!((ImmutableList) this.f2553b).contains((q) this.f2554d)) {
                l(c1216g1Builder, (q) this.f2554d, i0Var);
            }
        }
        this.c = c1216g1Builder.a();
    }

    public d(Context context, BluetoothDevice bluetoothDevice, String uuid) throws IOException {
        h.g(context, "context");
        h.g(uuid, "uuid");
        this.f2552a = bluetoothDevice;
        this.f2553b = uuid;
        if (T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            Log.i("BluetoothConnection", "createRfcommSocket: 1");
            boolean z10 = l.f27667a;
            com.tencent.mars.xlog.Log.i("BluetoothConnection", "createRfcommSocket: 1");
        }
        UUID uuidFromString = UUID.fromString(uuid);
        StringBuilder sbO = androidx.media3.common.d.o("createRfcommSocket: ", bluetoothDevice.getName(), "-", bluetoothDevice.getAddress(), "-");
        sbO.append(uuid);
        Log.i("BluetoothConnection", sbO.toString());
        boolean z11 = l.f27667a;
        StringBuilder sbO2 = androidx.media3.common.d.o("createRfcommSocket: ", bluetoothDevice.getName(), "-", bluetoothDevice.getAddress(), "-");
        sbO2.append(uuid);
        com.tencent.mars.xlog.Log.i("BluetoothConnection", sbO2.toString());
        BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(uuidFromString);
        h.d(bluetoothSocketCreateRfcommSocketToServiceRecord);
        this.c = bluetoothSocketCreateRfcommSocketToServiceRecord;
        final int i3 = 0;
        this.f2554d = kotlin.d.b(new p051dc.a(this) { // from class: ja.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f33509b;

            {
                this.f33509b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return ((BluetoothSocket) this.f33509b.c).getOutputStream();
                    case 1:
                        return ((BluetoothSocket) this.f33509b.c).getInputStream();
                    default:
                        return ((BluetoothSocket) this.f33509b.c).getRemoteDevice();
                }
            }
        });
        final int i10 = 1;
        this.f2555e = kotlin.d.b(new p051dc.a(this) { // from class: ja.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f33509b;

            {
                this.f33509b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return ((BluetoothSocket) this.f33509b.c).getOutputStream();
                    case 1:
                        return ((BluetoothSocket) this.f33509b.c).getInputStream();
                    default:
                        return ((BluetoothSocket) this.f33509b.c).getRemoteDevice();
                }
            }
        });
        final int i11 = 2;
        this.f2556f = kotlin.d.b(new p051dc.a(this) { // from class: ja.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f33509b;

            {
                this.f33509b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return ((BluetoothSocket) this.f33509b.c).getOutputStream();
                    case 1:
                        return ((BluetoothSocket) this.f33509b.c).getInputStream();
                    default:
                        return ((BluetoothSocket) this.f33509b.c).getRemoteDevice();
                }
            }
        });
    }

    public d(ArrayList arrayList, ArrayList arrayList2, SparseArray sparseArray, HashMap map, String str, byte[] bArr) {
        this.f2552a = arrayList;
        this.f2553b = arrayList2;
        this.c = sparseArray;
        this.f2554d = map;
        this.f2555e = str;
        this.f2556f = bArr;
    }
}
