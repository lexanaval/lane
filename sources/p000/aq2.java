package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq2 extends ps6 {

    /* JADX INFO: renamed from: m */
    public final k48 f1471m;

    /* JADX INFO: renamed from: n */
    public final rp8 f1472n;

    public aq2(int i, String str) {
        super(str, null, i);
        this.f1471m = k48.f17304d;
        this.f1472n = new rp8(new ru0(i, str, this));
    }

    @Override // p000.ps6, p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return this.f1471m;
    }

    @Override // p000.ps6
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g48)) {
            return false;
        }
        g48 g48Var = (g48) obj;
        return g48Var.mo536e() == k48.f17304d && this.f27776a.equals(g48Var.mo3220a()) && z14.m12812k(iz1.m5365l(this), iz1.m5365l(g48Var));
    }

    @Override // p000.ps6
    public final int hashCode() {
        int iHashCode = this.f27776a.hashCode();
        C0002a1 c0002a1 = new C0002a1(this);
        int iHashCode2 = 1;
        while (c0002a1.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) c0002a1.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p000.ps6, p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        return ((g48[]) this.f1472n.getValue())[i];
    }

    @Override // p000.ps6
    public final String toString() {
        return xb1.m12066q0(new jx3(this, (byte) 2), ", ", this.f27776a.concat("("), ")", null, 56);
    }
}
