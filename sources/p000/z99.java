package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z99 extends ReplacementSpan {

    /* JADX INFO: renamed from: j */
    public final y99 f43055j;

    /* JADX INFO: renamed from: m */
    public TextPaint f43058m;

    /* JADX INFO: renamed from: i */
    public final Paint.FontMetricsInt f43054i = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: k */
    public short f43056k = -1;

    /* JADX INFO: renamed from: l */
    public float f43057l = 1.0f;

    public z99(y99 y99Var) {
        bv4.m1343k(y99Var, "rasterizer cannot be null");
        this.f43055j = y99Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f43058m;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f43058m = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.f43056k, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        vm2.m11068a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        y99 y99Var = this.f43055j;
        s58 s58Var = y99Var.f41573b;
        Typeface typeface = (Typeface) s58Var.f31638m;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) s58Var.f31636k, y99Var.f41572a << 1, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f43054i;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        y99 y99Var = this.f43055j;
        ia5 ia5VarM12554b = y99Var.m12554b();
        int iM3227a = ia5VarM12554b.m3227a(14);
        this.f43057l = fAbs / (iM3227a != 0 ? ((ByteBuffer) ia5VarM12554b.f8666l).getShort(iM3227a + ia5VarM12554b.f8663i) : (short) 0);
        ia5 ia5VarM12554b2 = y99Var.m12554b();
        int iM3227a2 = ia5VarM12554b2.m3227a(14);
        if (iM3227a2 != 0) {
            ((ByteBuffer) ia5VarM12554b2.f8666l).getShort(iM3227a2 + ia5VarM12554b2.f8663i);
        }
        ia5 ia5VarM12554b3 = y99Var.m12554b();
        int iM3227a3 = ia5VarM12554b3.m3227a(12);
        short s = (short) ((iM3227a3 != 0 ? ((ByteBuffer) ia5VarM12554b3.f8666l).getShort(iM3227a3 + ia5VarM12554b3.f8663i) : (short) 0) * this.f43057l);
        this.f43056k = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
