package p000;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oe7 extends AbstractC0855x0 {

    /* JADX INFO: renamed from: o */
    public final rg2 f25256o;

    /* JADX INFO: renamed from: p */
    public int f25257p;

    /* JADX INFO: renamed from: q */
    public final e00 f25258q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe7(rg2 rg2Var, char[] cArr, m44 m44Var) throws CharacterCodingException {
        super(m44Var);
        m44Var.getClass();
        this.f25256o = rg2Var;
        this.f25257p = 128;
        this.f25258q = new e00(cArr);
        m7998E(0);
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: A */
    public final int mo379A() throws CharacterCodingException {
        int iMo386z;
        char c;
        int i = this.f39487j;
        while (true) {
            iMo386z = mo386z(i);
            if (iMo386z == -1 || !((c = this.f25258q.f6964i[iMo386z]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iMo386z + 1;
        }
        this.f39487j = iMo386z;
        return iMo386z;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: B */
    public final String mo7997B(int i, int i2) {
        e00 e00Var = this.f25258q;
        return ul8.m10749M(e00Var.f6964i, i, Math.min(i2, e00Var.f6965j));
    }

    /* JADX INFO: renamed from: E */
    public final void m7998E(int i) throws CharacterCodingException {
        e00 e00Var = this.f25258q;
        char[] cArr = e00Var.f6964i;
        if (i != 0) {
            int i2 = this.f39487j;
            r00.m9111s(cArr, cArr, 0, i2, i2 + i);
        }
        int i3 = e00Var.f6965j;
        while (i != i3) {
            rg2 rg2Var = this.f25256o;
            rg2Var.getClass();
            int iM12503a = ((y81) rg2Var.f30433j).m12503a(cArr, i, i3 - i);
            if (iM12503a == -1) {
                e00Var.f6965j = Math.min(e00Var.f6964i.length, i);
                this.f25257p = -1;
                break;
            }
            i += iM12503a;
        }
        this.f39487j = 0;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: d */
    public final void mo7999d(int i, int i2) {
        ((StringBuilder) this.f39491n).append(this.f25258q.f6964i, i, i2 - i);
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: e */
    public final boolean mo380e() throws CharacterCodingException {
        mo8000p();
        int i = this.f39487j;
        while (true) {
            int iMo386z = mo386z(i);
            if (iMo386z == -1) {
                this.f39487j = iMo386z;
                return false;
            }
            char c = this.f25258q.f6964i[iMo386z];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.f39487j = iMo386z;
                return AbstractC0855x0.m11732v(c);
            }
            i = iMo386z + 1;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: g */
    public final String mo381g() throws CharacterCodingException {
        mo383j('\"');
        int i = this.f39487j;
        e00 e00Var = this.f25258q;
        int i2 = e00Var.f6965j;
        char[] cArr = e00Var.f6964i;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iMo386z = mo386z(i);
            int i4 = this.f39487j;
            if (iMo386z != -1) {
                return m11741m(e00Var, i4, iMo386z);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            AbstractC0855x0.m11731s(this, ml1.m7224l("Expected quotation mark '\"', but had '", (i4 == e00Var.f6965j || i5 < 0) ? "EOF" : String.valueOf(e00Var.f6964i[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return m11741m(e00Var, this.f39487j, i6);
            }
        }
        this.f39487j = i3 + 1;
        return ul8.m10749M(cArr, i, Math.min(i3, e00Var.f6965j));
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: h */
    public final byte mo382h() throws CharacterCodingException {
        mo8000p();
        int i = this.f39487j;
        while (true) {
            int iMo386z = mo386z(i);
            if (iMo386z == -1) {
                this.f39487j = iMo386z;
                return (byte) 10;
            }
            int i2 = iMo386z + 1;
            byte bM11858l = C0860x5.m11858l(this.f25258q.f6964i[iMo386z]);
            if (bM11858l != 3) {
                this.f39487j = i2;
                return bM11858l;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: j */
    public final void mo383j(char c) throws CharacterCodingException {
        mo8000p();
        int i = this.f39487j;
        while (true) {
            int iMo386z = mo386z(i);
            if (iMo386z == -1) {
                this.f39487j = iMo386z;
                m11734D(c);
                throw null;
            }
            int i2 = iMo386z + 1;
            char c2 = this.f25258q.f6964i[iMo386z];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.f39487j = i2;
                if (c2 == c) {
                    return;
                }
                m11734D(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: p */
    public final void mo8000p() throws CharacterCodingException {
        int i = this.f25258q.f6965j - this.f39487j;
        if (i > this.f25257p) {
            return;
        }
        m7998E(i);
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: u */
    public final CharSequence mo384u() {
        return this.f25258q;
    }

    @Override // p000.AbstractC0855x0
    /* JADX INFO: renamed from: z */
    public final int mo386z(int i) throws CharacterCodingException {
        e00 e00Var = this.f25258q;
        if (i < e00Var.f6965j) {
            return i;
        }
        this.f39487j = i;
        mo8000p();
        return (this.f39487j != 0 || e00Var.length() == 0) ? -1 : 0;
    }
}
