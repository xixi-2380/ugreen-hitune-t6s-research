package io.mimi.sdk.authflow.step;

import Eb.b;
import Eb.f;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.R0;
import androidx.cardview.widget.CardView;
import com.google.android.material.textfield.TextInputLayout;
import com.swmansion.rnscreens.W;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/BaseKeyboardAwareContentSection;", "Lio/mimi/sdk/authflow/step/BaseContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseKeyboardAwareContentSection extends BaseContentSection {
    public ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f31227d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseKeyboardAwareContentSection(View view) {
        super(view);
        h.g(view, "view");
    }

    @Override // io.mimi.sdk.authflow.step.BaseContentSection
    public final void c(boolean z10, a aVar) {
        super.c(z10, aVar);
        f fVarA = f.a(b());
        b bVar = (b) fVarA.c;
        this.f31227d = bVar;
        this.c = t.d0((TextView) fVarA.f1381e, (ImageView) fVarA.f1382f, (CardView) bVar.f1359d);
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.authflow.step.BaseKeyboardAwareContentSection$setupKeyBoardObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return m.f33901a;
            }

            public final void invoke(int i3) {
                boolean z11 = i3 > 0;
                if (!z11) {
                    i3 = this.this$0.f32602a.getContext().getResources().getDimensionPixelSize(R.dimen.mimi_standard_padding);
                }
                ((ViewGroup) this.this$0.f32602a).getChildAt(0).setPadding(((ViewGroup) this.this$0.f32602a).getPaddingLeft(), ((ViewGroup) this.this$0.f32602a).getPaddingTop(), ((ViewGroup) this.this$0.f32602a).getPaddingRight(), i3);
                ArrayList arrayList = this.this$0.c;
                if (arrayList == null) {
                    h.n("keyboardAwareViews");
                    throw null;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(z11 ? 8 : 0);
                }
            }
        };
        View view = this.f32602a;
        io.mimi.sdk.authflow.util.a aVar2 = new io.mimi.sdk.authflow.util.a(view, function1);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        h.f(viewTreeObserver, "view.viewTreeObserver");
        viewTreeObserver.addOnGlobalLayoutListener(aVar2);
    }

    public final void d(final EditText editText, final TextInputLayout textInputLayout) {
        editText.setOnFocusChangeListener(new W(this, 3));
        editText.addTextChangedListener(new R0(new Function1() { // from class: io.mimi.sdk.authflow.step.BaseKeyboardAwareContentSectionKt$makeWatcher$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Editable) obj);
                return m.f33901a;
            }

            public final void invoke(Editable it) {
                h.g(it, "it");
                if (editText.getText().toString().length() > 0) {
                    textInputLayout.setError(null);
                }
            }
        }));
    }

    public final void e() {
        b bVar = this.f31227d;
        if (bVar == null) {
            h.n("errorBinding");
            throw null;
        }
        CardView cardView = (CardView) bVar.f1359d;
        if (cardView.getAlpha() == 1.0f) {
            io.mimi.sdk.authflow.util.b.a(cardView, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void f(int i3) {
        b bVar = this.f31227d;
        if (bVar == null) {
            h.n("errorBinding");
            throw null;
        }
        CardView cardView = (CardView) bVar.f1359d;
        ((TextView) bVar.c).setText(i3);
        io.mimi.sdk.authflow.util.b.a(cardView, 1.0f);
    }
}
