package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aa8 implements uy5 {

    /* JADX INFO: renamed from: a */
    public final pt3 f438a;

    /* JADX INFO: renamed from: b */
    public final String f439b;

    public aa8(pt3 pt3Var, String str) {
        this.f438a = pt3Var;
        this.f439b = str;
    }

    @Override // p000.uy5
    /* JADX INFO: renamed from: a */
    public final Object mo212a(tn1 tn1Var, String str, int i) {
        if (i >= str.length()) {
            return Integer.valueOf(i);
        }
        final char cCharAt = str.charAt(i);
        pt3 pt3Var = this.f438a;
        if (cCharAt == '-') {
            pt3Var.mo5o(tn1Var, Boolean.TRUE);
            return Integer.valueOf(i + 1);
        }
        if (cCharAt != '+') {
            return new py5(i, new w73() { // from class: z98
                @Override // p000.w73
                /* JADX INFO: renamed from: b */
                public final Object mo240b() {
                    return "Expected " + this.f43052i.f439b + " but got " + cCharAt;
                }
            });
        }
        pt3Var.mo5o(tn1Var, Boolean.FALSE);
        return Integer.valueOf(i + 1);
    }

    public final String toString() {
        return this.f439b;
    }
}
