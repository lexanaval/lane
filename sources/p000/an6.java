package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class an6 {

    /* JADX INFO: renamed from: a */
    public final jk4 f1108a;

    /* JADX INFO: renamed from: b */
    public final jk4 f1109b;

    /* JADX INFO: renamed from: c */
    public final Long f1110c;

    /* JADX INFO: renamed from: d */
    public final boolean f1111d;

    public an6(jk4 jk4Var, jk4 jk4Var2, Long l, boolean z) {
        this.f1108a = jk4Var;
        this.f1109b = jk4Var2;
        this.f1110c = l;
        this.f1111d = z;
    }

    /* JADX INFO: renamed from: a */
    public static an6 m429a(an6 an6Var, jk4 jk4Var, jk4 jk4Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            jk4Var = an6Var.f1108a;
        }
        if ((i & 2) != 0) {
            jk4Var2 = an6Var.f1109b;
        }
        Long l = an6Var.f1110c;
        if ((i & 8) != 0) {
            z = an6Var.f1111d;
        }
        an6Var.getClass();
        jk4Var.getClass();
        jk4Var2.getClass();
        return new an6(jk4Var, jk4Var2, l, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an6)) {
            return false;
        }
        an6 an6Var = (an6) obj;
        return z14.m12812k(this.f1108a, an6Var.f1108a) && z14.m12812k(this.f1109b, an6Var.f1109b) && z14.m12812k(this.f1110c, an6Var.f1110c) && this.f1111d == an6Var.f1111d;
    }

    public final int hashCode() {
        int iHashCode = (this.f1109b.hashCode() + (this.f1108a.hashCode() * 31)) * 31;
        Long l = this.f1110c;
        return Boolean.hashCode(this.f1111d) + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "CollectionMetadata(collection=" + this.f1108a + ", storageCollection=" + this.f1109b + ", totalDurationSeconds=" + this.f1110c + ", fromCache=" + this.f1111d + ")";
    }
}
