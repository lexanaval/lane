package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gn7 {
    public static final fn7 Companion = new fn7();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f11529c = {o99.m7840K(hj4.f12910j, new gf7((byte) 24)), null};

    /* JADX INFO: renamed from: a */
    public final yd1 f11530a;

    /* JADX INFO: renamed from: b */
    public final String f11531b;

    public /* synthetic */ gn7(int i, yd1 yd1Var, String str) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, en7.f8037a.mo24e());
            throw null;
        }
        this.f11530a = yd1Var;
        if ((i & 2) == 0) {
            this.f11531b = null;
        } else {
            this.f11531b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn7)) {
            return false;
        }
        gn7 gn7Var = (gn7) obj;
        return this.f11530a == gn7Var.f11530a && z14.m12812k(this.f11531b, gn7Var.f11531b);
    }

    public final int hashCode() {
        int iHashCode = this.f11530a.hashCode() * 31;
        String str = this.f11531b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ReportCommentRequest(reason=" + this.f11530a + ", details=" + this.f11531b + ")";
    }

    public gn7(yd1 yd1Var, String str) {
        yd1Var.getClass();
        this.f11530a = yd1Var;
        this.f11531b = str;
    }
}
