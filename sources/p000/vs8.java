package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vs8 implements CharSequence {

    /* JADX INFO: renamed from: i */
    public final List f37525i;

    /* JADX INFO: renamed from: j */
    public final zv8 f37526j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f37527k;

    /* JADX INFO: renamed from: l */
    public final long f37528l;

    /* JADX INFO: renamed from: m */
    public final dx8 f37529m;

    /* JADX INFO: renamed from: n */
    public final ox5 f37530n;

    public vs8(CharSequence charSequence, long j, dx8 dx8Var, ox5 ox5Var, List list, List list2, zv8 zv8Var, int i) {
        dx8Var = (i & 4) != 0 ? null : dx8Var;
        ox5Var = (i & 8) != 0 ? null : ox5Var;
        list = (i & 16) != 0 ? null : list;
        zv8Var = (i & 64) != 0 ? null : zv8Var;
        this.f37525i = list;
        this.f37526j = zv8Var;
        this.f37527k = charSequence instanceof vs8 ? ((vs8) charSequence).f37527k : charSequence;
        this.f37528l = qr4.m8903f(charSequence.length(), j);
        this.f37529m = dx8Var != null ? new dx8(qr4.m8903f(charSequence.length(), dx8Var.f6870a)) : null;
        this.f37530n = ox5Var != null ? new ox5(ox5Var.f26456i, new dx8(qr4.m8903f(charSequence.length(), ((dx8) ox5Var.f26457j).f6870a))) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f37527k.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vs8.class != obj.getClass()) {
            return false;
        }
        vs8 vs8Var = (vs8) obj;
        if (dx8.m2610c(this.f37528l, vs8Var.f37528l) && z14.m12812k(this.f37529m, vs8Var.f37529m) && z14.m12812k(this.f37530n, vs8Var.f37530n) && z14.m12812k(this.f37525i, vs8Var.f37525i)) {
            return ul8.m10750N(this.f37527k, vs8Var.f37527k) && z14.m12812k(this.f37526j, vs8Var.f37526j);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f37527k.hashCode() * 31;
        int i = dx8.f6869c;
        int iM10161d = tc5.m10161d(iHashCode, 31, this.f37528l);
        dx8 dx8Var = this.f37529m;
        int iHashCode2 = (iM10161d + (dx8Var != null ? Long.hashCode(dx8Var.f6870a) : 0)) * 31;
        ox5 ox5Var = this.f37530n;
        int iHashCode3 = (iHashCode2 + (ox5Var != null ? ox5Var.hashCode() : 0)) * 31;
        List list = this.f37525i;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        zv8 zv8Var = this.f37526j;
        return iHashCode4 + (zv8Var != null ? zv8Var.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f37527k.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f37527k.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f37527k.toString();
    }
}
