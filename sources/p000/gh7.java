package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gh7 {
    public static final fh7 Companion = new fh7();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f11122b = {o99.m7840K(hj4.f12910j, new gf7((byte) 10))};

    /* JADX INFO: renamed from: a */
    public final nh7 f11123a;

    public /* synthetic */ gh7(int i, nh7 nh7Var) {
        if (1 == (i & 1)) {
            this.f11123a = nh7Var;
        } else {
            s85.m9651F(i, 1, eh7.f7699a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gh7) && this.f11123a == ((gh7) obj).f11123a;
    }

    public final int hashCode() {
        return this.f11123a.hashCode();
    }

    public final String toString() {
        return "RecommendationFeedbackRequest(value=" + this.f11123a + ")";
    }

    public gh7(nh7 nh7Var) {
        nh7Var.getClass();
        this.f11123a = nh7Var;
    }
}
