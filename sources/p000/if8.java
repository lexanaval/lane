package p000;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class if8 extends SpannableStringBuilder {

    /* JADX INFO: renamed from: i */
    public final Class f14502i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f14503j;

    public if8(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f14503j = new ArrayList();
        bv4.m1343k(cls, "watcherClass cannot be null");
        this.f14502i = cls;
    }

    /* JADX INFO: renamed from: a */
    public final void m5051a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14503j;
            if (i >= arrayList.size()) {
                return;
            }
            ((hf8) arrayList.get(i)).f12730j.incrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m5052b() {
        m5055e();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14503j;
            if (i >= arrayList.size()) {
                return;
            }
            ((hf8) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final hf8 m5053c(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14503j;
            if (i >= arrayList.size()) {
                return null;
            }
            hf8 hf8Var = (hf8) arrayList.get(i);
            if (hf8Var.f12729i == obj) {
                return hf8Var;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5054d(Object obj) {
        if (obj != null) {
            return this.f14502i == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m5055e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14503j;
            if (i >= arrayList.size()) {
                return;
            }
            ((hf8) arrayList.get(i)).f12730j.decrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        hf8 hf8VarM5053c;
        if (m5054d(obj) && (hf8VarM5053c = m5053c(obj)) != null) {
            obj = hf8VarM5053c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        hf8 hf8VarM5053c;
        if (m5054d(obj) && (hf8VarM5053c = m5053c(obj)) != null) {
            obj = hf8VarM5053c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        hf8 hf8VarM5053c;
        if (m5054d(obj) && (hf8VarM5053c = m5053c(obj)) != null) {
            obj = hf8VarM5053c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.f14502i != cls) {
            return super.getSpans(i, i2, cls);
        }
        hf8[] hf8VarArr = (hf8[]) super.getSpans(i, i2, hf8.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, hf8VarArr.length);
        for (int i3 = 0; i3 < hf8VarArr.length; i3++) {
            objArr[i3] = hf8VarArr[i3].f12729i;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.f14502i == cls) {
            cls = hf8.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        hf8 hf8VarM5053c;
        if (m5054d(obj)) {
            hf8VarM5053c = m5053c(obj);
            if (hf8VarM5053c != null) {
                obj = hf8VarM5053c;
            }
        } else {
            hf8VarM5053c = null;
        }
        super.removeSpan(obj);
        if (hf8VarM5053c != null) {
            this.f14503j.remove(hf8VarM5053c);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        m5051a();
        super.replace(i, i2, charSequence);
        m5055e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (m5054d(obj)) {
            hf8 hf8Var = new hf8(obj);
            this.f14503j.add(hf8Var);
            obj = hf8Var;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new if8(this.f14502i, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        m5051a();
        super.replace(i, i2, charSequence, i3, i4);
        m5055e();
        return this;
    }

    public if8(Class cls, if8 if8Var, int i, int i2) {
        super(if8Var, i, i2);
        this.f14503j = new ArrayList();
        bv4.m1343k(cls, "watcherClass cannot be null");
        this.f14502i = cls;
    }
}
