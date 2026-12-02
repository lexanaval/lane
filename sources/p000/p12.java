package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p12 {

    /* JADX INFO: renamed from: f */
    public static final Set f26591f = r00.m9108q0(new String[]{"monthly", "yearly", "lifetime"});

    /* JADX INFO: renamed from: g */
    public static final xk7 f26592g = new xk7("[A-Za-z0-9_-]{43}");

    /* JADX INFO: renamed from: a */
    public final tx9 f26593a;

    /* JADX INFO: renamed from: b */
    public final C0850ww f26594b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f26595c;

    /* JADX INFO: renamed from: d */
    public final C0557p f26596d;

    /* JADX INFO: renamed from: e */
    public final w73 f26597e;

    public p12(tx9 tx9Var, id0 id0Var) {
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 13);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 14);
        C0557p c0557p = new C0557p(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 26);
        mj1 mj1Var = new mj1((byte) 29);
        this.f26593a = tx9Var;
        this.f26594b = c0850ww;
        this.f26595c = c0850ww2;
        this.f26596d = c0557p;
        this.f26597e = mj1Var;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x013b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:92:0x0186  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (r12 != r9) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        if (r12 != r9) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0102, code lost:
    
        if (r12 != r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0115, code lost:
    
        if (r12 == r9) goto L63;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8251a(p000.y73 r11, p000.pn1 r12) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.p12.m8251a(y73, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8252b(dr1 dr1Var) {
        String str;
        String str2;
        if (f26592g.m12222d(dr1Var.f6548a) && dr1Var.f6550c > ((Number) this.f26597e.mo240b()).longValue()) {
            String str3 = dr1Var.f6549b;
            if (!nl8.m7654p0(str3) && str3.length() <= 8192) {
                for (int i = 0; i < str3.length(); i++) {
                    char cCharAt = str3.charAt(i);
                    if (cCharAt > ' ' && cCharAt != 127) {
                    }
                }
                try {
                    vd9 vd9VarM8844c = qp4.m8844c(str3);
                    if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) && !nl8.m7654p0(vd9VarM8844c.f36919i) && (((str = vd9VarM8844c.f36923m) == null || str.length() == 0) && ((str2 = vd9VarM8844c.f36924n) == null || str2.length() == 0))) {
                        return true;
                    }
                } catch (cb9 | IllegalArgumentException unused) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8253c(m83 m83Var, nn1 nn1Var) {
        o12 o12Var;
        String str;
        long j;
        if (nn1Var instanceof o12) {
            o12Var = (o12) nn1Var;
            int i = o12Var.f24671p;
            if ((i & Integer.MIN_VALUE) != 0) {
                o12Var.f24671p = i - Integer.MIN_VALUE;
            } else {
                o12Var = new o12(this, nn1Var);
            }
        } else {
            o12Var = new o12(this, nn1Var);
        }
        qo1 qo1Var = o12Var.f27540j;
        Object obj = o12Var.f24669n;
        int i2 = o12Var.f24671p;
        C0850ww c0850ww = this.f26595c;
        sk5 sk5Var = sk5.f32500i;
        C0850ww c0850ww2 = this.f26594b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            String str2 = (String) c0850ww2.mo240b();
            if (str2 == null) {
                return new nq7(sk5Var);
            }
            long jLongValue = ((Number) c0850ww.mo240b()).longValue();
            if (!z14.m12812k(c0850ww2.mo240b(), str2) || ((Number) c0850ww.mo240b()).longValue() != jLongValue) {
                return new nq7(sk5Var);
            }
            o12Var.f24667l = str2;
            o12Var.f24668m = jLongValue;
            o12Var.f24671p = 1;
            Object objMo5o = m83Var.mo5o(str2, o12Var);
            Object obj2 = ap1.f1423i;
            if (objMo5o == obj2) {
                return obj2;
            }
            obj = objMo5o;
            str = str2;
            j = jLongValue;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = o12Var.f24668m;
            str = o12Var.f24667l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return (z14.m12812k(c0850ww2.mo240b(), str) && ((Number) c0850ww.mo240b()).longValue() == j) ? qq7Var : new nq7(sk5Var);
    }
}
