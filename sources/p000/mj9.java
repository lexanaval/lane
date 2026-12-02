package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mj9 implements ie4 {

    /* JADX INFO: renamed from: i */
    public final ru8 f22337i;

    /* JADX INFO: renamed from: j */
    public final int f22338j;

    /* JADX INFO: renamed from: k */
    public final m79 f22339k;

    /* JADX INFO: renamed from: l */
    public final w73 f22340l;

    public mj9(ru8 ru8Var, int i, m79 m79Var, w73 w73Var) {
        this.f22337i = ru8Var;
        this.f22338j = i;
        this.f22339k = m79Var;
        this.f22340l = w73Var;
    }

    @Override // p000.ie4
    /* JADX INFO: renamed from: e */
    public final t15 mo5043e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(l36VarMo30s.f19044j, nl1.m7602g(j));
        return u15Var.mo7507T(l36VarMo30s.f19043i, iMin, xn2.f40641i, new cx6(this, l36VarMo30s, iMin));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mj9) {
            mj9 mj9Var = (mj9) obj;
            if (this.f22337i == mj9Var.f22337i && this.f22338j == mj9Var.f22338j && this.f22339k.equals(mj9Var.f22339k) && z14.m12812k(this.f22340l, mj9Var.f22340l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f22340l.hashCode() + ((this.f22339k.hashCode() + tc5.m10160c(this.f22338j, this.f22337i.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f22337i + ", cursorOffset=" + this.f22338j + ", transformedText=" + this.f22339k + ", textLayoutResultProvider=" + this.f22340l + ")";
    }
}
