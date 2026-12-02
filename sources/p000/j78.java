package p000;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j78 extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final int f15871a;

    /* JADX INFO: renamed from: b */
    public final float f15872b;

    /* JADX INFO: renamed from: c */
    public final float f15873c;

    /* JADX INFO: renamed from: d */
    public final float f15874d;

    public j78(int i, float f, float f2, float f3) {
        this.f15871a = i;
        this.f15872b = f;
        this.f15873c = f2;
        this.f15874d = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f15874d, this.f15872b, this.f15873c, this.f15871a);
    }
}
