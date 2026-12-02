package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh4 {

    /* JADX INFO: renamed from: a */
    public final y73 f40298a;

    /* JADX INFO: renamed from: c */
    public d92 f40300c;

    /* JADX INFO: renamed from: f */
    public int f40303f;

    /* JADX INFO: renamed from: b */
    public final j05 f40299b = new j05((byte) 9);

    /* JADX INFO: renamed from: d */
    public int f40301d = -1;

    /* JADX INFO: renamed from: e */
    public int f40302e = -1;

    public xh4(y73 y73Var) {
        this.f40298a = y73Var;
    }

    /* JADX INFO: renamed from: a */
    public final wh4 m12144a(int i, long j, boolean z, y73 y73Var) {
        d92 d92Var = this.f40300c;
        if (d92Var == null) {
            return qe2.f28682a;
        }
        sv6 sv6Var = (sv6) d92Var.f5696d;
        boolean z2 = sv6Var instanceof ViewOnAttachStateChangeListenerC0952zn;
        rv6 rv6Var = new rv6(d92Var, i, this.f40299b, y73Var);
        rv6Var.f31203d = new nl1(j);
        if (!z2) {
            sv6Var.mo9939a(rv6Var);
        } else if (z) {
            ViewOnAttachStateChangeListenerC0952zn viewOnAttachStateChangeListenerC0952zn = (ViewOnAttachStateChangeListenerC0952zn) sv6Var;
            viewOnAttachStateChangeListenerC0952zn.f43606j.add(new x37(1, rv6Var));
            if (!viewOnAttachStateChangeListenerC0952zn.f43607k) {
                viewOnAttachStateChangeListenerC0952zn.f43607k = true;
                viewOnAttachStateChangeListenerC0952zn.f43605i.post(viewOnAttachStateChangeListenerC0952zn);
            }
        } else {
            ViewOnAttachStateChangeListenerC0952zn viewOnAttachStateChangeListenerC0952zn2 = (ViewOnAttachStateChangeListenerC0952zn) sv6Var;
            viewOnAttachStateChangeListenerC0952zn2.f43606j.add(new x37(0, rv6Var));
            if (!viewOnAttachStateChangeListenerC0952zn2.f43607k) {
                viewOnAttachStateChangeListenerC0952zn2.f43607k = true;
                viewOnAttachStateChangeListenerC0952zn2.f43605i.post(viewOnAttachStateChangeListenerC0952zn2);
            }
        }
        dz0.m2653h0(i, "compose:lazy:schedule_prefetch:index");
        return rv6Var;
    }
}
