package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 {

    /* JADX INFO: renamed from: a */
    public final String f27755a;

    /* JADX INFO: renamed from: b */
    public final String f27756b;

    /* JADX INFO: renamed from: c */
    public final Boolean f27757c;

    /* JADX INFO: renamed from: d */
    public final fu0 f27758d;

    public ps0(String str, String str2, Boolean bool, fu0 fu0Var) {
        this.f27755a = str;
        this.f27756b = str2;
        this.f27757c = bool;
        this.f27758d = fu0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps0)) {
            return false;
        }
        ps0 ps0Var = (ps0) obj;
        return z14.m12812k(this.f27755a, ps0Var.f27755a) && z14.m12812k(this.f27756b, ps0Var.f27756b) && z14.m12812k(this.f27757c, ps0Var.f27757c) && this.f27758d == ps0Var.f27758d;
    }

    public final int hashCode() {
        int iHashCode = this.f27755a.hashCode() * 31;
        String str = this.f27756b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f27757c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        fu0 fu0Var = this.f27758d;
        return iHashCode3 + (fu0Var != null ? fu0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CatalogCursorKey(kind=", this.f27755a, ", collectionId=", this.f27756b, ", standalone=");
        sbM7228p.append(this.f27757c);
        sbM7228p.append(", signal=");
        sbM7228p.append(this.f27758d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public /* synthetic */ ps0(int i, String str, String str2) {
        this(str, (i & 2) != 0 ? null : str2, null, null);
    }
}
