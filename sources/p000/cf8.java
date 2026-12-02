package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cf8 implements mt2 {

    /* JADX INFO: renamed from: a */
    public final jr3 f4206a;

    /* JADX INFO: renamed from: b */
    public final String f4207b;

    /* JADX INFO: renamed from: c */
    public final cv1 f4208c;

    public cf8(jr3 jr3Var, String str, cv1 cv1Var) {
        this.f4206a = jr3Var;
        this.f4207b = str;
        this.f4208c = cv1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf8)) {
            return false;
        }
        cf8 cf8Var = (cf8) obj;
        return z14.m12812k(this.f4206a, cf8Var.f4206a) && z14.m12812k(this.f4207b, cf8Var.f4207b) && this.f4208c == cf8Var.f4208c;
    }

    public final int hashCode() {
        int iHashCode = this.f4206a.hashCode() * 31;
        String str = this.f4207b;
        return this.f4208c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "SourceFetchResult(source=" + this.f4206a + ", mimeType=" + this.f4207b + ", dataSource=" + this.f4208c + ")";
    }
}
