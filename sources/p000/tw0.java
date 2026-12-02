package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tw0 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public mg8 f34754k;

    /* JADX INFO: renamed from: l */
    public gt6 f34755l;

    /* JADX INFO: renamed from: m */
    public long f34756m;

    /* JADX INFO: renamed from: n */
    public byte f34757n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f34758o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ zo1 f34759p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ o09 f34760q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw0(zo1 zo1Var, o09 o09Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f34759p = zo1Var;
        this.f34760q = o09Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((tw0) mo6u((nn1) obj2, (ep8) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        tw0 tw0Var = new tw0(this.f34759p, this.f34760q, nn1Var);
        tw0Var.f34758o = obj;
        return tw0Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:8:0x0015, B:34:0x00b3, B:36:0x00b7), top: B:46:0x0015 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, mg8] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14, types: [mg8] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, mg8] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ?? r12;
        long jMo7994b;
        ep8 ep8Var;
        gt6 gt6Var;
        mg8 mg8Var;
        ep8 ep8Var2;
        mg8 mg8Var2;
        gt6 gt6Var2;
        mg8 mg8Var3;
        Object obj2;
        ?? r0;
        nt6 nt6Var;
        ?? r1 = this.f34757n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (r1 == 0) {
                yy4.m12769w(obj);
                ep8 ep8Var3 = (ep8) this.f34758o;
                mg8 mg8VarM51e = a25.m51e(Boolean.FALSE);
                jMo7994b = ep8Var3.m3137e().mo7994b();
                this.f34758o = ep8Var3;
                this.f34754k = mg8VarM51e;
                gt6 gt6Var3 = gt6.f11790i;
                this.f34755l = gt6Var3;
                this.f34756m = jMo7994b;
                this.f34757n = (byte) 1;
                Object objM8466b = pq8.m8466b(ep8Var3, false, this, 1);
                if (objM8466b != ap1Var) {
                    ep8Var = ep8Var3;
                    obj = objM8466b;
                    mg8Var = mg8VarM51e;
                    gt6Var = gt6Var3;
                }
                return ap1Var;
            }
            if (r1 != 1) {
                if (r1 != 2) {
                    if (r1 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r12 = (mg8) this.f34758o;
                    try {
                        yy4.m12769w(obj);
                        r0 = r1;
                        r12 = r12;
                        nt6Var = (nt6) obj;
                        if (nt6Var != null) {
                            nt6Var.m7707a();
                        }
                        Boolean bool = Boolean.FALSE;
                        r12.getClass();
                        r12.m7181m(null, bool);
                        r1 = r0;
                        return dc9.f5870a;
                    } catch (Throwable th) {
                        th = th;
                        Boolean bool2 = Boolean.FALSE;
                        r12.getClass();
                        r12.m7181m(null, bool2);
                        throw th;
                    }
                }
                gt6 gt6Var4 = this.f34755l;
                mg8 mg8Var4 = this.f34754k;
                ep8Var2 = (ep8) this.f34758o;
                try {
                    yy4.m12769w(obj);
                    obj2 = gt6Var4;
                    mg8Var2 = mg8Var4;
                    Boolean bool3 = Boolean.FALSE;
                    mg8Var2.getClass();
                    mg8Var2.m7181m(null, bool3);
                    r1 = obj2;
                } catch (ht6 unused) {
                    gt6Var2 = gt6Var4;
                    mg8Var3 = mg8Var4;
                    e65.m2776G(this.f34759p, null, cp1.f4897l, new C0177ep(mg8Var3, this.f34760q, null, (byte) 4), 1);
                    this.f34758o = mg8Var3;
                    this.f34754k = null;
                    this.f34755l = null;
                    this.f34757n = (byte) 3;
                    obj = pq8.m8473i(ep8Var2, gt6Var2, this);
                    if (obj != ap1Var) {
                        r12 = mg8Var3;
                        r0 = mg8Var3;
                        nt6Var = (nt6) obj;
                        if (nt6Var != null) {
                            nt6Var.m7707a();
                        }
                        Boolean bool4 = Boolean.FALSE;
                        r12.getClass();
                        r12.m7181m(null, bool4);
                        r1 = r0;
                    }
                    return ap1Var;
                } catch (Throwable th2) {
                    th = th2;
                    r12 = mg8Var4;
                    Boolean bool5 = Boolean.FALSE;
                    r12.getClass();
                    r12.m7181m(null, bool5);
                    throw th;
                }
                return dc9.f5870a;
            }
            jMo7994b = this.f34756m;
            gt6 gt6Var5 = this.f34755l;
            mg8 mg8Var5 = this.f34754k;
            ep8Var = (ep8) this.f34758o;
            yy4.m12769w(obj);
            gt6Var = gt6Var5;
            mg8Var = mg8Var5;
            byte b = ((nt6) obj).f24351i;
            if (b == 1 || b == 3) {
                try {
                    sw0 sw0Var = new sw0(gt6Var, null, (byte) 0);
                    this.f34758o = ep8Var;
                    this.f34754k = mg8Var;
                    this.f34755l = gt6Var;
                    this.f34757n = (byte) 2;
                    if (ep8Var.m3138f(jMo7994b, sw0Var, this) != ap1Var) {
                        mg8Var2 = mg8Var;
                        obj2 = mg8Var;
                        Boolean bool6 = Boolean.FALSE;
                        mg8Var2.getClass();
                        mg8Var2.m7181m(null, bool6);
                        r1 = obj2;
                    }
                } catch (ht6 unused2) {
                    ep8Var2 = ep8Var;
                    mg8Var3 = mg8Var;
                    gt6Var2 = gt6Var;
                    e65.m2776G(this.f34759p, null, cp1.f4897l, new C0177ep(mg8Var3, this.f34760q, null, (byte) 4), 1);
                    this.f34758o = mg8Var3;
                    this.f34754k = null;
                    this.f34755l = null;
                    this.f34757n = (byte) 3;
                    obj = pq8.m8473i(ep8Var2, gt6Var2, this);
                    if (obj != ap1Var) {
                        r12 = mg8Var3;
                        r0 = mg8Var3;
                        nt6Var = (nt6) obj;
                        if (nt6Var != null) {
                            nt6Var.m7707a();
                        }
                        Boolean bool7 = Boolean.FALSE;
                        r12.getClass();
                        r12.m7181m(null, bool7);
                        r1 = r0;
                        return dc9.f5870a;
                    }
                }
                return ap1Var;
            }
            return dc9.f5870a;
        } catch (Throwable th3) {
            th = th3;
            r12 = r1;
        }
    }
}
