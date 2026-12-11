package com.ugreen.webview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import com.ugreen.webview.R;
import p015b1.a;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AiTranslateBinding implements a {
    public final EditText aiTransInput;
    public final TextView aiTransInputInfo;
    public final Spinner aiTransItransType;
    public final TextView aiTransItransTypeInfo;
    public final Spinner aiTransLanguage;
    public final TextView aiTransLanguageInfo;
    public final LinearLayout aiTransLanguageLayout;
    public final TextView aiTransResult;
    public final TextView aiTransResultInfo;
    public final Button aiTransTranslateBtn;
    private final RelativeLayout rootView;

    private AiTranslateBinding(RelativeLayout relativeLayout, EditText editText, TextView textView, Spinner spinner, TextView textView2, Spinner spinner2, TextView textView3, LinearLayout linearLayout, TextView textView4, TextView textView5, Button button) {
        this.rootView = relativeLayout;
        this.aiTransInput = editText;
        this.aiTransInputInfo = textView;
        this.aiTransItransType = spinner;
        this.aiTransItransTypeInfo = textView2;
        this.aiTransLanguage = spinner2;
        this.aiTransLanguageInfo = textView3;
        this.aiTransLanguageLayout = linearLayout;
        this.aiTransResult = textView4;
        this.aiTransResultInfo = textView5;
        this.aiTransTranslateBtn = button;
    }

    public static AiTranslateBinding bind(View view) {
        int i3 = R.id.ai_trans_input;
        EditText editText = (EditText) d.t(i3, view);
        if (editText != null) {
            i3 = R.id.ai_trans_input_info;
            TextView textView = (TextView) d.t(i3, view);
            if (textView != null) {
                i3 = R.id.ai_trans_itrans_type;
                Spinner spinner = (Spinner) d.t(i3, view);
                if (spinner != null) {
                    i3 = R.id.ai_trans_itrans_type_info;
                    TextView textView2 = (TextView) d.t(i3, view);
                    if (textView2 != null) {
                        i3 = R.id.ai_trans_language;
                        Spinner spinner2 = (Spinner) d.t(i3, view);
                        if (spinner2 != null) {
                            i3 = R.id.ai_trans_language_info;
                            TextView textView3 = (TextView) d.t(i3, view);
                            if (textView3 != null) {
                                i3 = R.id.ai_trans_language_layout;
                                LinearLayout linearLayout = (LinearLayout) d.t(i3, view);
                                if (linearLayout != null) {
                                    i3 = R.id.ai_trans_result;
                                    TextView textView4 = (TextView) d.t(i3, view);
                                    if (textView4 != null) {
                                        i3 = R.id.ai_trans_result_info;
                                        TextView textView5 = (TextView) d.t(i3, view);
                                        if (textView5 != null) {
                                            i3 = R.id.ai_trans_translate_btn;
                                            Button button = (Button) d.t(i3, view);
                                            if (button != null) {
                                                return new AiTranslateBinding((RelativeLayout) view, editText, textView, spinner, textView2, spinner2, textView3, linearLayout, textView4, textView5, button);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static AiTranslateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AiTranslateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.ai_translate, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p015b1.a
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
