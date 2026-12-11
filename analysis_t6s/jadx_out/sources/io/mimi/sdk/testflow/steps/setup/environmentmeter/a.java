package io.mimi.sdk.testflow.steps.setup.environmentmeter;

import androidx.compose.foundation.text.o;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof a);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.mimi_interruption_headphones_troubleshoot_action_settings) + o.c(R.string.mimi_flow_setup_environment_action_mic_permission, o.c(R.string.mimi_generic_action_cancel, o.c(R.string.mimi_alert_permission_mic_denied_message, Integer.hashCode(R.string.mimi_alert_permission_mic_denied_title) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ExplanationData(title=2131952234, message=2131952233, cancelActionString=2131952462, requestPermissionActionString=2131952381, openSettingsActionString=2131952526)";
    }
}
