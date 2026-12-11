package androidx.compose.ui.platform;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f11781a = new C();

    public static void a(E e10, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        androidx.compose.ui.semantics.p pVar;
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        int i3 = 0;
        while (i3 < longSparseArray.size()) {
            int i10 = i3 + 1;
            long jKeyAt = longSparseArray.keyAt(i3);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null) {
                int[] iArr = E.f11796N;
                H0 h10 = (H0) e10.n().get(Integer.valueOf((int) jKeyAt));
                if (h10 != null && (pVar = h10.f11842a) != null && (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.j.f12113i)) != null && (function1 = (Function1) aVar.f12091b) != null) {
                }
            }
            i3 = i10;
        }
    }

    public final void b(E e10, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        androidx.compose.ui.semantics.p pVar;
        for (long j : jArr) {
            int[] iArr2 = E.f11796N;
            H0 h10 = (H0) e10.n().get(Integer.valueOf((int) j));
            if (h10 != null && (pVar = h10.f11842a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(e10.f11810a.getAutofillId(), pVar.f12135g);
                List list = (List) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.f12159u);
                String strO = list != null ? p195p6.a.o(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, list) : null;
                if (strO != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new androidx.compose.ui.text.f(6, strO, null)));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public final void c(E e10, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (kotlin.jvm.internal.h.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(e10, longSparseArray);
        } else {
            e10.f11810a.post(new A0.a(17, e10, longSparseArray));
        }
    }
}
