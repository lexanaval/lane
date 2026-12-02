package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class us6 extends y95 {

    /* JADX INFO: renamed from: c */
    public final y95 f36083c;

    /* JADX INFO: renamed from: d */
    public final y95 f36084d;

    public us6(y95 y95Var, y95 y95Var2) {
        y95Var2.getClass();
        this.f36083c = y95Var;
        this.f36084d = y95Var2;
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: D */
    public final boolean mo9414D(int i) {
        return this.f36083c.mo9414D(i) || this.f36084d.mo9414D(i);
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: Q */
    public final y95 mo9415Q() {
        y95 y95VarMo9415Q = this.f36083c.mo9415Q();
        ss6 ss6Var = ss6.f32812e;
        if (!z14.m12812k(y95VarMo9415Q, ss6Var)) {
            y95 y95VarMo9415Q2 = this.f36084d.mo9415Q();
            ss6 ss6Var2 = ss6.f32811d;
            if (z14.m12812k(y95VarMo9415Q, ss6Var2)) {
                return y95VarMo9415Q2;
            }
            if (!z14.m12812k(y95VarMo9415Q2, ss6Var)) {
                return (z14.m12812k(y95VarMo9415Q2, ss6Var2) || y95VarMo9415Q.mo9416y(y95VarMo9415Q2)) ? y95VarMo9415Q : new us6(y95VarMo9415Q, y95VarMo9415Q2);
            }
        }
        return ss6Var;
    }

    public final String toString() {
        return this.f36083c + " or " + this.f36084d;
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: y */
    public final boolean mo9416y(y95 y95Var) {
        y95Var.getClass();
        if (this == y95Var) {
            return true;
        }
        if (!(y95Var instanceof us6)) {
            return false;
        }
        us6 us6Var = (us6) y95Var;
        return this.f36083c.mo9416y(us6Var.f36083c) && this.f36084d.mo9416y(us6Var.f36084d);
    }
}
