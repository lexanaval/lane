package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class re3 implements g48 {

    /* JADX INFO: renamed from: a */
    public final String f30356a;

    /* JADX INFO: renamed from: b */
    public final g48 f30357b;

    /* JADX INFO: renamed from: c */
    public final g48 f30358c;

    public re3(String str, g48 g48Var, g48 g48Var2) {
        this.f30356a = str;
        this.f30357b = g48Var;
        this.f30358c = g48Var2;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f30356a;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        Integer numM10762Z = ul8.m10762Z(str);
        if (numM10762Z != null) {
            return numM10762Z.intValue();
        }
        fr2.m3618q(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return wl8.f38941f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re3)) {
            return false;
        }
        re3 re3Var = (re3) obj;
        return this.f30356a.equals(re3Var.f30356a) && this.f30357b.equals(re3Var.f30357b) && this.f30358c.equals(re3Var.f30358c);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return 2;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return String.valueOf(i);
    }

    public final int hashCode() {
        return this.f30358c.hashCode() + ((this.f30357b.hashCode() + (this.f30356a.hashCode() * 31)) * 31);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        if (i >= 0) {
            return wn2.f38991i;
        }
        fr2.m3611j(ov6.m8187o(tc5.m10175r(i, "Illegal index ", ", "), this.f30356a, " expects only non-negative indices"));
        return null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        if (i < 0) {
            fr2.m3611j(ov6.m8187o(tc5.m10175r(i, "Illegal index ", ", "), this.f30356a, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.f30357b;
        }
        if (i2 == 1) {
            return this.f30358c;
        }
        fr2.m3619r("Unreached");
        return null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        if (i >= 0) {
            return false;
        }
        fr2.m3611j(ov6.m8187o(tc5.m10175r(i, "Illegal index ", ", "), this.f30356a, " expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return this.f30356a + '(' + this.f30357b + ", " + this.f30358c + ')';
    }
}
