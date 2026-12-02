package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class nl0 {
    public static final ml0 Companion = new ml0();

    /* JADX INFO: renamed from: a */
    public final mu0 f24014a;

    /* JADX INFO: renamed from: b */
    public final mu0 f24015b;

    /* JADX INFO: renamed from: c */
    public final String f24016c;

    /* JADX INFO: renamed from: d */
    public final String f24017d;

    public /* synthetic */ nl0(int i, mu0 mu0Var, mu0 mu0Var2, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ll0.f19997a.mo24e());
            throw null;
        }
        this.f24014a = mu0Var;
        this.f24015b = mu0Var2;
        if ((i & 4) == 0) {
            this.f24016c = null;
        } else {
            this.f24016c = str;
        }
        if ((i & 8) == 0) {
            this.f24017d = null;
        } else {
            this.f24017d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nl0)) {
            return false;
        }
        nl0 nl0Var = (nl0) obj;
        return z14.m12812k(this.f24014a, nl0Var.f24014a) && z14.m12812k(this.f24015b, nl0Var.f24015b) && z14.m12812k(this.f24016c, nl0Var.f24016c) && z14.m12812k(this.f24017d, nl0Var.f24017d);
    }

    public final int hashCode() {
        int iHashCode = (this.f24015b.hashCode() + (this.f24014a.hashCode() * 31)) * 31;
        String str = this.f24016c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f24017d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeCatalogCollectionDefinition(title=");
        sb.append(this.f24014a);
        sb.append(", description=");
        sb.append(this.f24015b);
        sb.append(", previewImageUrl=");
        return ml1.m7225m(sb, this.f24016c, ", headerImageUrl=", this.f24017d, ")");
    }
}
