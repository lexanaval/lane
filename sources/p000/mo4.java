package p000;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mo4 implements LineHeightSpan {

    /* JADX INFO: renamed from: i */
    public final float f22551i;

    /* JADX INFO: renamed from: j */
    public final int f22552j;

    /* JADX INFO: renamed from: k */
    public final boolean f22553k;

    /* JADX INFO: renamed from: l */
    public final boolean f22554l;

    /* JADX INFO: renamed from: m */
    public final float f22555m;

    /* JADX INFO: renamed from: n */
    public final int f22556n;

    /* JADX INFO: renamed from: o */
    public int f22557o = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public int f22558p = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: q */
    public int f22559q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r */
    public int f22560r = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s */
    public int f22561s;

    /* JADX INFO: renamed from: t */
    public int f22562t;

    public mo4(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.f22551i = f;
        this.f22552j = i;
        this.f22553k = z;
        this.f22554l = z2;
        this.f22555m = f2;
        this.f22556n = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            ty3.m10582b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 > 0) {
            boolean z = i == 0;
            boolean z2 = i2 == this.f22552j;
            int i7 = this.f22556n;
            boolean z3 = this.f22554l;
            boolean z4 = this.f22553k;
            if (z && z2 && z4 && z3 && i7 != 2) {
                return;
            }
            if (this.f22557o == Integer.MIN_VALUE) {
                int i8 = i5 - i6;
                int iCeil = (int) Math.ceil(this.f22551i);
                int i9 = iCeil - i8;
                if (i7 != 1 || i9 > 0) {
                    float fAbs = this.f22555m;
                    if (fAbs == -1.0f) {
                        fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                    }
                    float f = i9;
                    int iCeil2 = (int) (i9 <= 0 ? Math.ceil(f * fAbs) : Math.ceil((1.0f - fAbs) * f));
                    int i10 = fontMetricsInt.descent;
                    int i11 = iCeil2 + i10;
                    this.f22559q = i11;
                    int i12 = i11 - iCeil;
                    this.f22558p = i12;
                    if (i7 == 0 || i9 >= 0) {
                        if (z4) {
                            i12 = fontMetricsInt.ascent;
                        }
                        this.f22557o = i12;
                        if (z3) {
                            i11 = i10;
                        }
                        this.f22560r = i11;
                        this.f22561s = fontMetricsInt.ascent - i12;
                        this.f22562t = i11 - i10;
                    } else if (i7 == 2) {
                        int i13 = fontMetricsInt.ascent;
                        this.f22557o = z4 ? Math.max(i13, i12) : Math.min(i13, i12);
                        int i14 = fontMetricsInt.descent;
                        int i15 = this.f22559q;
                        this.f22560r = z3 ? Math.min(i14, i15) : Math.max(i14, i15);
                        this.f22561s = 0;
                        this.f22562t = 0;
                    }
                } else {
                    int i16 = fontMetricsInt.ascent;
                    this.f22558p = i16;
                    int i17 = fontMetricsInt.descent;
                    this.f22559q = i17;
                    this.f22557o = i16;
                    this.f22560r = i17;
                    this.f22561s = 0;
                    this.f22562t = 0;
                }
            }
            fontMetricsInt.ascent = z ? this.f22557o : this.f22558p;
            fontMetricsInt.descent = z2 ? this.f22560r : this.f22559q;
        }
    }
}
