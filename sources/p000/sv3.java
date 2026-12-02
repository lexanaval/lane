package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sv3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32920m = 0;

    /* JADX INFO: renamed from: n */
    public byte f32921n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f32922o;

    /* JADX INFO: renamed from: p */
    public Object f32923p;

    /* JADX INFO: renamed from: q */
    public Object f32924q;

    /* JADX INFO: renamed from: r */
    public Object f32925r;

    /* JADX INFO: renamed from: s */
    public Object f32926s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f32927t;

    /* JADX INFO: renamed from: u */
    public Object f32928u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f32929v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f32930w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv3(wo6 wo6Var, String str, jk4 jk4Var, jk4 jk4Var2, String str2, String str3, String str4, String str5, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32923p = wo6Var;
        this.f32926s = str;
        this.f32924q = jk4Var;
        this.f32925r = jk4Var2;
        this.f32927t = str2;
        this.f32928u = str3;
        this.f32929v = str4;
        this.f32930w = str5;
        this.f32922o = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: y */
    public static final Object m9933y(y73 y73Var, hg5 hg5Var, zg5 zg5Var, ck7 ck7Var, long j, pn1 pn1Var) {
        qg5 qg5Var;
        if (pn1Var instanceof qg5) {
            qg5Var = (qg5) pn1Var;
            int i = qg5Var.f28793p;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg5Var.f28793p = i - Integer.MIN_VALUE;
            } else {
                qg5Var = new qg5(pn1Var);
            }
        } else {
            qg5Var = new qg5(pn1Var);
        }
        Object objM2782O = qg5Var.f28792o;
        int i2 = qg5Var.f28793p;
        dc9 dc9Var = dc9.f5870a;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            if (y73Var != null && ((Boolean) hg5Var.mo240b()).booleanValue()) {
                b12 b12Var = zg5Var.f43355f;
                t84 t84Var = new t84(zg5Var, j, null, (byte) 1);
                qg5Var.f28789l = y73Var;
                qg5Var.f28790m = hg5Var;
                qg5Var.f28791n = ck7Var;
                qg5Var.f28793p = 1;
                objM2782O = e65.m2782O(b12Var, t84Var, qg5Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM2782O == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9Var;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ck7Var = qg5Var.f28791n;
        hg5Var = qg5Var.f28790m;
        y73Var = qg5Var.f28789l;
        yy4.m12769w(objM2782O);
        fg5 fg5Var = (fg5) objM2782O;
        qo1 qo1Var = qg5Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (((Boolean) hg5Var.mo240b()).booleanValue() && !z14.m12812k(fg5Var, ck7Var.f4584i)) {
            y73Var.mo37c(fg5Var);
            ck7Var.f4584i = fg5Var;
        }
        return dc9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32920m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((sv3) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case 1:
                return ((sv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((sv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((sv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32920m;
        Object obj2 = this.f32930w;
        Object obj3 = this.f32929v;
        Object obj4 = this.f32927t;
        switch (b) {
            case 0:
                sv3 sv3Var = new sv3((aw3) this.f32925r, (t07) obj3, (String) obj4, (nt3) obj2, (String) this.f32928u, nn1Var);
                sv3Var.f32922o = ((Number) obj).longValue();
                return sv3Var;
            case 1:
                sv3 sv3Var2 = new sv3((zg5) obj4, (y73) this.f32928u, this.f32922o, (gg5) obj3, (hg5) obj2, nn1Var);
                sv3Var2.f32926s = obj;
                return sv3Var2;
            case 2:
                return new sv3((bj6) obj3, (String) obj4, this.f32922o, (jk4) obj2, nn1Var);
            default:
                return new sv3((wo6) this.f32923p, (String) this.f32926s, (jk4) this.f32924q, (jk4) this.f32925r, (String) obj4, (String) this.f32928u, (String) obj3, (String) obj2, this.f32922o, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x040d A[Catch: all -> 0x0462, CancellationException -> 0x0466, Exception -> 0x046e, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x0466, Exception -> 0x046e, all -> 0x0462, blocks: (B:174:0x0404, B:176:0x040d), top: B:280:0x0404 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0427  */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v58, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v65, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x02d4 -> B:125:0x02d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x045c -> B:182:0x045e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 1652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sv3.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv3(zg5 zg5Var, y73 y73Var, long j, gg5 gg5Var, hg5 hg5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32927t = zg5Var;
        this.f32928u = y73Var;
        this.f32922o = j;
        this.f32929v = gg5Var;
        this.f32930w = hg5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv3(bj6 bj6Var, String str, long j, jk4 jk4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32929v = bj6Var;
        this.f32927t = str;
        this.f32922o = j;
        this.f32930w = jk4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv3(aw3 aw3Var, t07 t07Var, String str, nt3 nt3Var, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32925r = aw3Var;
        this.f32929v = t07Var;
        this.f32927t = str;
        this.f32930w = nt3Var;
        this.f32928u = str2;
    }
}
