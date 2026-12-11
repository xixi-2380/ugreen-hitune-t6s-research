package io.mimi.sdk.core.securestore;

import io.mimi.sdk.core.internal.personalization.updownpreset.persistence.UpDownPresetPersistentDto;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public void clear() {
        setUpDownPresets(null);
    }

    public abstract UpDownPresetPersistentDto getUpDownPresets();

    public abstract void setUpDownPresets(UpDownPresetPersistentDto upDownPresetPersistentDto);
}
