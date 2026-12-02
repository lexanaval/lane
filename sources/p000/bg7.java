package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bg7 {

    /* JADX INFO: renamed from: a */
    public final dg7 f2619a;

    /* JADX INFO: renamed from: b */
    public final String f2620b;

    /* JADX INFO: renamed from: c */
    public final boolean f2621c;

    /* JADX INFO: renamed from: d */
    public final t07 f2622d;

    public bg7(dg7 dg7Var, String str, boolean z, t07 t07Var) {
        dg7Var.getClass();
        str.getClass();
        this.f2619a = dg7Var;
        this.f2620b = str;
        this.f2621c = z;
        this.f2622d = t07Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg7)) {
            return false;
        }
        bg7 bg7Var = (bg7) obj;
        return this.f2619a == bg7Var.f2619a && z14.m12812k(this.f2620b, bg7Var.f2620b) && this.f2621c == bg7Var.f2621c && this.f2622d.equals(bg7Var.f2622d);
    }

    public final int hashCode() {
        return this.f2622d.hashCode() + wv8.m11683b(wv8.m11684c(this.f2619a.hashCode() * 31, this.f2620b, 31), 31, this.f2621c);
    }

    public final String toString() {
        return "RecommendationExclusionChange(kind=" + this.f2619a + ", id=" + this.f2620b + ", excluded=" + this.f2621c + ", owner=" + this.f2622d + ")";
    }
}
