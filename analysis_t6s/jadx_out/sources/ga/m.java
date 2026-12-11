package ga;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Toast f30672a;

    public static final int a(int i3, int i10, int i11) {
        int i12 = UButton.f29812d;
        if (i10 == 1) {
            if (i3 == 1) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_secondary_outline_large : R.style.uikit_button_secondary_outline_mini;
                }
                return R.style.uikit_button_secondary_outline_small;
            }
            if (i3 == 2) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_warning_outline_large : R.style.uikit_button_warning_outline_mini;
                }
                return R.style.uikit_button_warning_outline_small;
            }
            if (i3 == 3) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_danger_outline_large : R.style.uikit_button_danger_outline_mini;
                }
                return R.style.uikit_button_danger_outline_small;
            }
            if (i3 != 4) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_primary_outline_large : R.style.uikit_button_primary_outline_mini;
                }
                return R.style.uikit_button_primary_outline_small;
            }
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_brand_outline_large : R.style.uikit_button_brand_outline_mini;
            }
            return R.style.uikit_button_brand_outline_small;
        }
        if (i10 != 2) {
            if (i3 == 1) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_secondary_solid_large : R.style.uikit_button_secondary_solid_mini;
                }
                return R.style.uikit_button_secondary_solid_small;
            }
            if (i3 == 2) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_warning_solid_large : R.style.uikit_button_warning_solid_mini;
                }
                return R.style.uikit_button_warning_solid_small;
            }
            if (i3 == 3) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_danger_solid_large : R.style.uikit_button_danger_solid_mini;
                }
                return R.style.uikit_button_danger_solid_small;
            }
            if (i3 != 4) {
                if (i11 != 1) {
                    return i11 != 2 ? R.style.uikit_button_primary_solid_large : R.style.uikit_button_primary_solid_mini;
                }
                return R.style.uikit_button_primary_solid_small;
            }
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_brand_solid_large : R.style.uikit_button_brand_solid_mini;
            }
            return R.style.uikit_button_brand_solid_small;
        }
        if (i3 == 1) {
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_secondary_none_large : R.style.uikit_button_secondary_none_mini;
            }
            return R.style.uikit_button_secondary_none_small;
        }
        if (i3 == 2) {
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_warning_none_large : R.style.uikit_button_warning_none_mini;
            }
            return R.style.uikit_button_warning_none_small;
        }
        if (i3 == 3) {
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_danger_none_large : R.style.uikit_button_danger_none_mini;
            }
            return R.style.uikit_button_danger_none_small;
        }
        if (i3 != 4) {
            if (i11 != 1) {
                return i11 != 2 ? R.style.uikit_button_primary_none_large : R.style.uikit_button_primary_none_mini;
            }
            return R.style.uikit_button_primary_none_small;
        }
        if (i11 != 1) {
            return i11 != 2 ? R.style.uikit_button_brand_none_large : R.style.uikit_button_brand_none_mini;
        }
        return R.style.uikit_button_brand_none_small;
    }

    public static void b(Context context, CharSequence text) {
        kotlin.jvm.internal.h.g(text, "text");
        c(context, 0, text);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public static Toast c(Context context, int i3, CharSequence charSequence) {
        char c;
        int i10;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Toast toast = f30672a;
        if (toast != null) {
            toast.cancel();
        }
        Toast toast2 = new Toast(context);
        if (i3 == 0) {
            c = 0;
        } else if (i3 == 1) {
            c = 1;
        } else if (i3 == 2) {
            c = 2;
        } else if (i3 != 3) {
            c = 0;
        } else {
            c = 3;
        }
        boolean z10 = c != 0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setMinimumWidth(p195p6.a.n(R.dimen.dp_104, linearLayout));
        linearLayout.setPaddingRelative(p195p6.a.n(R.dimen.dp_16, linearLayout), p195p6.a.n(R.dimen.dp_8, linearLayout), p195p6.a.n(R.dimen.dp_16, linearLayout), p195p6.a.n(R.dimen.dp_8, linearLayout));
        linearLayout.setBackgroundResource(R.drawable.uikit_toast_bg);
        if (z10) {
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            if (c != 2) {
                i10 = c != 3 ? R.drawable.ic_uikit_success : R.drawable.ic_uikit_about;
            } else {
                i10 = R.drawable.ic_uikit_close;
            }
            imageView.setImageDrawable(kotlin.reflect.full.a.v(i10, context));
            imageView.setColorFilter(p195p6.a.h(R.color.color_icon_inverse_primary, imageView));
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(p195p6.a.n(R.dimen.dp_32, imageView), p195p6.a.n(R.dimen.dp_32, imageView)));
        }
        TextView textView = new TextView(context);
        textView.setTextDirection(5);
        textView.setTextAppearance(R.style.text_body_1_regular);
        textView.setGravity(17);
        textView.setMaxWidth(p195p6.a.n(R.dimen.dp_220, textView));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(p195p6.a.h(R.color.color_font_inverse_primary, textView));
        int iN = z10 ? p195p6.a.n(R.dimen.dp_8, textView) : 0;
        textView.setPaddingRelative(iN, p195p6.a.n(R.dimen.dp_4, textView), iN, p195p6.a.n(R.dimen.dp_4, textView));
        textView.setText(charSequence);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = z10 ? p195p6.a.n(R.dimen.dp_8, linearLayout) : 0;
        linearLayout.addView(textView, layoutParams);
        toast2.setView(linearLayout);
        toast2.setGravity(17, 0, 0);
        toast2.setDuration(0);
        f30672a = toast2;
        toast2.show();
        return toast2;
    }
}
