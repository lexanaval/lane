package p000;

/* JADX INFO: renamed from: gf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0241gf implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10989i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bh1 f10990j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f10991k;

    public /* synthetic */ C0241gf(bh1 bh1Var, bh1 bh1Var2, byte b) {
        this.f10989i = b;
        this.f10990j = bh1Var;
        this.f10991k = bh1Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10989i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f10991k;
        bh1 bh1Var2 = this.f10990j;
        byte b2 = 1;
        k93 k93Var = (k93) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    float f = ((gb2) k93Var.m6078j(e14.f7017c)).f10801i;
                    if (Float.isNaN(f)) {
                        f = 0.0f;
                    }
                    AbstractC0573pf.m8412b(((gb2) nv4.m7756o(new gb2(8.0f - (f - h21.f12066d)), new gb2(0.0f), new gb2(8.0f))).f10801i, e72.m2831y(-459506658, new C0241gf(bh1Var2, bh1Var, b2), k93Var), k93Var, 390);
                }
                break;
            default:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    bh1Var2.mo5o(k93Var, 0);
                    if (bh1Var == null) {
                        k93Var.m6065c0(-1102003461);
                    } else {
                        k93Var.m6065c0(795735494);
                        bh1Var.mo5o(k93Var, 0);
                    }
                    k93Var.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
