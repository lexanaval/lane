package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ty2 {
    /* JADX INFO: renamed from: a */
    public final void m10580a(o15 o15Var, o15 o15Var2, long j) {
        long jM9391i = rq4.m9391i(j, hf4.f12702i);
        if (o15Var != null) {
            int iMo28l = o15Var.mo28l(nl1.m7602g(jM9391i));
            new j04(j04.m5391a(iMo28l, o15Var.mo26S(iMo28l)));
        }
        if (o15Var2 != null) {
            int iMo28l2 = o15Var2.mo28l(nl1.m7602g(jM9391i));
            new j04(j04.m5391a(iMo28l2, o15Var2.mo26S(iMo28l2)));
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ty2);
    }

    public final int hashCode() {
        return ry2.f31301i.hashCode() * 961;
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + ry2.f31301i + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
