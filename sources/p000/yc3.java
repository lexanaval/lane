package p000;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yc3 extends kg3 {

    /* JADX INFO: renamed from: M */
    public final CharSequence f41671M;

    /* JADX INFO: renamed from: N */
    public final TextPaint f41672N;

    public yc3(CharSequence charSequence, TextPaint textPaint) {
        this.f41671M = charSequence;
        this.f41672N = textPaint;
    }

    @Override // p000.kg3
    /* JADX INFO: renamed from: H */
    public final int mo6304H(int i) {
        CharSequence charSequence = this.f41671M;
        return this.f41672N.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // p000.kg3
    /* JADX INFO: renamed from: J */
    public final int mo6305J(int i) {
        CharSequence charSequence = this.f41671M;
        return this.f41672N.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
