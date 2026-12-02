package p000;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mc9 implements Spannable {

    /* JADX INFO: renamed from: i */
    public boolean f22014i = false;

    /* JADX INFO: renamed from: j */
    public Spannable f22015j;

    public mc9(Spannable spannable) {
        this.f22015j = spannable;
    }

    /* JADX INFO: renamed from: a */
    public final void m7138a() {
        Spannable spannable = this.f22015j;
        if (!this.f22014i) {
            if ((Build.VERSION.SDK_INT < 28 ? new kj7((byte) 10) : new lc9((byte) 10)).mo6319c(spannable)) {
                this.f22015j = new SpannableString(spannable);
            }
        }
        this.f22014i = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f22015j.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f22015j.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f22015j.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f22015j.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f22015j.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f22015j.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f22015j.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f22015j.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f22015j.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m7138a();
        this.f22015j.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        m7138a();
        this.f22015j.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f22015j.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f22015j.toString();
    }
}
