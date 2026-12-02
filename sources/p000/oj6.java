package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oj6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25559i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uj6 f25560j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f25561k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f25562l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f25563m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ w73 f25564n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ w73 f25565o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ y73 f25566p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ bz0 f25567q;

    public /* synthetic */ oj6(uj6 uj6Var, y73 y73Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, y73 y73Var2, bz0 bz0Var, byte b) {
        this.f25559i = b;
        this.f25560j = uj6Var;
        this.f25561k = y73Var;
        this.f25562l = w73Var;
        this.f25563m = w73Var2;
        this.f25564n = w73Var3;
        this.f25565o = w73Var4;
        this.f25566p = y73Var2;
        this.f25567q = bz0Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f25559i;
        dc9 dc9Var = dc9.f5870a;
        lb5 lb5Var = lb5.f19503i;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    C0863x8.m11953b(ob8.m7962f(lb5Var, 1.0f), null, e72.m2831y(-624192474, new oj6(this.f25560j, this.f25561k, this.f25562l, this.f25563m, this.f25564n, this.f25565o, this.f25566p, this.f25567q, (byte) 1), k93Var), k93Var, 3078, 6);
                }
                break;
            default:
                wz0 wz0Var = (wz0) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                } else {
                    uj6 uj6Var = this.f25560j;
                    ob5 ob5VarM5470z = j15.m5470z(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), ((gb2) AbstractC0622qr.m8872a(uj6Var.f35786g ? ((gb2) C0860x5.m11839H(new gb2(330.0f), new gb2(wz0Var.m11728c() * 0.82f))).f10801i : wz0Var.m11728c() * 0.68f, x11.m11780Q(250, 0, null, 6), "playlist-download-height", k93Var2, 432, 8).getValue()).f10801i));
                    w73 w73Var = this.f25565o;
                    boolean zM6070f = k93Var2.m6070f(w73Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0790v9(w73Var, (byte) 13);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    qj6.m8730d(uj6Var, this.f25561k, this.f25562l, this.f25563m, this.f25564n, w73Var, this.f25566p, e38.m2744b(ob5VarM5470z, false, (y73) objM6051Q), !this.f25567q.m1382b(), k93Var2, uj6.f35779s);
                }
                break;
        }
        return dc9Var;
    }
}
