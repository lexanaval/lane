package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lo4 {

    /* JADX INFO: renamed from: d */
    public static final lo4 f20132d = new lo4(io4.f14935c, 17, 0);

    /* JADX INFO: renamed from: a */
    public final float f20133a;

    /* JADX INFO: renamed from: b */
    public final int f20134b;

    /* JADX INFO: renamed from: c */
    public final int f20135c;

    public lo4(float f, int i, int i2) {
        this.f20133a = f;
        this.f20134b = i;
        this.f20135c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo4)) {
            return false;
        }
        lo4 lo4Var = (lo4) obj;
        float f = lo4Var.f20133a;
        float f2 = io4.f14934b;
        return Float.compare(this.f20133a, f) == 0 && this.f20134b == lo4Var.f20134b && this.f20135c == lo4Var.f20135c;
    }

    public final int hashCode() {
        float f = io4.f14934b;
        return Integer.hashCode(this.f20135c) + tc5.m10160c(this.f20134b, Float.hashCode(this.f20133a) * 31, 31);
    }

    public final String toString() {
        String str;
        String strM5230b = io4.m5230b(this.f20133a);
        String str2 = "Invalid";
        int i = this.f20134b;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        int i2 = this.f20135c;
        if (i2 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        }
        return ov6.m8187o(ml1.m7228p("LineHeightStyle(alignment=", strM5230b, ", trim=", str, ",mode="), str2, ")");
    }
}
