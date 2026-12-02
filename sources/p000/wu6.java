package p000;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wu6 {

    /* JADX INFO: renamed from: a */
    public final TextPaint f39315a;

    /* JADX INFO: renamed from: b */
    public final TextDirectionHeuristic f39316b;

    /* JADX INFO: renamed from: c */
    public final int f39317c;

    /* JADX INFO: renamed from: d */
    public final int f39318d;

    public wu6(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
        }
        this.f39315a = textPaint;
        this.f39316b = textDirectionHeuristic;
        this.f39317c = i;
        this.f39318d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wu6)) {
            return false;
        }
        wu6 wu6Var = (wu6) obj;
        int i = wu6Var.f39317c;
        TextPaint textPaint = wu6Var.f39315a;
        if (this.f39317c != i || this.f39318d != wu6Var.f39318d) {
            return false;
        }
        TextPaint textPaint2 = this.f39315a;
        if (textPaint2.getTextSize() != textPaint.getTextSize() || textPaint2.getTextScaleX() != textPaint.getTextScaleX() || textPaint2.getTextSkewX() != textPaint.getTextSkewX() || textPaint2.getLetterSpacing() != textPaint.getLetterSpacing() || !TextUtils.equals(textPaint2.getFontFeatureSettings(), textPaint.getFontFeatureSettings()) || textPaint2.getFlags() != textPaint.getFlags() || !textPaint2.getTextLocales().equals(textPaint.getTextLocales())) {
            return false;
        }
        if (textPaint2.getTypeface() == null) {
            if (textPaint.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint2.getTypeface().equals(textPaint.getTypeface())) {
            return false;
        }
        return this.f39316b == wu6Var.f39316b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f39315a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f39316b, Integer.valueOf(this.f39317c), Integer.valueOf(this.f39318d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f39315a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.f39316b);
        sb.append(", breakStrategy=" + this.f39317c);
        sb.append(", hyphenationFrequency=" + this.f39318d);
        sb.append("}");
        return sb.toString();
    }

    public wu6(PrecomputedText.Params params) {
        this.f39315a = params.getTextPaint();
        this.f39316b = params.getTextDirection();
        this.f39317c = params.getBreakStrategy();
        this.f39318d = params.getHyphenationFrequency();
    }
}
