package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ay3 implements InterfaceC0181et {

    /* JADX INFO: renamed from: a */
    public final se2 f1834a;

    /* JADX INFO: renamed from: b */
    public final an7 f1835b;

    /* JADX INFO: renamed from: c */
    public final long f1836c;

    public ay3(se2 se2Var, an7 an7Var, long j) {
        this.f1834a = se2Var;
        this.f1835b = an7Var;
        this.f1836c = j;
        if (se2Var instanceof k99) {
            k99 k99Var = (k99) se2Var;
            if (k99Var.f17516a != 0 || k99Var.f17517b != 0) {
                return;
            }
        } else if (se2Var instanceof md8) {
            if (((md8) se2Var).f22093a != 0) {
                return;
            }
        } else if (!(se2Var instanceof y74) || ((y74) se2Var).f41448a.f39872a != 0) {
            return;
        }
        fr2.m3618q("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final li9 mo704a(l99 l99Var) {
        return new h66(this.f1834a.mo704a(l99Var), this.f1835b, this.f1836c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ay3) {
            ay3 ay3Var = (ay3) obj;
            if (ay3Var.f1834a.equals(this.f1834a) && ay3Var.f1835b == this.f1835b && ay3Var.f1836c == this.f1836c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1836c) + ((this.f1835b.hashCode() + (this.f1834a.hashCode() * 31)) * 31);
    }
}
