package p000;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class he4 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f12609a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f12610b;

    /* JADX INFO: renamed from: c */
    public final byte f12611c;

    /* JADX INFO: renamed from: d */
    public float f12612d = Float.NaN;

    /* JADX INFO: renamed from: e */
    public float f12613e = Float.NaN;

    /* JADX INFO: renamed from: f */
    public BoringLayout.Metrics f12614f;

    /* JADX INFO: renamed from: g */
    public boolean f12615g;

    /* JADX INFO: renamed from: h */
    public CharSequence f12616h;

    /* JADX WARN: Multi-variable type inference failed */
    public he4(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f12609a = charSequence;
        this.f12610b = textPaint;
        this.f12611c = i;
    }

    /* JADX INFO: renamed from: a */
    public final BoringLayout.Metrics m4481a() {
        BoringLayout.Metrics metricsIsBoring;
        if (!this.f12615g) {
            TextDirectionHeuristic textDirectionHeuristicM11151b = vw8.m11151b(this.f12611c);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f12609a;
            TextPaint textPaint = this.f12610b;
            if (i >= 33) {
                metricsIsBoring = BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristicM11151b, true, null);
            } else {
                metricsIsBoring = !textDirectionHeuristicM11151b.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            }
            this.f12614f = metricsIsBoring;
            this.f12615g = true;
        }
        return this.f12614f;
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m4482b() {
        CharSequence charSequence = this.f12616h;
        if (charSequence != null) {
            charSequence.getClass();
            return charSequence;
        }
        CharSequence charSequence2 = this.f12609a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (gp4.m4247p(spanned, CharacterStyle.class)) {
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class);
                if (characterStyleArr != null && characterStyleArr.length != 0) {
                    SpannableString spannableString = null;
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence2);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        charSequence2 = spannableString;
                    }
                }
            }
        }
        this.f12616h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX INFO: renamed from: c */
    public final float m4483c() {
        if (!Float.isNaN(this.f12612d)) {
            return this.f12612d;
        }
        BoringLayout.Metrics metricsM4481a = m4481a();
        float fCeil = metricsM4481a != null ? metricsM4481a.width : -1;
        TextPaint textPaint = this.f12610b;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(m4482b(), 0, m4482b().length(), textPaint));
        }
        if (fCeil != 0.0f) {
            CharSequence charSequence = this.f12609a;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (gp4.m4247p(spanned, xj4.class) || gp4.m4247p(spanned, wj4.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f12612d = fCeil;
        return fCeil;
    }
}
