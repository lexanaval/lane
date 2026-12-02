package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wv5 {

    /* JADX INFO: renamed from: a */
    public static final pj1 f39343a = new pj1(new xs5((byte) 3));

    /* JADX INFO: renamed from: a */
    public static final ob5 m11679a(ob5 ob5Var) {
        return ob5Var.mo6714D(new xv5());
    }

    /* JADX INFO: renamed from: b */
    public static final C0098cl m11680b(k93 k93Var) {
        k93Var.m6065c0(282942128);
        C0137dl c0137dl = (C0137dl) k93Var.m6078j(f39343a);
        if (c0137dl == null) {
            k93Var.m6090p(false);
            return null;
        }
        boolean zM6070f = k93Var.m6070f(c0137dl);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            Object c0098cl = new C0098cl(c0137dl.f6305a, c0137dl.f6306b, c0137dl.f6307c, c0137dl.f6308d);
            k93Var.m6083l0(c0098cl);
            objM6051Q = c0098cl;
        }
        C0098cl c0098cl2 = (C0098cl) objM6051Q;
        k93Var.m6090p(false);
        return c0098cl2;
    }
}
