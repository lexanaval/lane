package p000;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Shader;

/* JADX INFO: renamed from: si */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0688si {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ BlendModeColorFilter m9805d(int i, BlendMode blendMode) {
        return new BlendModeColorFilter(i, blendMode);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ComposeShader m9806e(Shader shader, Shader shader2, BlendMode blendMode) {
        return new ComposeShader(shader, shader2, blendMode);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m9808g() {
    }
}
