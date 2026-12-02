package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aj4 {

    /* JADX INFO: renamed from: a */
    public static final ri4 f884a = new ri4(null, 0, false, 0.0f, new ng4((byte) 1), 0.0f, false, iz1.m5358e(tn2.f34412i), kf2.m6223c(), ol1.m8072b(0, 0, 0, 0, 15), 0, wn2.f38991i, 0, 0, 0, bv5.f3294i, 0, 0);

    /* JADX INFO: renamed from: a */
    public static final yi4 m322a(final int i, final int i2, int i3, k93 k93Var) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        Object[] objArr = new Object[0];
        d65 d65Var = yi4.f41911y;
        boolean zM6066d = k93Var.m6066d(i) | k93Var.m6066d(i2);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            objM6051Q = new w73() { // from class: zi4
                @Override // p000.w73
                /* JADX INFO: renamed from: b */
                public final Object mo240b() {
                    return new yi4(i, i2);
                }
            };
            k93Var.m6083l0(objM6051Q);
        }
        return (yi4) cp4.m2008O(objArr, d65Var, (w73) objM6051Q, k93Var, 0);
    }
}
