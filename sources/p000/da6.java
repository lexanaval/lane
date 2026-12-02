package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class da6 {
    public static final ca6 Companion = new ca6();

    /* JADX INFO: renamed from: h */
    public static final kf4[] f5772h;

    /* JADX INFO: renamed from: a */
    public final j39 f5773a;

    /* JADX INFO: renamed from: b */
    public final String f5774b;

    /* JADX INFO: renamed from: c */
    public final C0563p5 f5775c;

    /* JADX INFO: renamed from: d */
    public final String f5776d;

    /* JADX INFO: renamed from: e */
    public final s96 f5777e;

    /* JADX INFO: renamed from: f */
    public final String f5778f;

    /* JADX INFO: renamed from: g */
    public final Integer f5779g;

    static {
        C0526o5 c0526o5 = C0563p5.Companion;
        i39 i39Var = j39.Companion;
        f5772h = new kf4[]{null, null, null, null, o99.m7840K(hj4.f12910j, new v96((byte) 4)), null, null};
    }

    public /* synthetic */ da6(int i, j39 j39Var, String str, C0563p5 c0563p5, String str2, s96 s96Var, String str3, Integer num) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, ba6.f2387a.mo24e());
            throw null;
        }
        this.f5773a = j39Var;
        this.f5774b = str;
        this.f5775c = c0563p5;
        this.f5776d = str2;
        if ((i & 16) == 0) {
            this.f5777e = null;
        } else {
            this.f5777e = s96Var;
        }
        if ((i & 32) == 0) {
            this.f5778f = null;
        } else {
            this.f5778f = str3;
        }
        if ((i & 64) == 0) {
            this.f5779g = null;
        } else {
            this.f5779g = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da6)) {
            return false;
        }
        da6 da6Var = (da6) obj;
        return z14.m12812k(this.f5773a, da6Var.f5773a) && z14.m12812k(this.f5774b, da6Var.f5774b) && z14.m12812k(this.f5775c, da6Var.f5775c) && z14.m12812k(this.f5776d, da6Var.f5776d) && z14.m12812k(this.f5777e, da6Var.f5777e) && z14.m12812k(this.f5778f, da6Var.f5778f) && z14.m12812k(this.f5779g, da6Var.f5779g);
    }

    public final int hashCode() {
        int iHashCode = this.f5773a.hashCode() * 31;
        String str = this.f5774b;
        int iHashCode2 = (this.f5775c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f5776d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        s96 s96Var = this.f5777e;
        int iHashCode4 = (iHashCode3 + (s96Var == null ? 0 : s96Var.hashCode())) * 31;
        String str3 = this.f5778f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f5779g;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PlaybackSessionItem(track=" + this.f5773a + ", refId=" + this.f5774b + ", activityContext=" + this.f5775c + ", trackingToken=" + this.f5776d + ", queueSource=" + this.f5777e + ", batchCursor=" + this.f5778f + ", trackingPosition=" + this.f5779g + ")";
    }

    public da6(j39 j39Var, String str, C0563p5 c0563p5, String str2, s96 s96Var, String str3, Integer num) {
        j39Var.getClass();
        c0563p5.getClass();
        this.f5773a = j39Var;
        this.f5774b = str;
        this.f5775c = c0563p5;
        this.f5776d = str2;
        this.f5777e = s96Var;
        this.f5778f = str3;
        this.f5779g = num;
    }
}
