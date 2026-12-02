package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mk3 implements ie4 {

    /* JADX INFO: renamed from: i */
    public final ru8 f22370i;

    /* JADX INFO: renamed from: j */
    public final int f22371j;

    /* JADX INFO: renamed from: k */
    public final m79 f22372k;

    /* JADX INFO: renamed from: l */
    public final w73 f22373l;

    public mk3(ru8 ru8Var, int i, m79 m79Var, w73 w73Var) {
        this.f22370i = ru8Var;
        this.f22371j = i;
        this.f22372k = m79Var;
        this.f22373l = w73Var;
    }

    @Override // p000.ie4
    /* JADX INFO: renamed from: e */
    public final t15 mo5043e(u15 u15Var, o15 o15Var, long j) {
        long j2;
        if (o15Var.mo29q(nl1.m7602g(j)) < nl1.m7603h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = nl1.m7596a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        l36 l36VarMo30s = o15Var.mo30s(j);
        int iMin = Math.min(l36VarMo30s.f19043i, nl1.m7603h(j2));
        return u15Var.mo7507T(iMin, l36VarMo30s.f19044j, xn2.f40641i, new o42((byte) 1, iMin, this, u15Var, l36VarMo30s));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mk3) {
            mk3 mk3Var = (mk3) obj;
            if (this.f22370i == mk3Var.f22370i && this.f22371j == mk3Var.f22371j && this.f22372k.equals(mk3Var.f22372k) && z14.m12812k(this.f22373l, mk3Var.f22373l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f22373l.hashCode() + ((this.f22372k.hashCode() + tc5.m10160c(this.f22371j, this.f22370i.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f22370i + ", cursorOffset=" + this.f22371j + ", transformedText=" + this.f22372k + ", textLayoutResultProvider=" + this.f22373l + ")";
    }
}
