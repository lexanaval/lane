package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j72 {

    /* JADX INFO: renamed from: a */
    public final String f15802a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f15803b;

    /* JADX INFO: renamed from: c */
    public final String f15804c;

    /* JADX INFO: renamed from: d */
    public final long f15805d;

    public j72(String str, ArrayList arrayList, String str2, long j) {
        str.getClass();
        this.f15802a = str;
        this.f15803b = arrayList;
        this.f15804c = str2;
        this.f15805d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j72)) {
            return false;
        }
        j72 j72Var = (j72) obj;
        return z14.m12812k(this.f15802a, j72Var.f15802a) && this.f15803b.equals(j72Var.f15803b) && this.f15804c.equals(j72Var.f15804c) && this.f15805d == j72Var.f15805d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15805d) + wv8.m11684c((this.f15803b.hashCode() + (this.f15802a.hashCode() * 31)) * 31, this.f15804c, 31);
    }

    public final String toString() {
        return "PreparedUpload(batchId=" + this.f15802a + ", events=" + this.f15803b + ", appVersion=" + this.f15804c + ", epoch=" + this.f15805d + ")";
    }
}
