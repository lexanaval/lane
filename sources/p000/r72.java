package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r72 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f30072m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f30073n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f30074o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f30075p;

    /* JADX INFO: renamed from: q */
    public zo1 f30076q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f30077r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f30078s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f30079t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f30080u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r72(c82 c82Var, u62 u62Var, Long l, boolean z, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30077r = c82Var;
        this.f30078s = u62Var;
        this.f30079t = l;
        this.f30075p = z;
        this.f30080u = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30072m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((r72) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((r72) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f30072m;
        Object obj2 = this.f30080u;
        Object obj3 = this.f30079t;
        Object obj4 = this.f30078s;
        Object obj5 = this.f30077r;
        switch (b) {
            case 0:
                r72 r72Var = new r72((c82) obj5, (u62) obj4, (Long) obj3, this.f30075p, (y73) obj2, nn1Var);
                r72Var.f30074o = obj;
                return r72Var;
            default:
                r72 r72Var2 = new r72(this.f30075p, (el2) obj5, (t07) obj4, (sh2) obj3, (iy5) obj2, nn1Var);
                r72Var2.f30074o = obj;
                return r72Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0108 A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #0 {all -> 0x0112, blocks: (B:36:0x00f5, B:39:0x00fa, B:41:0x0108, B:44:0x0111, B:34:0x00e9), top: B:49:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0111 A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0112, blocks: (B:36:0x00f5, B:39:0x00fa, B:41:0x0108, B:44:0x0111, B:34:0x00e9), top: B:49:0x0086 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [xf8] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [p34] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v3, types: [xf8, zo1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p34] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ?? r2;
        String str;
        ?? M2776G;
        Object objM866C;
        CancellationException e;
        Object v62Var;
        ?? r4;
        Object objM9279s;
        Long l;
        byte b = this.f30072m;
        Object obj2 = this.f30077r;
        boolean z = this.f30075p;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f30080u;
        Object obj4 = this.f30079t;
        Object obj5 = this.f30078s;
        switch (b) {
            case 0:
                Long l2 = (Long) obj4;
                u62 u62Var = (u62) obj5;
                c82 c82Var = (c82) obj2;
                zo1 zo1Var = (zo1) this.f30074o;
                boolean z2 = this.f30073n;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        if (!c82Var.m1610j(u62Var, l2, z)) {
                            return new v62("SESSION_CHANGED");
                        }
                        str = "SESSION_CHANGED";
                        z22 z22VarM2788l = e65.m2788l(zo1Var, null, null, new q72((Object) c82Var, obj5, obj4, this.f30075p, obj3, (nn1) null, (byte) 0), 3);
                        q72 q72Var = new q72(z22VarM2788l, c82Var, (u62) obj5, (Long) obj4, this.f30075p, (nn1) null);
                        c82Var = c82Var;
                        M2776G = e65.m2776G(zo1Var, null, null, q72Var, 3);
                        try {
                            this.f30074o = null;
                            this.f30076q = M2776G;
                            this.f30073n = true;
                            objM866C = z22VarM2788l.m866C(this);
                            M2776G = M2776G;
                            if (objM866C == ap1Var) {
                                return ap1Var;
                            }
                        } catch (CancellationException e2) {
                            e = e2;
                            qo1 qo1Var = this.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!c82Var.m1610j(u62Var, l2, z)) {
                                throw e;
                            }
                            v62Var = new v62(str);
                            r4 = M2776G;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r2 = (xf8) this.f30076q;
                        try {
                            yy4.m12769w(obj);
                            objM866C = obj;
                            M2776G = r2;
                            str = "SESSION_CHANGED";
                        } catch (CancellationException e3) {
                            e = e3;
                            M2776G = r2;
                            str = "SESSION_CHANGED";
                            qo1 qo1Var2 = this.f27540j;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (!c82Var.m1610j(u62Var, l2, z)) {
                                throw e;
                            }
                            v62Var = new v62(str);
                            r4 = M2776G;
                        } catch (Throwable th) {
                            th = th;
                            r2.mo895i(null);
                            throw th;
                        }
                    }
                    v62Var = (x62) objM866C;
                    r4 = M2776G;
                    r4.mo895i(null);
                    return v62Var;
                } catch (Throwable th2) {
                    th = th2;
                    r2 = "call to 'resume' before 'invoke' with coroutine";
                }
                break;
            default:
                iy5 iy5Var = (iy5) obj3;
                x47 x47Var = (x47) this.f30074o;
                boolean z3 = this.f30073n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (iy5Var.m5328h() >= 0) {
                        l = new Long(iy5Var.m5328h());
                    } else if (z) {
                        l = new Long(0L);
                    } else {
                        this.f30074o = null;
                        this.f30076q = x47Var;
                        this.f30073n = true;
                        objM9279s = ((el2) obj2).f7918e.m9279s(new s58(((t07) obj5).f33186c, (sh2) obj4), this);
                        if (objM9279s == ap1Var) {
                            return ap1Var;
                        }
                    }
                    x47Var.setValue(l);
                    return dc9.f5870a;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x47Var = (x47) this.f30076q;
                yy4.m12769w(obj);
                objM9279s = obj;
                l = (Long) objM9279s;
                x47Var.setValue(l);
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r72(boolean z, el2 el2Var, t07 t07Var, sh2 sh2Var, iy5 iy5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30075p = z;
        this.f30077r = el2Var;
        this.f30078s = t07Var;
        this.f30079t = sh2Var;
        this.f30080u = iy5Var;
    }
}
