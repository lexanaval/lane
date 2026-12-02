package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ya8 {

    /* JADX INFO: renamed from: a */
    public static final tf8 f41618a = x11.m11775L(0.0f, 0.0f, null, 7);

    /* JADX INFO: renamed from: a */
    public static final jg8 m12565a(long j, ev2 ev2Var, String str, k93 k93Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            ev2Var = f41618a;
        }
        ev2 ev2Var2 = ev2Var;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zM6070f = k93Var.m6070f(bc1.m1008f(j));
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            l99 l99Var = new l99(C0660rr.f31034q, new C0808vr(bc1.m1008f(j), (byte) 2));
            k93Var.m6083l0(l99Var);
            objM6051Q = l99Var;
        }
        return AbstractC0622qr.m8874c(new bc1(j), (l99) objM6051Q, ev2Var2, null, str2, k93Var, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }
}
