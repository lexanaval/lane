package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xw8 {

    /* JADX INFO: renamed from: a */
    public final ff8 f40996a;

    /* JADX INFO: renamed from: b */
    public final ff8 f40997b;

    /* JADX INFO: renamed from: c */
    public final ff8 f40998c;

    /* JADX INFO: renamed from: d */
    public final ff8 f40999d;

    public xw8(ff8 ff8Var, ff8 ff8Var2, ff8 ff8Var3, ff8 ff8Var4) {
        this.f40996a = ff8Var;
        this.f40997b = ff8Var2;
        this.f40998c = ff8Var3;
        this.f40999d = ff8Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xw8)) {
            return false;
        }
        xw8 xw8Var = (xw8) obj;
        return z14.m12812k(this.f40996a, xw8Var.f40996a) && z14.m12812k(this.f40997b, xw8Var.f40997b) && z14.m12812k(this.f40998c, xw8Var.f40998c) && z14.m12812k(this.f40999d, xw8Var.f40999d);
    }

    public final int hashCode() {
        ff8 ff8Var = this.f40996a;
        int iHashCode = (ff8Var != null ? ff8Var.hashCode() : 0) * 31;
        ff8 ff8Var2 = this.f40997b;
        int iHashCode2 = (iHashCode + (ff8Var2 != null ? ff8Var2.hashCode() : 0)) * 31;
        ff8 ff8Var3 = this.f40998c;
        int iHashCode3 = (iHashCode2 + (ff8Var3 != null ? ff8Var3.hashCode() : 0)) * 31;
        ff8 ff8Var4 = this.f40999d;
        return iHashCode3 + (ff8Var4 != null ? ff8Var4.hashCode() : 0);
    }
}
