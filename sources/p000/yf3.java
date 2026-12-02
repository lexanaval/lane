package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf3 {

    /* JADX INFO: renamed from: a */
    public final int f41799a;

    /* JADX INFO: renamed from: b */
    public final int f41800b;

    /* JADX INFO: renamed from: c */
    public final boolean f41801c;

    /* JADX INFO: renamed from: d */
    public final Integer f41802d;

    /* JADX INFO: renamed from: e */
    public final String f41803e;

    /* JADX INFO: renamed from: f */
    public final boolean f41804f;

    /* JADX INFO: renamed from: g */
    public final boolean f41805g;

    public yf3(int i, int i2, boolean z, Integer num, String str, boolean z2, boolean z3) {
        this.f41799a = i;
        this.f41800b = i2;
        this.f41801c = z;
        this.f41802d = num;
        this.f41803e = str;
        this.f41804f = z2;
        this.f41805g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf3)) {
            return false;
        }
        yf3 yf3Var = (yf3) obj;
        return this.f41799a == yf3Var.f41799a && this.f41800b == yf3Var.f41800b && this.f41801c == yf3Var.f41801c && z14.m12812k(this.f41802d, yf3Var.f41802d) && z14.m12812k(this.f41803e, yf3Var.f41803e) && this.f41804f == yf3Var.f41804f && this.f41805g == yf3Var.f41805g;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10160c(this.f41800b, Integer.hashCode(this.f41799a) * 31, 31), 31, this.f41801c);
        Integer num = this.f41802d;
        int iHashCode = (iM11683b + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f41803e;
        return Boolean.hashCode(this.f41805g) + wv8.m11683b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f41804f);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("HistoryPaginationViewport(index=", this.f41799a, ", offset=", this.f41800b, ", scrolling=");
        sbM10178u.append(this.f41801c);
        sbM10178u.append(", remaining=");
        sbM10178u.append(this.f41802d);
        sbM10178u.append(", cursor=");
        tc5.m10183z(sbM10178u, this.f41803e, ", canLoad=", this.f41804f, ", reset=");
        return tc5.m10174q(sbM10178u, this.f41805g, ")");
    }
}
