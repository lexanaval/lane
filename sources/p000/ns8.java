package p000;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ns8 extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final boolean f24326a;

    /* JADX INFO: renamed from: b */
    public final boolean f24327b;

    public ns8(boolean z, boolean z2) {
        this.f24326a = z;
        this.f24327b = z2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f24326a);
        textPaint.setStrikeThruText(this.f24327b);
    }
}
