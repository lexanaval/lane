package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yu4 extends k36 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f42365j;

    /* JADX INFO: renamed from: k */
    public final Object f42366k;

    public /* synthetic */ yu4(Object obj, byte b) {
        this.f42365j = b;
        this.f42366k = obj;
    }

    @Override // p000.k36
    /* JADX INFO: renamed from: a */
    public final float mo6003a(lk3 lk3Var) {
        y73 y73Var;
        int iM9067S;
        bw5 snapshotObserver;
        int iM9067S2;
        switch (this.f42365j) {
            case 0:
                m83 m83Var = lk3Var.f19986a;
                if (m83Var != null) {
                    return ((Number) m83Var.mo5o(this, Float.valueOf(Float.NaN))).floatValue();
                }
                xu4 xu4Var = (xu4) this.f42366k;
                if (xu4Var.f40908w) {
                    return Float.NaN;
                }
                ck7 ck7Var = new ck7();
                ck7Var.f4584i = xu4Var;
                while (true) {
                    C0628qx c0628qx = ((xu4) ck7Var.f4584i).f40910y;
                    float f = (c0628qx == null || (iM9067S2 = r00.m9067S((lk3[]) c0628qx.f29493b, lk3Var)) < 0) ? Float.NaN : ((float[]) c0628qx.f29494c)[iM9067S2];
                    boolean zIsNaN = Float.isNaN(f);
                    Object obj = ck7Var.f4584i;
                    if (!zIsNaN) {
                        ((xu4) obj).m12322m0(xu4Var.mo5149B0(), lk3Var);
                        return lk3Var.m6870a(f, ((xu4) ck7Var.f4584i).mo5190x0(), xu4Var.mo5190x0());
                    }
                    xu4 xu4Var2 = (xu4) obj;
                    m83 m83Var2 = xu4Var2.f40901p;
                    if (m83Var2 != null && (y73Var = xu4Var2.f40902q) != null && ((Boolean) y73Var.mo37c(lk3Var)).booleanValue()) {
                        xu4 xu4Var3 = (xu4) ck7Var.f4584i;
                        xe5 xe5Var = xu4Var3.f40904s;
                        if (xe5Var == null) {
                            long[] jArr = gx7.f11914a;
                            xe5Var = new xe5();
                            xu4Var3.f40904s = xe5Var;
                        }
                        Object objM12116g = xe5Var.m12116g(lk3Var);
                        if (objM12116g == null) {
                            objM12116g = new n36(xu4Var3.mo5151C0(), xu4Var3, lk3Var);
                            xe5Var.m12122m(lk3Var, objM12116g);
                        }
                        n36 n36Var = (n36) objM12116g;
                        n36Var.f23178i = xu4Var3.mo5151C0();
                        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = xu4Var.mo5149B0().f33853v;
                        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null && (snapshotObserver = viewTreeObserverOnGlobalLayoutListenerC0429lj.getSnapshotObserver()) != null) {
                            snapshotObserver.f3348a.m4495d(new C0053bc((Object) m83Var2, (Object) ck7Var, (Object) lk3Var, (byte) 29), xu4.f40898B, n36Var);
                        }
                        ((xu4) ck7Var.f4584i).m12322m0(xu4Var.mo5149B0(), lk3Var);
                        C0628qx c0628qx2 = ((xu4) ck7Var.f4584i).f40910y;
                        float f2 = (c0628qx2 == null || (iM9067S = r00.m9067S((lk3[]) c0628qx2.f29493b, lk3Var)) < 0) ? Float.NaN : ((float[]) c0628qx2.f29494c)[iM9067S];
                        if (!Float.isNaN(f2)) {
                            return lk3Var.m6870a(f2, ((xu4) ck7Var.f4584i).mo5190x0(), xu4Var.mo5190x0());
                        }
                    }
                    xu4 xu4VarMo5153D0 = ((xu4) ck7Var.f4584i).mo5153D0();
                    if (xu4VarMo5153D0 == null) {
                        ((xu4) ck7Var.f4584i).m12322m0(xu4Var.mo5149B0(), lk3Var);
                        return Float.NaN;
                    }
                    ck7Var.f4584i = xu4VarMo5153D0;
                }
                break;
            default:
                return super.mo6003a(lk3Var);
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        byte b = this.f42365j;
        Object obj = this.f42366k;
        switch (b) {
            case 0:
                return ((xu4) obj).mo184b();
            default:
                return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj).getDensity().mo184b();
        }
    }

    @Override // p000.k36
    /* JADX INFO: renamed from: c */
    public final ce4 mo6004c() {
        byte b = this.f42365j;
        Object obj = this.f42366k;
        switch (b) {
            case 0:
                return ((xu4) obj).getLayoutDirection();
            default:
                return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj).getLayoutDirection();
        }
    }

    @Override // p000.k36
    /* JADX INFO: renamed from: d */
    public final int mo6005d() {
        byte b = this.f42365j;
        Object obj = this.f42366k;
        switch (b) {
            case 0:
                return ((xu4) obj).mo3181Z();
            default:
                return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj).getRoot().f33829O.f40198p.f19043i;
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        byte b = this.f42365j;
        Object obj = this.f42366k;
        switch (b) {
            case 0:
                return ((xu4) obj).mo188k0();
            default:
                return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj).getDensity().mo188k0();
        }
    }
}
