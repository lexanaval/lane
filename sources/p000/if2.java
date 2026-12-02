package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class if2 {
    public static final hf2 Companion = new hf2();

    /* JADX INFO: renamed from: a */
    public final String f14471a;

    /* JADX INFO: renamed from: b */
    public final String f14472b;

    /* JADX INFO: renamed from: c */
    public final ng2 f14473c;

    /* JADX INFO: renamed from: d */
    public final Long f14474d;

    /* JADX INFO: renamed from: e */
    public final Long f14475e;

    public /* synthetic */ if2(int i, String str, String str2, ng2 ng2Var, Long l, Long l2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, gf2.f11005a.mo24e());
            throw null;
        }
        this.f14471a = str;
        this.f14472b = str2;
        if ((i & 4) == 0) {
            this.f14473c = null;
        } else {
            this.f14473c = ng2Var;
        }
        if ((i & 8) == 0) {
            this.f14474d = null;
        } else {
            this.f14474d = l;
        }
        if ((i & 16) == 0) {
            this.f14475e = null;
        } else {
            this.f14475e = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if2)) {
            return false;
        }
        if2 if2Var = (if2) obj;
        return z14.m12812k(this.f14471a, if2Var.f14471a) && z14.m12812k(this.f14472b, if2Var.f14472b) && z14.m12812k(this.f14473c, if2Var.f14473c) && z14.m12812k(this.f14474d, if2Var.f14474d) && z14.m12812k(this.f14475e, if2Var.f14475e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f14471a.hashCode() * 31, this.f14472b, 31);
        ng2 ng2Var = this.f14473c;
        int iHashCode = (iM11684c + (ng2Var == null ? 0 : ng2Var.hashCode())) * 31;
        Long l = this.f14474d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f14475e;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EchoArtistData(id=", this.f14471a, ", displayName=", this.f14472b, ", portrait=");
        sbM7228p.append(this.f14473c);
        sbM7228p.append(", plays=");
        sbM7228p.append(this.f14474d);
        sbM7228p.append(", listeningSeconds=");
        sbM7228p.append(this.f14475e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public if2(String str, String str2, ng2 ng2Var, Long l, Long l2) {
        str.getClass();
        str2.getClass();
        this.f14471a = str;
        this.f14472b = str2;
        this.f14473c = ng2Var;
        this.f14474d = l;
        this.f14475e = l2;
    }
}
