package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zb0 {
    public static final yb0 Companion = new yb0();

    /* JADX INFO: renamed from: a */
    public final String f43103a;

    /* JADX INFO: renamed from: b */
    public final String f43104b;

    /* JADX INFO: renamed from: c */
    public final ub0 f43105c;

    public /* synthetic */ zb0(int i, String str, String str2, ub0 ub0Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, xb0.f40044a.mo24e());
            throw null;
        }
        this.f43103a = str;
        this.f43104b = str2;
        if ((i & 4) == 0) {
            this.f43105c = null;
        } else {
            this.f43105c = ub0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb0)) {
            return false;
        }
        zb0 zb0Var = (zb0) obj;
        return z14.m12812k(this.f43103a, zb0Var.f43103a) && z14.m12812k(this.f43104b, zb0Var.f43104b) && z14.m12812k(this.f43105c, zb0Var.f43105c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f43103a.hashCode() * 31, this.f43104b, 31);
        ub0 ub0Var = this.f43105c;
        return iM11684c + (ub0Var == null ? 0 : ub0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("AuthLoginRequest(idToken=", this.f43103a, ", provider=", this.f43104b, ", device=");
        sbM7228p.append(this.f43105c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public zb0(String str, String str2, ub0 ub0Var) {
        str.getClass();
        this.f43103a = str;
        this.f43104b = str2;
        this.f43105c = ub0Var;
    }
}
