package p000;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qw8 {

    /* JADX INFO: renamed from: a */
    public final TextPaint f29473a;

    /* JADX INFO: renamed from: b */
    public final TextUtils.TruncateAt f29474b;

    /* JADX INFO: renamed from: c */
    public final boolean f29475c;

    /* JADX INFO: renamed from: d */
    public final boolean f29476d;

    /* JADX INFO: renamed from: e */
    public C0888xx f29477e;

    /* JADX INFO: renamed from: f */
    public final Layout f29478f;

    /* JADX INFO: renamed from: g */
    public final int f29479g;

    /* JADX INFO: renamed from: h */
    public final int f29480h;

    /* JADX INFO: renamed from: i */
    public final int f29481i;

    /* JADX INFO: renamed from: j */
    public final float f29482j;

    /* JADX INFO: renamed from: k */
    public final float f29483k;

    /* JADX INFO: renamed from: l */
    public final Paint.FontMetricsInt f29484l;

    /* JADX INFO: renamed from: m */
    public final int f29485m;

    /* JADX INFO: renamed from: n */
    public final mo4[] f29486n;

    /* JADX INFO: renamed from: o */
    public final Rect f29487o = new Rect();

    /* JADX INFO: renamed from: p */
    public dc1 f29488p;

    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:117:0x0219  */
    /* JADX WARN: Code duplicated, block: B:119:0x021e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0220  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0 A[PHI: r14
  0x01b0: PHI (r14v7 int) = (r14v6 int), (r14v9 int) binds: [B:94:0x01ac, B:88:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r6v25 */
    public qw8(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, he4 he4Var) throws Throwable {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutM8905h;
        boolean z2;
        mo4[] mo4VarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        long jM11150a;
        int i14;
        long j;
        char c;
        Throwable th;
        int i15;
        long jM11150a2;
        int i16;
        int i17;
        long jM11150a3;
        ?? IsFallbackLineSpacingEnabled;
        int i18;
        ?? r6;
        boolean z3;
        ?? r15;
        int i19;
        this.f29473a = textPaint;
        this.f29474b = truncateAt;
        this.f29475c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM11151b = vw8.m11151b(i2);
        Layout.Alignment alignment = jr8.f16712a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : jr8.f16713b : jr8.f16712a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, lv0.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsM4481a = he4Var.m4481a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsM4481a == null || he4Var.m4483c() > f || z4) {
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicM11151b;
                layoutM8905h = qr4.m8905h(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    ty3.m10581a("negative width");
                    ty3.m10581a("negative ellipsized width");
                }
                layoutM8905h = Build.VERSION.SDK_INT >= 33 ? AbstractC0672s2.m9534c(charSequence, textPaint, iCeil, alignment2, metricsM4481a, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsM4481a, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicM11151b;
                z2 = true;
            }
            this.f29478f = layoutM8905h;
            Trace.endSection();
            int iMin = Math.min(layoutM8905h.getLineCount(), i9);
            this.f29479g = iMin;
            int i20 = iMin - 1;
            this.f29476d = iMin >= i9 && (layoutM8905h.getEllipsisCount(i20) > 0 || layoutM8905h.getLineEnd(i20) != charSequence.length());
            if (layoutM8905h.getText() instanceof Spanned) {
                CharSequence text = layoutM8905h.getText();
                text.getClass();
                if (gp4.m4247p((Spanned) text, mo4.class) || layoutM8905h.getText().length() <= 0) {
                    CharSequence text2 = layoutM8905h.getText();
                    text2.getClass();
                    i10 = 0;
                    mo4VarArr = (mo4[]) ((Spanned) text2).getSpans(0, layoutM8905h.getText().length(), mo4.class);
                } else {
                    mo4VarArr = null;
                    i10 = 0;
                }
            } else {
                mo4VarArr = null;
                i10 = 0;
            }
            this.f29486n = mo4VarArr;
            if (mo4VarArr == null) {
                i11 = 2;
                i12 = i10;
            } else {
                mo4 mo4Var = mo4VarArr.length == 0 ? null : mo4VarArr[i10];
                if (mo4Var != null) {
                    if (mo4Var.f22553k) {
                        i11 = 2;
                        i19 = mo4Var.f22556n == 2 ? 1 : i19;
                        i12 = i19;
                    } else {
                        i11 = 2;
                    }
                    i19 = i10;
                    i12 = i19;
                } else {
                    i11 = 2;
                    i12 = i10;
                }
            }
            if (mo4VarArr == null) {
                i13 = i10;
            } else {
                mo4 mo4Var2 = mo4VarArr.length == 0 ? null : mo4VarArr[i10];
                if (mo4Var2 != null && mo4Var2.f22554l && mo4Var2.f22556n == i11) {
                    i13 = 1;
                } else {
                    i13 = i10;
                }
            }
            if (i12 == 0 || i13 == 0) {
                jM11150a = vw8.f37744b;
                if (z) {
                    i14 = 33;
                } else {
                    if (z2) {
                        BoringLayout boringLayout = (BoringLayout) layoutM8905h;
                        i14 = 33;
                        if (Build.VERSION.SDK_INT >= 33) {
                            IsFallbackLineSpacingEnabled = boringLayout.isFallbackLineSpacingEnabled();
                        } else {
                            IsFallbackLineSpacingEnabled = i10;
                        }
                    } else {
                        i14 = 33;
                        StaticLayout staticLayout = (StaticLayout) layoutM8905h;
                        int i21 = Build.VERSION.SDK_INT;
                        if (i21 >= 33) {
                            IsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                        } else if (i21 >= 28) {
                            IsFallbackLineSpacingEnabled = 1;
                        } else {
                            IsFallbackLineSpacingEnabled = i10;
                        }
                    }
                    if (IsFallbackLineSpacingEnabled == 0) {
                        TextPaint paint = layoutM8905h.getPaint();
                        CharSequence text3 = layoutM8905h.getText();
                        th = null;
                        c = ' ';
                        Rect rectM3744c0 = fy4.m3744c0(paint, text3, layoutM8905h.getLineStart(i10), layoutM8905h.getLineEnd(i10));
                        int lineAscent = layoutM8905h.getLineAscent(i10);
                        j = 4294967295L;
                        int i22 = rectM3744c0.top;
                        int topPadding = i22 < lineAscent ? lineAscent - i22 : layoutM8905h.getTopPadding();
                        i15 = 1;
                        rectM3744c0 = iMin != 1 ? fy4.m3744c0(paint, text3, layoutM8905h.getLineStart(i20), layoutM8905h.getLineEnd(i20)) : rectM3744c0;
                        int lineDescent = layoutM8905h.getLineDescent(i20);
                        int i23 = rectM3744c0.bottom;
                        int bottomPadding = i23 > lineDescent ? i23 - lineDescent : layoutM8905h.getBottomPadding();
                        jM11150a2 = (topPadding == 0 && bottomPadding == 0) ? jM11150a2 : vw8.m11150a(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (jM11150a2 >> c);
                        }
                        if (i13 != 0) {
                            i17 = i10;
                        } else {
                            i17 = (int) (jM11150a2 & j);
                        }
                        jM11150a3 = vw8.m11150a(i16, i17);
                    }
                    jM11150a2 = jM11150a;
                    if (i12 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (jM11150a2 >> c);
                    }
                    if (i13 != 0) {
                        i17 = i10;
                    } else {
                        i17 = (int) (jM11150a2 & j);
                    }
                    jM11150a3 = vw8.m11150a(i16, i17);
                }
                th = null;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                jM11150a2 = jM11150a;
                if (i12 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (jM11150a2 >> c);
                }
                if (i13 != 0) {
                    i17 = i10;
                } else {
                    i17 = (int) (jM11150a2 & j);
                }
                jM11150a3 = vw8.m11150a(i16, i17);
            } else {
                jM11150a3 = vw8.f37744b;
                jM11150a = jM11150a3;
                th = null;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                i14 = 33;
            }
            if (mo4VarArr != null) {
                int length2 = mo4VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i24 = iMax2; i24 < length2; i24++) {
                    mo4 mo4Var3 = mo4VarArr[i24];
                    int i25 = mo4Var3.f22561s;
                    iMax = i25 < 0 ? Math.max(iMax, Math.abs(i25)) : iMax;
                    int i26 = mo4Var3.f22562t;
                    if (i26 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i26));
                    }
                }
                jM11150a = (iMax == 0 && iMax2 == 0) ? vw8.f37744b : vw8.m11150a(iMax, iMax2);
            }
            this.f29480h = Math.max((int) (jM11150a3 >> c), (int) (jM11150a >> c));
            this.f29481i = Math.max((int) (jM11150a3 & j), (int) (jM11150a & j));
            TextPaint textPaint2 = this.f29473a;
            mo4[] mo4VarArr2 = this.f29486n;
            int i27 = this.f29479g - i15;
            Layout layout = this.f29478f;
            if (layout.getLineStart(i27) != layout.getLineEnd(i27) || mo4VarArr2 == null || mo4VarArr2.length == 0) {
                i18 = i10;
                r6 = th;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (mo4VarArr2.length == 0) {
                    px7.m8571h("Array is empty.");
                    throw th;
                }
                mo4 mo4Var4 = mo4VarArr2[i10];
                int length3 = spannableString.length();
                if (i27 == 0 || !(z3 = mo4Var4.f22554l)) {
                    boolean z5 = mo4Var4.f22554l;
                    z3 = z5 ? 1 : 0;
                    r15 = z5;
                } else {
                    r15 = i10;
                }
                spannableString.setSpan(new mo4(mo4Var4.f22551i, length3, r15, z3, mo4Var4.f22555m, mo4Var4.f22556n), i10, spannableString.length(), i14);
                i18 = i10;
                StaticLayout staticLayoutM8905h = qr4.m8905h(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, ae4.f627a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f29475c, 0, 0, 0, 0);
                Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutM8905h.getLineAscent(i18);
                fontMetricsInt.descent = staticLayoutM8905h.getLineDescent(i18);
                fontMetricsInt.top = staticLayoutM8905h.getLineTop(i18);
                fontMetricsInt.bottom = staticLayoutM8905h.getLineBottom(i18);
                r6 = fontMetricsInt;
            }
            this.f29485m = r6 != 0 ? ((Paint.FontMetricsInt) r6).bottom - ((int) m9003h(i20)) : i18;
            this.f29484l = r6;
            Layout layout2 = this.f29478f;
            this.f29482j = zl5.m13043v(layout2, i20, layout2.getPaint());
            Layout layout3 = this.f29478f;
            this.f29483k = zl5.m13044w(layout3, i20, layout3.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m8996a() {
        boolean z = this.f29476d;
        Layout layout = this.f29478f;
        return (z ? layout.getLineBottom(this.f29479g - 1) : layout.getHeight()) + this.f29480h + this.f29481i + this.f29485m;
    }

    /* JADX INFO: renamed from: b */
    public final float m8997b(int i) {
        if (i == this.f29479g - 1) {
            return this.f29482j + this.f29483k;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final dc1 m8998c() {
        dc1 dc1Var = this.f29488p;
        if (dc1Var != null) {
            return dc1Var;
        }
        dc1 dc1Var2 = new dc1();
        dc1Var2.f5823i = this.f29478f;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iM7651m0 = nl8.m7651m0(((Layout) dc1Var2.f5823i).getText(), '\n', length, 4);
            length = iM7651m0 < 0 ? ((Layout) dc1Var2.f5823i).getText().length() : iM7651m0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) dc1Var2.f5823i).getText().length());
        dc1Var2.f5827m = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        dc1Var2.f5824j = arrayList2;
        dc1Var2.f5825k = new boolean[((ArrayList) dc1Var2.f5827m).size()];
        ((ArrayList) dc1Var2.f5827m).size();
        this.f29488p = dc1Var2;
        return dc1Var2;
    }

    /* JADX INFO: renamed from: d */
    public final float m8999d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f29480h + ((i != this.f29479g + (-1) || (fontMetricsInt = this.f29484l) == null) ? this.f29478f.getLineBaseline(i) : m9004i(i) - fontMetricsInt.ascent);
    }

    /* JADX INFO: renamed from: e */
    public final float m9000e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.f29479g;
        int i3 = i2 - 1;
        Layout layout = this.f29478f;
        if (i != i3 || (fontMetricsInt = this.f29484l) == null) {
            return this.f29480h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.f29481i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    /* JADX INFO: renamed from: f */
    public final int m9001f(int i) {
        ThreadLocal threadLocal = vw8.f37743a;
        Layout layout = this.f29478f;
        return (layout.getEllipsisCount(i) <= 0 || this.f29474b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    /* JADX INFO: renamed from: g */
    public final int m9002g(int i) {
        int i2 = this.f29479g;
        if (i2 <= 0) {
            return 0;
        }
        int lineForOffset = this.f29478f.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    /* JADX INFO: renamed from: h */
    public final float m9003h(int i) {
        return m9000e(i) - m9004i(i);
    }

    /* JADX INFO: renamed from: i */
    public final float m9004i(int i) {
        return this.f29478f.getLineTop(i) + (i == 0 ? 0 : this.f29480h);
    }

    /* JADX INFO: renamed from: j */
    public final float m9005j(int i, boolean z) {
        return m8997b(m9002g(i)) + m8998c().m2320q(i, true, z);
    }

    /* JADX INFO: renamed from: k */
    public final float m9006k(int i, boolean z) {
        return m8997b(m9002g(i)) + m8998c().m2320q(i, false, z);
    }

    /* JADX INFO: renamed from: l */
    public final C0888xx m9007l() {
        C0888xx c0888xx = this.f29477e;
        if (c0888xx != null) {
            return c0888xx;
        }
        Layout layout = this.f29478f;
        C0888xx c0888xx2 = new C0888xx(layout.getText(), layout.getText().length(), this.f29473a.getTextLocale());
        this.f29477e = c0888xx2;
        return c0888xx2;
    }
}
