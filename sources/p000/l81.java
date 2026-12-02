package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l81 implements CharSequence, Appendable {

    /* JADX INFO: renamed from: i */
    public final dp5 f19286i;

    /* JADX INFO: renamed from: j */
    public ArrayList f19287j;

    /* JADX INFO: renamed from: k */
    public char[] f19288k;

    /* JADX INFO: renamed from: l */
    public String f19289l;

    /* JADX INFO: renamed from: m */
    public boolean f19290m;

    /* JADX INFO: renamed from: n */
    public int f19291n;

    /* JADX INFO: renamed from: o */
    public int f19292o;

    public l81() {
        dp5 dp5Var = p81.f26942a;
        dp5Var.getClass();
        this.f19286i = dp5Var;
    }

    /* JADX INFO: renamed from: a */
    public final char[] m6586a(int i) {
        ArrayList arrayList = this.f19287j;
        if (arrayList != null) {
            char[] cArr = this.f19288k;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            m6590e(i);
            throw null;
        }
        char[] cArr2 = this.f19288k;
        if (cArr2 != null) {
            return cArr2;
        }
        m6590e(i);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrM6589d = m6589d();
            int length = cArrM6589d.length;
            int i4 = this.f19291n;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrM6589d[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.f19291n -= iMin;
        }
        this.f19289l = null;
        this.f19292o = (i2 - i) + this.f19292o;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m6587b(int i, int i2) {
        if (i == i2) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrM6586a = m6586a(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrM6586a[iMax]);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: c */
    public final char m6588c(int i) {
        char[] cArrM6586a = m6586a(i);
        char[] cArr = this.f19288k;
        cArr.getClass();
        return cArrM6586a[i % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "index is negative: "));
            return (char) 0;
        }
        if (i < this.f19292o) {
            return m6588c(i);
        }
        px7.m8569e(this.f19292o, tc5.m10175r(i, "index ", " is not in range [0, "));
        return (char) 0;
    }

    /* JADX INFO: renamed from: d */
    public final char[] m6589d() {
        if (this.f19291n != 0) {
            char[] cArr = this.f19288k;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.f19286i.mo2441n();
        char[] cArr3 = this.f19288k;
        this.f19288k = cArr2;
        this.f19291n = cArr2.length;
        this.f19290m = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.f19287j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f19287j = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: e */
    public final void m6590e(int i) {
        if (this.f19290m) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.f19288k;
        cArr.getClass();
        sb.append(cArr.length - this.f19291n);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.f19292o == charSequence.length()) {
                int i = this.f19292o;
                for (int i2 = 0; i2 < i; i2++) {
                    if (m6588c(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f19289l;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.f19292o;
        int iM6588c = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM6588c = (iM6588c * 31) + m6588c(i2);
        }
        return iM6588c;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f19292o;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            fr2.m3608d(i, i2, ") should be less or equal to endIndex (", "startIndex (");
            return null;
        }
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "startIndex is negative: "));
            return null;
        }
        if (i2 <= this.f19292o) {
            return new j81(this, i, i2);
        }
        px7.m8569e(this.f19292o, tc5.m10175r(i2, "endIndex (", ") is greater than length ("));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f19289l;
        if (str != null) {
            return str;
        }
        String string = m6587b(0, this.f19292o).toString();
        this.f19289l = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrM6589d = m6589d();
        char[] cArr = this.f19288k;
        cArr.getClass();
        int length = cArr.length;
        int i = this.f19291n;
        cArrM6589d[length - i] = c;
        this.f19289l = null;
        this.f19291n = i - 1;
        this.f19292o++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
