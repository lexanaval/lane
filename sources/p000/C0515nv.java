package p000;

/* JADX INFO: renamed from: nv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0515nv extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24421m = 1;

    /* JADX INFO: renamed from: n */
    public byte f24422n;

    /* JADX INFO: renamed from: o */
    public Object f24423o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f24424p;

    /* JADX INFO: renamed from: q */
    public Object f24425q;

    /* JADX INFO: renamed from: r */
    public Object f24426r;

    /* JADX INFO: renamed from: s */
    public Object f24427s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f24428t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0515nv(ak7 ak7Var, sw1 sw1Var, Object obj, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24426r = ak7Var;
        this.f24427s = sw1Var;
        this.f24428t = obj;
        this.f24424p = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24421m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0515nv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0515nv) mo6u((nn1) obj2, (su2) obj)).mo7w(dc9Var);
            default:
                return ((C0515nv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f24421m;
        Object obj2 = this.f24428t;
        boolean z = this.f24424p;
        switch (b) {
            case 0:
                C0515nv c0515nv = new C0515nv(z, (C0552ov) this.f24427s, (C0774uu) obj2, nn1Var);
                c0515nv.f24423o = obj;
                return c0515nv;
            case 1:
                C0515nv c0515nv2 = new C0515nv((ak7) this.f24426r, (sw1) this.f24427s, this.f24428t, this.f24424p, nn1Var);
                c0515nv2.f24423o = obj;
                return c0515nv2;
            default:
                return new C0515nv(z, (oi8) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x0112  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b0, code lost:
    
        if (r0 == r7) goto L72;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0515nv.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0515nv(boolean z, C0552ov c0552ov, C0774uu c0774uu, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24424p = z;
        this.f24427s = c0552ov;
        this.f24428t = c0774uu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0515nv(boolean z, oi8 oi8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24424p = z;
        this.f24428t = oi8Var;
    }
}
