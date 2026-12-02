package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class en3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8016m;

    /* JADX INFO: renamed from: n */
    public Long f8017n;

    /* JADX INFO: renamed from: o */
    public byte f8018o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f8019p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ in3 f8020q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ u62 f8021r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f8022s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en3(in3 in3Var, u62 u62Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8016m = b;
        this.f8020q = in3Var;
        this.f8021r = u62Var;
        this.f8022s = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8016m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((en3) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f8016m) {
            case 0:
                en3 en3Var = new en3(this.f8020q, this.f8021r, this.f8022s, nn1Var, (byte) 0);
                en3Var.f8019p = obj;
                return en3Var;
            case 1:
                en3 en3Var2 = new en3(this.f8020q, this.f8021r, this.f8022s, nn1Var, (byte) 1);
                en3Var2.f8019p = obj;
                return en3Var2;
            default:
                en3 en3Var3 = new en3(this.f8020q, this.f8021r, this.f8022s, nn1Var, (byte) 2);
                en3Var3.f8019p = obj;
                return en3Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0298 A[PHI: r2
  0x0298: PHI (r2v8 java.lang.Long) = (r2v4 java.lang.Long), (r2v4 java.lang.Long), (r2v9 java.lang.Long) binds: [B:114:0x027c, B:116:0x0282, B:120:0x0296] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02df  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[PHI: r2
  0x00b2: PHI (r2v34 java.lang.Long) = (r2v30 java.lang.Long), (r2v30 java.lang.Long), (r2v35 java.lang.Long) binds: [B:24:0x0096, B:26:0x009c, B:30:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5 A[PHI: r2
  0x01a5: PHI (r2v21 java.lang.Long) = (r2v17 java.lang.Long), (r2v17 java.lang.Long), (r2v22 java.lang.Long) binds: [B:69:0x0189, B:71:0x018f, B:75:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM5223a;
        Long l;
        Object objM5225c;
        Long lM10763a0;
        boolean z;
        String str;
        Object objM5223a2;
        Long l2;
        Object objM5225c2;
        Long lM10763a1;
        String str2;
        Object objM5223a3;
        Long l3;
        Object objM5225c3;
        Long lM10763a2;
        String str3;
        byte b = this.f8016m;
        String str4 = this.f8022s;
        ap1 ap1Var = ap1.f1423i;
        in3 in3Var = this.f8020q;
        u62 u62Var = this.f8021r;
        switch (b) {
            case 0:
                fc0 fc0Var = in3Var.f14895c;
                v02 v02Var = (v02) this.f8019p;
                byte b2 = this.f8018o;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    if (!((Boolean) fc0Var.mo37c(u62Var)).booleanValue()) {
                        return new v62("SESSION_CHANGED");
                    }
                    if (kg3.m6270E(v02Var.m10861e())) {
                        this.f8019p = null;
                        this.f8018o = (byte) 2;
                        objM5223a = in3Var.m5223a(v02Var, this);
                        if (objM5223a == ap1Var) {
                            return ap1Var;
                        }
                        str = (String) objM5223a;
                        if (str == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        if (!((Boolean) fc0Var.mo37c(u62Var)).booleanValue()) {
                        }
                    }
                    String strMo5733e = v02Var.mo671a().mo5733e("Retry-After");
                    l = (strMo5733e == null || (lM10763a0 = ul8.m10763a0(10, strMo5733e)) == null) ? null : new Long(nv4.m7754m(lM10763a0.longValue(), 0L, 3600L) * 1000);
                    if (z14.m12812k(v02Var.m10861e(), fp3.f9758t) && z14.m12812k(str4, "diagnostics/batches")) {
                        this.f8019p = v02Var;
                        this.f8017n = l;
                        this.f8018o = (byte) 1;
                        objM5225c = in3Var.m5225c(v02Var, this);
                        if (objM5225c == ap1Var) {
                            return ap1Var;
                        }
                        if (((Boolean) objM5225c).booleanValue()) {
                        }
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM5223a = obj;
                        str = (String) objM5223a;
                        if (str == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        return !((Boolean) fc0Var.mo37c(u62Var)).booleanValue() ? new v62("SESSION_CHANGED") : new w62(in3Var.f14897e.m2762b(l62.Companion.serializer(), str));
                    }
                    Long l4 = this.f8017n;
                    yy4.m12769w(obj);
                    l = l4;
                    objM5225c = obj;
                    z = ((Boolean) objM5225c).booleanValue();
                }
                if (((Boolean) fc0Var.mo37c(u62Var)).booleanValue()) {
                    return new v62(z ? "INVALID_DIAGNOSTICS_BODY" : ov6.m8185m(v02Var.m10861e().f9762i, "HTTP_"), l);
                }
                return new v62("SESSION_CHANGED");
            case 1:
                fc0 fc0Var2 = in3Var.f14895c;
                v02 v02Var2 = (v02) this.f8019p;
                byte b3 = this.f8018o;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    if (!((Boolean) fc0Var2.mo37c(u62Var)).booleanValue()) {
                        return new v62("SESSION_CHANGED");
                    }
                    if (kg3.m6270E(v02Var2.m10861e())) {
                        this.f8019p = null;
                        this.f8018o = (byte) 2;
                        objM5223a2 = in3Var.m5223a(v02Var2, this);
                        if (objM5223a2 == ap1Var) {
                            return ap1Var;
                        }
                        str2 = (String) objM5223a2;
                        if (str2 == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        if (!((Boolean) fc0Var2.mo37c(u62Var)).booleanValue()) {
                        }
                    }
                    String strMo5733e2 = v02Var2.mo671a().mo5733e("Retry-After");
                    l2 = (strMo5733e2 == null || (lM10763a1 = ul8.m10763a0(10, strMo5733e2)) == null) ? null : new Long(nv4.m7754m(lM10763a1.longValue(), 0L, 3600L) * 1000);
                    if (z14.m12812k(v02Var2.m10861e(), fp3.f9758t) && z14.m12812k(str4, "diagnostics/batches")) {
                        this.f8019p = v02Var2;
                        this.f8017n = l2;
                        this.f8018o = (byte) 1;
                        objM5225c2 = in3Var.m5225c(v02Var2, this);
                        if (objM5225c2 == ap1Var) {
                            return ap1Var;
                        }
                        if (((Boolean) objM5225c2).booleanValue()) {
                        }
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM5223a2 = obj;
                        str2 = (String) objM5223a2;
                        if (str2 == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        return !((Boolean) fc0Var2.mo37c(u62Var)).booleanValue() ? new v62("SESSION_CHANGED") : new w62(in3Var.f14897e.m2762b(g62.Companion.serializer(), str2));
                    }
                    Long l5 = this.f8017n;
                    yy4.m12769w(obj);
                    l2 = l5;
                    objM5225c2 = obj;
                    z = ((Boolean) objM5225c2).booleanValue();
                }
                if (((Boolean) fc0Var2.mo37c(u62Var)).booleanValue()) {
                    return new v62(z ? "INVALID_DIAGNOSTICS_BODY" : ov6.m8185m(v02Var2.m10861e().f9762i, "HTTP_"), l2);
                }
                return new v62("SESSION_CHANGED");
            default:
                fc0 fc0Var3 = in3Var.f14895c;
                v02 v02Var3 = (v02) this.f8019p;
                byte b4 = this.f8018o;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    if (!((Boolean) fc0Var3.mo37c(u62Var)).booleanValue()) {
                        return new v62("SESSION_CHANGED");
                    }
                    if (kg3.m6270E(v02Var3.m10861e())) {
                        this.f8019p = null;
                        this.f8018o = (byte) 2;
                        objM5223a3 = in3Var.m5223a(v02Var3, this);
                        if (objM5223a3 == ap1Var) {
                            return ap1Var;
                        }
                        str3 = (String) objM5223a3;
                        if (str3 == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        if (!((Boolean) fc0Var3.mo37c(u62Var)).booleanValue()) {
                        }
                    }
                    String strMo5733e3 = v02Var3.mo671a().mo5733e("Retry-After");
                    l3 = (strMo5733e3 == null || (lM10763a2 = ul8.m10763a0(10, strMo5733e3)) == null) ? null : new Long(nv4.m7754m(lM10763a2.longValue(), 0L, 3600L) * 1000);
                    if (z14.m12812k(v02Var3.m10861e(), fp3.f9758t) && z14.m12812k(str4, "diagnostics/batches")) {
                        this.f8019p = v02Var3;
                        this.f8017n = l3;
                        this.f8018o = (byte) 1;
                        objM5225c3 = in3Var.m5225c(v02Var3, this);
                        if (objM5225c3 == ap1Var) {
                            return ap1Var;
                        }
                        if (((Boolean) objM5225c3).booleanValue()) {
                        }
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM5223a3 = obj;
                        str3 = (String) objM5223a3;
                        if (str3 == null) {
                            return new v62("INVALID_RESPONSE");
                        }
                        return !((Boolean) fc0Var3.mo37c(u62Var)).booleanValue() ? new v62("SESSION_CHANGED") : new w62(in3Var.f14897e.m2762b(g62.Companion.serializer(), str3));
                    }
                    Long l6 = this.f8017n;
                    yy4.m12769w(obj);
                    l3 = l6;
                    objM5225c3 = obj;
                    z = ((Boolean) objM5225c3).booleanValue();
                }
                if (((Boolean) fc0Var3.mo37c(u62Var)).booleanValue()) {
                    return new v62(z ? "INVALID_DIAGNOSTICS_BODY" : ov6.m8185m(v02Var3.m10861e().f9762i, "HTTP_"), l3);
                }
                return new v62("SESSION_CHANGED");
        }
    }
}
