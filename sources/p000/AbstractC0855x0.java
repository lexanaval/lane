package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: x0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0855x0 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39486i = 1;

    /* JADX INFO: renamed from: j */
    public int f39487j;

    /* JADX INFO: renamed from: k */
    public final Object f39488k;

    /* JADX INFO: renamed from: l */
    public final Object f39489l;

    /* JADX INFO: renamed from: m */
    public Object f39490m;

    /* JADX INFO: renamed from: n */
    public Object f39491n;

    public AbstractC0855x0(m44 m44Var) {
        m44Var.getClass();
        this.f39488k = m44Var;
        this.f39489l = new y3a(m44Var);
        this.f39491n = new StringBuilder();
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m11731s(AbstractC0855x0 abstractC0855x0, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractC0855x0.f39487j;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        abstractC0855x0.m11745r(i, str, str2);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m11732v(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo379A();

    /* JADX INFO: renamed from: B */
    public String mo7997B(int i, int i2) {
        return mo384u().subSequence(i, i2).toString();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m11733C() {
        int iMo379A = mo379A();
        CharSequence charSequenceMo384u = mo384u();
        if (iMo379A >= charSequenceMo384u.length() || iMo379A == -1 || charSequenceMo384u.charAt(iMo379A) != ',') {
            return false;
        }
        this.f39487j++;
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final void m11734D(char c) {
        int i = this.f39487j;
        if (i > 0 && c == '\"') {
            try {
                this.f39487j = i - 1;
                String strM11742n = m11742n();
                this.f39487j = i;
                if (z14.m12812k(strM11742n, "null")) {
                    m11745r(this.f39487j - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f39487j = i;
                throw th;
            }
        }
        String strM11845N = C0860x5.m11845N(C0860x5.m11858l(c));
        int i2 = this.f39487j;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        m11731s(this, tc5.m10170m("Expected ", strM11845N, ", but had '", (i2 == mo384u().length() || i3 < 0) ? "EOF" : String.valueOf(mo384u().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m11735a() {
        this.f39490m = (Map.Entry) this.f39491n;
        Iterator it = (Iterator) this.f39489l;
        this.f39491n = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    /* JADX INFO: renamed from: c */
    public final int m11736c(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.f39491n).append((char) (m11746t(charSequence, i + 3) + (m11746t(charSequence, i) << 12) + (m11746t(charSequence, i + 1) << 8) + (m11746t(charSequence, i + 2) << 4)));
            return i2;
        }
        this.f39487j = i;
        mo8000p();
        if (this.f39487j + 4 < charSequence.length()) {
            return m11736c(charSequence, this.f39487j);
        }
        m11731s(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public void mo7999d(int i, int i2) {
        ((StringBuilder) this.f39491n).append(mo384u(), i, i2);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo380e();

    /* JADX INFO: renamed from: f */
    public final void m11737f(int i, String str) {
        if (mo384u().length() - i < str.length()) {
            m11731s(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (mo384u().charAt(i + i2) | ' ')) {
                m11731s(this, "Expected valid boolean literal prefix, but had '" + m11742n() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f39487j = str.length() + i;
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo381g();

    /* JADX INFO: renamed from: h */
    public abstract byte mo382h();

    public final boolean hasNext() {
        return ((Map.Entry) this.f39491n) != null;
    }

    /* JADX INFO: renamed from: i */
    public final byte m11738i(byte b) {
        byte bMo382h = mo382h();
        if (bMo382h == b) {
            return bMo382h;
        }
        String strM11845N = C0860x5.m11845N(b);
        int i = this.f39487j;
        int i2 = i > 0 ? i - 1 : i;
        m11731s(this, tc5.m10170m("Expected ", strM11845N, ", but had '", (i == mo384u().length() || i2 < 0) ? "EOF" : String.valueOf(mo384u().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo383j(char c);

    /* JADX INFO: renamed from: k */
    public final long m11739k() {
        boolean z;
        boolean z2;
        boolean z3;
        double dPow;
        int iMo386z = mo386z(mo379A());
        if (iMo386z >= mo384u().length() || iMo386z == -1) {
            m11731s(this, "EOF", 0, null, 6);
            throw null;
        }
        if (mo384u().charAt(iMo386z) == '\"') {
            iMo386z++;
            if (iMo386z == mo384u().length()) {
                m11731s(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iMo386z;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i == mo384u().length()) {
                z = z;
                z2 = z5;
                z3 = z6;
                break;
            }
            char cCharAt = mo384u().charAt(i);
            z = z;
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z5;
                if (cCharAt == '-' && z2) {
                    if (i == iMo386z) {
                        m11731s(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z2) {
                    z3 = z6;
                    if (cCharAt != '-') {
                        if (C0860x5.m11858l(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            m11731s(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i3);
                        } else {
                            j2 = (j2 * 10) - ((long) i3);
                            if (j2 > 0) {
                                m11731s(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z5 = z2;
                        z6 = z3;
                    } else {
                        if (i != iMo386z) {
                            m11731s(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z5 = z2;
                        z6 = true;
                    }
                } else {
                    if (i == iMo386z) {
                        m11731s(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = true;
                }
            } else {
                if (i == iMo386z) {
                    m11731s(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iMo386z;
        if (iMo386z == i || (z3 && iMo386z == i - 1)) {
            m11731s(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z) {
            if (!z7) {
                m11731s(this, "EOF", 0, null, 6);
                throw null;
            }
            if (mo384u().charAt(i) != '\"') {
                m11731s(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.f39487j = i;
        if (z2) {
            double d = j2;
            if (!z4) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (!z4) {
                    fr2.m3615n();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                m11731s(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                m11731s(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z3) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        m11731s(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final String m11740l() {
        String str = (String) this.f39490m;
        if (str == null) {
            return mo381g();
        }
        str.getClass();
        this.f39490m = null;
        return str;
    }

    /* JADX INFO: renamed from: m */
    public final String m11741m(CharSequence charSequence, int i, int i2) {
        String string;
        StringBuilder sb = (StringBuilder) this.f39491n;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                mo7999d(i, i2);
                int iMo386z = mo386z(i2 + 1);
                if (iMo386z == -1) {
                    m11731s(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iM11736c = iMo386z + 1;
                char cCharAt2 = mo384u().charAt(iMo386z);
                if (cCharAt2 == 'u') {
                    iM11736c = m11736c(mo384u(), iM11736c);
                } else {
                    char c = cCharAt2 < 'u' ? s81.f31772a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        m11731s(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = mo386z(iM11736c);
                if (i == -1) {
                    m11731s(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    mo7999d(i, i2);
                    i = mo386z(i2);
                    if (i == -1) {
                        m11731s(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
        if (z) {
            mo7999d(i, i2);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = mo7997B(i, i2);
        }
        this.f39487j = i2 + 1;
        return string;
    }

    /* JADX INFO: renamed from: n */
    public final String m11742n() {
        String strMo7997B;
        StringBuilder sb = (StringBuilder) this.f39491n;
        String str = (String) this.f39490m;
        if (str != null) {
            str.getClass();
            this.f39490m = null;
            return str;
        }
        int iMo379A = mo379A();
        if (iMo379A >= mo384u().length() || iMo379A == -1) {
            m11731s(this, "EOF", iMo379A, null, 4);
            throw null;
        }
        byte bM11858l = C0860x5.m11858l(mo384u().charAt(iMo379A));
        if (bM11858l == 1) {
            return m11740l();
        }
        if (bM11858l != 0) {
            m11731s(this, "Expected beginning of the string, but got " + mo384u().charAt(iMo379A), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (C0860x5.m11858l(mo384u().charAt(iMo379A)) == 0) {
            iMo379A++;
            if (iMo379A >= mo384u().length()) {
                mo7999d(this.f39487j, iMo379A);
                int iMo386z = mo386z(iMo379A);
                if (iMo386z == -1) {
                    this.f39487j = iMo379A;
                    mo7999d(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iMo379A = iMo386z;
                z = true;
            }
        }
        int i = this.f39487j;
        if (z) {
            mo7999d(i, iMo379A);
            String string2 = sb.toString();
            sb.setLength(0);
            strMo7997B = string2;
        } else {
            strMo7997B = mo7997B(i, iMo379A);
        }
        this.f39487j = iMo379A;
        return strMo7997B;
    }

    /* JADX INFO: renamed from: o */
    public final String m11743o() {
        String strM11742n = m11742n();
        if (!z14.m12812k(strM11742n, "null") || mo384u().charAt(this.f39487j - 1) == '\"') {
            return strM11742n;
        }
        m11731s(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final void m11744q() {
        if (mo382h() == 10) {
            return;
        }
        m11731s(this, "Expected EOF after parsing, but had " + mo384u().charAt(this.f39487j - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public final void m11745r(int i, String str, String str2) {
        String strM12431e = ((y3a) this.f39489l).m12431e();
        CharSequence charSequenceMo384u = mo384u();
        charSequenceMo384u.getClass();
        throw new u44(z14.m12823w(i, str, strM12431e, str2, ((m44) this.f39488k).f20842k ? z14.m12795I(charSequenceMo384u, i).toString() : null));
    }

    public final void remove() {
        fe8 fe8Var = (fe8) this.f39488k;
        if (fe8Var.m3484e().f7597d != this.f39487j) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = (Map.Entry) this.f39490m;
        if (entry == null) {
            throw new IllegalStateException();
        }
        fe8Var.remove(entry.getKey());
        this.f39490m = null;
        this.f39487j = fe8Var.m3484e().f7597d;
    }

    /* JADX INFO: renamed from: t */
    public final int m11746t(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m11731s(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public final String toString() {
        switch (this.f39486i) {
            case 0:
                return "JsonReader(source='" + ((Object) mo384u()) + "', currentPosition=" + this.f39487j + ')';
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract CharSequence mo384u();

    /* JADX INFO: renamed from: w */
    public String mo385w(String str, boolean z) {
        str.getClass();
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final byte m11747x() {
        CharSequence charSequenceMo384u = mo384u();
        int i = this.f39487j;
        while (true) {
            int iMo386z = mo386z(i);
            if (iMo386z == -1) {
                this.f39487j = iMo386z;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo384u.charAt(iMo386z);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f39487j = iMo386z;
                return C0860x5.m11858l(cCharAt);
            }
            i = iMo386z + 1;
        }
    }

    /* JADX INFO: renamed from: y */
    public final String m11748y(boolean z) {
        String strM11740l;
        byte bM11747x = m11747x();
        if (z) {
            if (bM11747x != 1 && bM11747x != 0) {
                return null;
            }
            strM11740l = m11742n();
        } else {
            if (bM11747x != 1) {
                return null;
            }
            strM11740l = m11740l();
        }
        this.f39490m = strM11740l;
        return strM11740l;
    }

    /* JADX INFO: renamed from: z */
    public abstract int mo386z(int i);

    public AbstractC0855x0(fe8 fe8Var, Iterator it) {
        this.f39488k = fe8Var;
        this.f39489l = it;
        this.f39487j = fe8Var.m3484e().f7597d;
        m11735a();
    }

    /* JADX INFO: renamed from: p */
    public void mo8000p() {
    }
}
