package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.core.view.AbstractC0872f0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.appcompat.widget.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0319c1 extends LinearLayoutCompat implements p154m.c {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Wb.d f7801j0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Rect f7802A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int[] f7803B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int[] f7804C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ImageView f7805D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Drawable f7806E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f7807F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f7808G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Intent f7809H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Intent f7810I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final CharSequence f7811J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Y0 f7812K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public X0 f7813L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public View.OnFocusChangeListener f7814M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public View.OnClickListener f7815N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f7816O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f7817P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p217r0.a f7818Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f7819R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public CharSequence f7820S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f7821T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f7822U;
    public int V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f7823W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f7824a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CharSequence f7825b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f7826c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f7827d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public SearchableInfo f7828e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Bundle f7829f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final S0 f7830g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final S0 f7831h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final WeakHashMap f7832i0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchView$SearchAutoComplete f7833p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f7834q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f7835r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f7836s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f7837t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f7838u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f7839v;
    public final ImageView w;
    public final View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0316b1 f7840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f7841z;

    static {
        Wb.d dVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            Wb.d dVar2 = new Wb.d();
            dVar2.f5577a = null;
            dVar2.f5578b = null;
            dVar2.c = null;
            Wb.d.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                dVar2.f5577a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                dVar2.f5578b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                dVar2.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            dVar = dVar2;
        }
        f7801j0 = dVar;
    }

    public AbstractC0319c1(Context context) {
        super(context, null, R.attr.searchViewStyle);
        this.f7841z = new Rect();
        this.f7802A = new Rect();
        this.f7803B = new int[2];
        this.f7804C = new int[2];
        this.f7830g0 = new S0(this, 0);
        this.f7831h0 = new S0(this, 1);
        this.f7832i0 = new WeakHashMap();
        A4.m mVar = new A4.m(this, 5);
        U0 u3 = new U0(this);
        V0 v1 = new V0(this);
        int i3 = 1;
        M m2 = new M(this, i3);
        C0364z0 c0364z0 = new C0364z0(this, i3);
        R0 r3 = new R0(this, 0);
        int[] iArr = p092h.a.f30708u;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.searchViewStyle, 0);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(context, typedArrayObtainStyledAttributes);
        AbstractC0872f0.n(this, context, iArr, null, typedArrayObtainStyledAttributes, R.attr.searchViewStyle, 0);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f7833p = searchView$SearchAutoComplete;
        searchView$SearchAutoComplete.setSearchView(this);
        this.f7834q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f7835r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f7836s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f7837t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f7838u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f7839v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f7805D = imageView5;
        viewFindViewById.setBackground(cVar.p(20));
        viewFindViewById2.setBackground(cVar.p(25));
        imageView.setImageDrawable(cVar.p(23));
        imageView2.setImageDrawable(cVar.p(15));
        imageView3.setImageDrawable(cVar.p(12));
        imageView4.setImageDrawable(cVar.p(28));
        imageView5.setImageDrawable(cVar.p(23));
        this.f7806E = cVar.p(22);
        p000a.a.t0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f7807F = typedArrayObtainStyledAttributes.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f7808G = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        imageView.setOnClickListener(mVar);
        imageView3.setOnClickListener(mVar);
        imageView2.setOnClickListener(mVar);
        imageView4.setOnClickListener(mVar);
        searchView$SearchAutoComplete.setOnClickListener(mVar);
        searchView$SearchAutoComplete.addTextChangedListener(r3);
        searchView$SearchAutoComplete.setOnEditorActionListener(v1);
        searchView$SearchAutoComplete.setOnItemClickListener(m2);
        searchView$SearchAutoComplete.setOnItemSelectedListener(c0364z0);
        searchView$SearchAutoComplete.setOnKeyListener(u3);
        searchView$SearchAutoComplete.setOnFocusChangeListener(new T0(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(18, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f7811J = typedArrayObtainStyledAttributes.getText(14);
        this.f7820S = typedArrayObtainStyledAttributes.getText(21);
        int i10 = typedArrayObtainStyledAttributes.getInt(6, -1);
        if (i10 != -1) {
            setImeOptions(i10);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(5, -1);
        if (i11 != -1) {
            setInputType(i11);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(1, true));
        cVar.v();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f7809H = intent;
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f7810I = intent2;
        intent2.addFlags(ClientDefaults.MAX_MSG_SIZE);
        View viewFindViewById3 = findViewById(searchView$SearchAutoComplete.getDropDownAnchor());
        this.x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new K4.a(this, 2));
        }
        x(this.f7816O);
        u();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        searchView$SearchAutoComplete.setText(charSequence);
        searchView$SearchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f7822U = true;
        super.clearFocus();
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        searchView$SearchAutoComplete.clearFocus();
        searchView$SearchAutoComplete.setImeVisibility(false);
        this.f7822U = false;
    }

    public int getImeOptions() {
        return this.f7833p.getImeOptions();
    }

    public int getInputType() {
        return this.f7833p.getInputType();
    }

    public int getMaxWidth() {
        return this.V;
    }

    public CharSequence getQuery() {
        return this.f7833p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f7820S;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f7828e0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f7811J : getContext().getText(this.f7828e0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f7808G;
    }

    public int getSuggestionRowLayout() {
        return this.f7807F;
    }

    public p217r0.a getSuggestionsAdapter() {
        return this.f7818Q;
    }

    public final Intent j(String str, String str2, Uri uri, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f7825b0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f7829f0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f7828e0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7829f0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void l() {
        int i3 = Build.VERSION.SDK_INT;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        if (i3 >= 29) {
            W0.a(searchView$SearchAutoComplete);
            return;
        }
        Wb.d dVar = f7801j0;
        dVar.getClass();
        Wb.d.a();
        Method method = dVar.f5577a;
        if (method != null) {
            try {
                method.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        dVar.getClass();
        Wb.d.a();
        Method method2 = dVar.f5578b;
        if (method2 != null) {
            try {
                method2.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void m() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        if (!TextUtils.isEmpty(searchView$SearchAutoComplete.getText())) {
            searchView$SearchAutoComplete.setText("");
            searchView$SearchAutoComplete.requestFocus();
            searchView$SearchAutoComplete.setImeVisibility(true);
        } else if (this.f7816O) {
            X0 x1 = this.f7813L;
            if (x1 == null || !x1.onClose()) {
                clearFocus();
                x(true);
            }
        }
    }

    public final void n(int i3) {
        int position;
        String strH;
        Cursor cursor = this.f7818Q.c;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentJ = null;
            try {
                int i10 = f1.x;
                String strH2 = f1.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f7828e0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = f1.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f7828e0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = f1.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentJ = j(strH2, f1.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), strH3 == null ? null : Uri.parse(strH3), f1.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e10) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            }
            if (intentJ != null) {
                try {
                    getContext().startActivity(intentJ);
                } catch (RuntimeException e11) {
                    Log.e("SearchView", "Failed launch activity: " + intentJ, e11);
                }
            }
        }
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        searchView$SearchAutoComplete.setImeVisibility(false);
        searchView$SearchAutoComplete.dismissDropDown();
    }

    public final void o(int i3) {
        Editable text = this.f7833p.getText();
        Cursor cursor = this.f7818Q.c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i3)) {
            setQuery(text);
            return;
        }
        String strC = this.f7818Q.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    @Override // p154m.c
    public final void onActionViewCollapsed() {
        r("");
        clearFocus();
        x(true);
        this.f7833p.setImeOptions(this.f7827d0);
        this.f7826c0 = false;
    }

    @Override // p154m.c
    public final void onActionViewExpanded() {
        if (this.f7826c0) {
            return;
        }
        this.f7826c0 = true;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        int imeOptions = searchView$SearchAutoComplete.getImeOptions();
        this.f7827d0 = imeOptions;
        searchView$SearchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchView$SearchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f7830g0);
        post(this.f7831h0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (z10) {
            SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
            int[] iArr = this.f7803B;
            searchView$SearchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f7804C;
            getLocationInWindow(iArr2);
            int i13 = iArr[1] - iArr2[1];
            int i14 = iArr[0] - iArr2[0];
            int width = searchView$SearchAutoComplete.getWidth() + i14;
            int height = searchView$SearchAutoComplete.getHeight() + i13;
            Rect rect = this.f7841z;
            rect.set(i14, i13, width, height);
            int i15 = rect.left;
            int i16 = rect.right;
            int i17 = i12 - i10;
            Rect rect2 = this.f7802A;
            rect2.set(i15, 0, i16, i17);
            C0316b1 c0316b1 = this.f7840y;
            if (c0316b1 == null) {
                C0316b1 c0316b2 = new C0316b1(searchView$SearchAutoComplete, rect2, rect);
                this.f7840y = c0316b2;
                setTouchDelegate(c0316b2);
            } else {
                c0316b1.f7794b.set(rect2);
                Rect rect3 = c0316b1.f7795d;
                rect3.set(rect2);
                int i18 = -c0316b1.f7796e;
                rect3.inset(i18, i18);
                c0316b1.c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i3, int i10) {
        int i11;
        if (this.f7817P) {
            super.onMeasure(i3, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i12 = this.V;
            size = i12 > 0 ? Math.min(i12, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.V;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i11 = this.V) > 0) {
            size = Math.min(i11, size);
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(size2, Pow2.MAX_POW2));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0313a1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0313a1 c0313a1 = (C0313a1) parcelable;
        super.onRestoreInstanceState(c0313a1.f37714a);
        x(c0313a1.c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0313a1 c0313a1 = new C0313a1(super.onSaveInstanceState());
        c0313a1.c = this.f7817P;
        return c0313a1;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.f7830g0);
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void q() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        Editable text = searchView$SearchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        Y0 y6 = this.f7812K;
        if (y6 != null) {
            String string = text.toString();
            com.swmansion.rnscreens.Z z10 = (com.swmansion.rnscreens.Z) ((com.swmansion.rnscreens.Y) y6).f26121b;
            z10.j(new com.swmansion.rnscreens.events.e(z10.f26131m, z10.getId(), string, 1));
        } else {
            if (this.f7828e0 != null) {
                getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
            }
            searchView$SearchAutoComplete.setImeVisibility(false);
            searchView$SearchAutoComplete.dismissDropDown();
        }
    }

    public final void r(String str) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        searchView$SearchAutoComplete.setText(str);
        if (str != null) {
            searchView$SearchAutoComplete.setSelection(searchView$SearchAutoComplete.length());
            this.f7825b0 = str;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i3, Rect rect) {
        if (this.f7822U || !isFocusable()) {
            return false;
        }
        if (this.f7817P) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f7833p.requestFocus(i3, rect);
        if (zRequestFocus) {
            x(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f7833p.getText());
        int i3 = (!zIsEmpty || (this.f7816O && !this.f7826c0)) ? 0 : 8;
        ImageView imageView = this.f7839v;
        imageView.setVisibility(i3);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f7829f0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            m();
            return;
        }
        x(false);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        searchView$SearchAutoComplete.requestFocus();
        searchView$SearchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f7815N;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f7816O == z10) {
            return;
        }
        this.f7816O = z10;
        x(z10);
        u();
    }

    public void setImeOptions(int i3) {
        this.f7833p.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f7833p.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.V = i3;
        requestLayout();
    }

    public void setOnCloseListener(X0 x1) {
        this.f7813L = x1;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f7814M = onFocusChangeListener;
    }

    public void setOnQueryTextListener(Y0 y6) {
        this.f7812K = y6;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f7815N = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f7820S = charSequence;
        u();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f7821T = z10;
        p217r0.a aVar = this.f7818Q;
        if (aVar instanceof f1) {
            ((f1) aVar).f7852p = z10 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z10;
        this.f7828e0 = searchableInfo;
        Intent intent = null;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        if (searchableInfo != null) {
            searchView$SearchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchView$SearchAutoComplete.setImeOptions(this.f7828e0.getImeOptions());
            int inputType = this.f7828e0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f7828e0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchView$SearchAutoComplete.setInputType(inputType);
            p217r0.a aVar = this.f7818Q;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.f7828e0.getSuggestAuthority() != null) {
                f1 f1Var = new f1(getContext(), this, this.f7828e0, this.f7832i0);
                this.f7818Q = f1Var;
                searchView$SearchAutoComplete.setAdapter(f1Var);
                ((f1) this.f7818Q).f7852p = this.f7821T ? 2 : 1;
            }
            u();
        }
        SearchableInfo searchableInfo2 = this.f7828e0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f7828e0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f7809H;
            } else if (this.f7828e0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f7810I;
            }
            z10 = (intent == null || getContext().getPackageManager().resolveActivity(intent, DataUtil.SIZE_64K) == null) ? false : true;
        }
        this.f7823W = z10;
        if (z10) {
            searchView$SearchAutoComplete.setPrivateImeOptions("nm");
        }
        x(this.f7817P);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f7819R = z10;
        x(this.f7817P);
    }

    public void setSuggestionsAdapter(p217r0.a aVar) {
        this.f7818Q = aVar;
        this.f7833p.setAdapter(aVar);
    }

    public final void t() {
        int[] iArr = this.f7833p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f7835r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f7836s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void u() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.f7816O;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f7833p;
        CharSequence charSequence2 = charSequence;
        if (z10 && (drawable = this.f7806E) != null) {
            charSequence2 = charSequence;
            int textSize = (int) (((double) searchView$SearchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            charSequence2 = spannableStringBuilder;
        }
        charSequence2 = charSequence;
        searchView$SearchAutoComplete.setHint(charSequence2);
    }

    public final void v() {
        this.f7836s.setVisibility(((this.f7819R || this.f7823W) && !this.f7817P && (this.f7838u.getVisibility() == 0 || this.w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void w(boolean z10) {
        boolean z11 = this.f7819R;
        this.f7838u.setVisibility((!z11 || !(z11 || this.f7823W) || this.f7817P || !hasFocus() || (!z10 && this.f7823W)) ? 8 : 0);
    }

    public final void x(boolean z10) {
        this.f7817P = z10;
        int i3 = 8;
        int i10 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f7833p.getText());
        this.f7837t.setVisibility(i10);
        w(!zIsEmpty);
        this.f7834q.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f7805D;
        imageView.setVisibility((imageView.getDrawable() == null || this.f7816O) ? 8 : 0);
        s();
        if (this.f7823W && !this.f7817P && zIsEmpty) {
            this.f7838u.setVisibility(8);
            i3 = 0;
        }
        this.w.setVisibility(i3);
        v();
    }

    public void setOnSuggestionListener(Z0 z10) {
    }
}
