package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o36 extends ReplacementSpan {

    /* JADX INFO: renamed from: i */
    public Paint.FontMetricsInt f24792i;

    /* JADX INFO: renamed from: j */
    public int f24793j;

    /* JADX INFO: renamed from: k */
    public int f24794k;

    /* JADX INFO: renamed from: l */
    public boolean f24795l;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt m7796a() {
        Paint.FontMetricsInt fontMetricsInt = this.f24792i;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        z14.m12800N("fontMetrics");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final int m7797b() {
        if (!this.f24795l) {
            ty3.m10582b("PlaceholderSpan is not laid out yet.");
        }
        return this.f24794k;
    }

    /* JADX INFO: renamed from: c */
    public final int m7798c() {
        if (!this.f24795l) {
            ty3.m10582b("PlaceholderSpan is not laid out yet.");
        }
        return this.f24793j;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.f24795l = true;
        paint.getTextSize();
        this.f24792i = paint.getFontMetricsInt();
        if (m7796a().descent <= m7796a().ascent) {
            ty3.m10581a("Invalid fontMetrics: line height can not be negative.");
        }
        this.f24793j = (int) Math.ceil(0.0d);
        this.f24794k = (int) Math.ceil(0.0d);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m7796a().ascent;
            fontMetricsInt.descent = m7796a().descent;
            fontMetricsInt.leading = m7796a().leading;
            if (fontMetricsInt.ascent > (-m7797b())) {
                fontMetricsInt.ascent = -m7797b();
            }
            fontMetricsInt.top = Math.min(m7796a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m7796a().bottom, fontMetricsInt.descent);
        }
        return m7798c();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
