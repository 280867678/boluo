package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.util.SparseArray;
import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public abstract class AnimationApi<T> {
    SparseArray<BaseAnimationConfig> configs;

    /* JADX WARN: Multi-variable type inference failed */
    public T withAlpha(@NonNull AlphaConfig alphaConfig) {
        appendConfigs(alphaConfig);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T withScale(@NonNull ScaleConfig scaleConfig) {
        appendConfigs(scaleConfig);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T withTranslation(@NonNull TranslationConfig translationConfig) {
        appendConfigs(translationConfig);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T withRotation(@NonNull RotationConfig rotationConfig) {
        appendConfigs(rotationConfig);
        return this;
    }

    void appendConfigs(@NonNull BaseAnimationConfig baseAnimationConfig) {
        if (this.configs == null) {
            this.configs = new SparseArray<>();
        }
        this.configs.delete(baseAnimationConfig.key());
        this.configs.append(baseAnimationConfig.key(), baseAnimationConfig);
    }
}
