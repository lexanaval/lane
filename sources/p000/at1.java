package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at1 extends z14 {

    /* JADX INFO: renamed from: p */
    public final C0833wf f1633p;

    public at1(C0833wf c0833wf) {
        this.f1633p = c0833wf;
    }

    @Override // p000.z14
    /* JADX INFO: renamed from: h */
    public final int mo582h(int i, int i2, ce4 ce4Var, l36 l36Var, int i3) {
        int iMo3179W = l36Var.mo3179W(this.f1633p.f38625a);
        if (iMo3179W == Integer.MIN_VALUE) {
            return 0;
        }
        int i4 = i3 - iMo3179W;
        return ce4Var == ce4.f4131j ? (i - i2) - i4 : i4;
    }

    @Override // p000.z14
    /* JADX INFO: renamed from: s */
    public final Integer mo583s(l36 l36Var) {
        return Integer.valueOf(l36Var.mo3179W(this.f1633p.f38625a));
    }
}
