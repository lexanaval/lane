package p000;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e78 extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: i */
    public final d78 f7284i;

    /* JADX INFO: renamed from: j */
    public final float f7285j;

    /* JADX INFO: renamed from: k */
    public final ky5 f7286k = i15.m4847q(new ib8(9205357640488583168L));

    /* JADX INFO: renamed from: l */
    public final q42 f7287l = ae8.m271b(new mw7(this, 5));

    public e78(d78 d78Var, float f) {
        this.f7284i = d78Var;
        this.f7285j = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ld0.m6743L(textPaint, this.f7285j);
        textPaint.setShader((Shader) this.f7287l.getValue());
    }
}
