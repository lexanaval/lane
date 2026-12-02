package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ai5 {

    /* JADX INFO: renamed from: a */
    public final jj5 f856a;

    /* JADX INFO: renamed from: b */
    public final boolean f857b;

    /* JADX INFO: renamed from: c */
    public final boolean f858c;

    /* JADX INFO: renamed from: d */
    public final boolean f859d;

    public ai5(jj5 jj5Var, boolean z, boolean z2) {
        jj5Var.getClass();
        if (!jj5Var.f16330a && z) {
            fr2.m3611j(jj5Var.mo4115b().concat(" does not allow nullable values"));
            throw null;
        }
        this.f856a = jj5Var;
        this.f857b = z;
        this.f858c = z2;
        this.f859d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ai5.class != obj.getClass()) {
            return false;
        }
        ai5 ai5Var = (ai5) obj;
        return this.f857b == ai5Var.f857b && this.f858c == ai5Var.f858c && z14.m12812k(this.f856a, ai5Var.f856a);
    }

    public final int hashCode() {
        return ((((this.f856a.hashCode() * 31) + (this.f857b ? 1 : 0)) * 31) + (this.f858c ? 1 : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(fk7.m3566a(ai5.class).m8338d());
        sb.append(" Type: " + this.f856a);
        sb.append(" Nullable: " + this.f857b);
        if (this.f858c) {
            sb.append(" DefaultValue: null");
        }
        return sb.toString();
    }
}
