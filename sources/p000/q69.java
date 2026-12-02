package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q69 {

    /* JADX INFO: renamed from: a */
    public final k77 f28438a;

    /* JADX INFO: renamed from: b */
    public final C0092cf f28439b;

    /* JADX INFO: renamed from: c */
    public final w73 f28440c;

    /* JADX INFO: renamed from: d */
    public final w73 f28441d;

    /* JADX INFO: renamed from: e */
    public final xf5 f28442e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f28443f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f28444g;

    /* JADX INFO: renamed from: h */
    public String f28445h;

    /* JADX INFO: renamed from: i */
    public long f28446i;

    /* JADX INFO: renamed from: j */
    public long f28447j;

    public q69(k77 k77Var, C0092cf c0092cf, k77 k77Var2) {
        w39 w39Var = new w39((byte) 6);
        this.f28438a = k77Var;
        this.f28439b = c0092cf;
        this.f28440c = k77Var2;
        this.f28441d = w39Var;
        this.f28442e = new xf5();
        this.f28443f = new LinkedHashMap();
        this.f28444g = new LinkedHashMap();
        this.f28446i = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m8661a() {
        String strM5004m = this.f28438a.f17399j.m5004m();
        long jLongValue = ((Number) this.f28440c.mo240b()).longValue();
        if (z14.m12812k(this.f28445h, strM5004m) && this.f28446i == jLongValue) {
            return;
        }
        this.f28443f.clear();
        this.f28445h = strM5004m;
        this.f28446i = jLongValue;
        this.f28447j++;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0107  */
    /* JADX WARN: Code duplicated, block: B:39:0x0111  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0157  */
    /* JADX WARN: Code duplicated, block: B:48:0x0159 A[Catch: all -> 0x033a, TryCatch #6 {all -> 0x033a, blocks: (B:44:0x0147, B:46:0x0150, B:48:0x0159, B:50:0x0161, B:56:0x0180, B:61:0x0194, B:63:0x01a5), top: B:160:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5 A[Catch: all -> 0x033a, TRY_LEAVE, TryCatch #6 {all -> 0x033a, blocks: (B:44:0x0147, B:46:0x0150, B:48:0x0159, B:50:0x0161, B:56:0x0180, B:61:0x0194, B:63:0x01a5), top: B:160:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v22, types: [ff1, java.lang.Object, java.lang.String, nn1, xf5, xj7] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01d1 -> B:69:0x01d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m8662b(java.lang.String r22, boolean r23, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.q69.m8662b(java.lang.String, boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8663c(String str, pn1 pn1Var) {
        p69 p69Var;
        xf5 xf5Var;
        if (pn1Var instanceof p69) {
            p69Var = (p69) pn1Var;
            int i = p69Var.f26888p;
            if ((i & Integer.MIN_VALUE) != 0) {
                p69Var.f26888p = i - Integer.MIN_VALUE;
            } else {
                p69Var = new p69(this, pn1Var);
            }
        } else {
            p69Var = new p69(this, pn1Var);
        }
        Object obj = p69Var.f26886n;
        int i2 = p69Var.f26888p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            p69Var.f26884l = str;
            xf5Var = this.f28442e;
            p69Var.f26885m = xf5Var;
            p69Var.f26888p = 1;
            Object objMo11012f = xf5Var.mo11012f(p69Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = p69Var.f26885m;
            String str2 = p69Var.f26884l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            m8661a();
            this.f28443f.remove(str);
            long j = this.f28447j;
            this.f28447j = 1 + j;
            return new Long(j);
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8664d(long j, String str) {
        return z14.m12812k(this.f28438a.f17399j.m5004m(), str) && ((Number) this.f28440c.mo240b()).longValue() == j;
    }
}
