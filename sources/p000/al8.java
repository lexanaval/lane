package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al8 extends AbstractC0855x0 {

    /* JADX INFO: renamed from: o */
    public final String f1034o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al8(String str, m44 m44Var) {
        super(m44Var);
        str.getClass();
        this.f1034o = str;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: A */
    public final int mo379A() {
        char cCharAt;
        int i = this.f39487j;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.f1034o;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.f39487j = i;
        return i;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: e */
    public final boolean mo380e() {
        int i = this.f39487j;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.f1034o;
            if (i >= str.length()) {
                this.f39487j = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f39487j = i;
                return AbstractC0855x0.m11732v(cCharAt);
            }
            i++;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: g */
    public final String mo381g() {
        mo383j('\"');
        int i = this.f39487j;
        String str = this.f1034o;
        int iM7651m0 = nl8.m7651m0(str, '\"', i, 4);
        if (iM7651m0 == -1) {
            m11742n();
            int i2 = this.f39487j;
            AbstractC0855x0.m11731s(this, ml1.m7224l("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iM7651m0; i3++) {
            if (str.charAt(i3) == '\\') {
                return m11741m(str, this.f39487j, i3);
            }
        }
        this.f39487j = iM7651m0 + 1;
        return str.substring(i, iM7651m0);
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: h */
    public final byte mo382h() {
        String str;
        int i = this.f39487j;
        while (true) {
            str = this.f1034o;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f39487j = i2;
                return C0860x5.m11858l(cCharAt);
            }
            i = i2;
        }
        this.f39487j = str.length();
        return (byte) 10;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: j */
    public final void mo383j(char c) {
        int i = this.f39487j;
        if (i == -1) {
            m11734D(c);
            throw null;
        }
        while (true) {
            String str = this.f1034o;
            if (i >= str.length()) {
                this.f39487j = -1;
                m11734D(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f39487j = i2;
                if (cCharAt == c) {
                    return;
                }
                m11734D(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: u */
    public final CharSequence mo384u() {
        return this.f1034o;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: w */
    public final String mo385w(String str, boolean z) {
        str.getClass();
        int i = this.f39487j;
        try {
            if (mo382h() == 6 && z14.m12812k(m11748y(z), str)) {
                this.f39490m = null;
                if (mo382h() == 5) {
                    return m11748y(z);
                }
            }
            return null;
        } finally {
            this.f39487j = i;
            this.f39490m = null;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: z */
    public final int mo386z(int i) {
        if (i < this.f1034o.length()) {
            return i;
        }
        return -1;
    }
}
