package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz2 extends k32 implements ip5, jj1 {

    /* JADX INFO: renamed from: y */
    public final zz2 f39465y;

    /* JADX INFO: renamed from: z */
    public th4 f39466z;

    public wz2() {
        zz2 zz2Var = new zz2(0, new C0308i8(2, this, wz2.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 18), 9);
        m5993n1(zz2Var);
        this.f39465y = zz2Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        ck7 ck7Var = new ck7();
        bz4.m1402p(this, new ee1(ck7Var, this, (byte) 13));
        th4 th4Var = (th4) ck7Var.f4584i;
        if (this.f39465y.m13184s1().m10836b()) {
            th4 th4Var2 = this.f39466z;
            if (th4Var2 != null) {
                th4Var2.m10306b();
            }
            if (th4Var != null) {
                th4Var.m10305a();
            } else {
                th4Var = null;
            }
            this.f39466z = th4Var;
        }
    }
}
