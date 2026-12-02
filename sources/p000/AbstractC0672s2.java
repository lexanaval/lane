package p000;

import android.graphics.RuntimeShader;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: renamed from: s2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0672s2 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ RuntimeShader m9532a(String str) {
        return new RuntimeShader(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ BoringLayout m9534c(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z, truncateAt, i2, true);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ EditorBoundsInfo.Builder m9536e() {
        return new EditorBoundsInfo.Builder();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m9540i() {
    }
}
