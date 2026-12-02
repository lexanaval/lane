package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l58 {

    /* JADX INFO: renamed from: a */
    public final tx9 f19167a;

    /* JADX INFO: renamed from: b */
    public final dz3 f19168b;

    /* JADX INFO: renamed from: c */
    public final m83 f19169c;

    /* JADX INFO: renamed from: d */
    public final w73 f19170d;

    /* JADX INFO: renamed from: e */
    public final w73 f19171e;

    /* JADX INFO: renamed from: f */
    public final zg5 f19172f;

    /* JADX INFO: renamed from: g */
    public final w73 f19173g;

    /* JADX INFO: renamed from: h */
    public final w73 f19174h;

    /* JADX INFO: renamed from: i */
    public final kg8 f19175i;

    /* JADX INFO: renamed from: j */
    public final y73 f19176j;

    /* JADX INFO: renamed from: k */
    public final kg8 f19177k;

    /* JADX INFO: renamed from: l */
    public final y73 f19178l;

    /* JADX INFO: renamed from: m */
    public final kg8 f19179m;

    /* JADX INFO: renamed from: n */
    public final mg8 f19180n;

    public l58(tx9 tx9Var, kg8 kg8Var, f84 f84Var, g84 g84Var, zg5 zg5Var, f84 f84Var2, se7 se7Var, v84 v84Var, lo2 lo2Var, v84 v84Var2) {
        dz3 dz3Var = new dz3((byte) 22);
        C0271h8 c0271h8 = new C0271h8(2, null, (byte) 10);
        ls7 ls7Var = new ls7((byte) 12);
        se7Var.getClass();
        lo2Var.getClass();
        this.f19167a = tx9Var;
        this.f19168b = dz3Var;
        this.f19169c = c0271h8;
        this.f19170d = f84Var;
        this.f19171e = g84Var;
        this.f19172f = zg5Var;
        this.f19173g = f84Var2;
        this.f19174h = ls7Var;
        this.f19175i = se7Var;
        this.f19176j = v84Var;
        this.f19177k = lo2Var;
        this.f19178l = v84Var2;
        this.f19179m = kg8Var;
        this.f19180n = a25.m51e(0L);
    }

    /* JADX INFO: renamed from: o */
    public static Object m6553o(l58 l58Var, j39 j39Var, String str, zo8 zo8Var) {
        jc0 jc0Var = new jc0(1, null, (byte) 6);
        l58Var.getClass();
        return l58Var.m6567n(j39Var.f15651a, str, true, jc0Var, zo8Var);
    }

    /* JADX INFO: renamed from: a */
    public final String m6554a() {
        String str = (String) this.f19171e.mo240b();
        if (str != null) {
            return "Bearer ".concat(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: b */
    public final Object m6555b(String str, boolean z, pn1 pn1Var) {
        u48 u48Var;
        boolean z2;
        String str2;
        String str3;
        long j;
        if (pn1Var instanceof u48) {
            u48Var = (u48) pn1Var;
            int i = u48Var.f35100r;
            if ((i & Integer.MIN_VALUE) != 0) {
                u48Var.f35100r = i - Integer.MIN_VALUE;
            } else {
                u48Var = new u48(this, pn1Var);
            }
        } else {
            u48Var = new u48(this, pn1Var);
        }
        u48 u48Var2 = u48Var;
        Object obj = u48Var2.f35098p;
        int i2 = u48Var2.f35100r;
        qk5 qk5Var = qk5.f28926i;
        w73 w73Var = this.f19173g;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (((Boolean) w73Var.mo240b()).booleanValue()) {
                return new nq7(qk5Var);
            }
            String str4 = (String) this.f19179m.getValue();
            long jLongValue = ((Number) this.f19180n.getValue()).longValue();
            u48Var2.f35094l = str;
            u48Var2.f35095m = str4;
            u48Var2.f35096n = z;
            u48Var2.f35097o = jLongValue;
            u48Var2.f35100r = 1;
            if (this.f19176j.mo37c(u48Var2) != obj2) {
                z2 = z;
                str2 = str;
                str3 = str4;
                j = jLongValue;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j2 = u48Var2.f35097o;
        boolean z3 = u48Var2.f35096n;
        String str5 = u48Var2.f35095m;
        String str6 = u48Var2.f35094l;
        yy4.m12769w(obj);
        str3 = str5;
        j = j2;
        z2 = z3;
        str2 = str6;
        if (m6570r(j, str3)) {
            return new nq7(sk5.f32500i);
        }
        if (((Boolean) w73Var.mo240b()).booleanValue()) {
            return new nq7(qk5Var);
        }
        String str7 = str3;
        m83 v48Var = new v48(this, str2, (cb6) this.f19175i.getValue(), z2, str7, j, null);
        long j3 = j;
        u48Var2.f35094l = null;
        u48Var2.f35095m = null;
        u48Var2.f35096n = z2;
        u48Var2.f35097o = j3;
        u48Var2.f35100r = 2;
        Object objM6571s = m6571s(str7, j3, true, v48Var, u48Var2);
        return objM6571s == obj2 ? obj2 : objM6571s;
    }

    /* JADX INFO: renamed from: c */
    public final n56 m6556c(String str, e19 e19Var) {
        String str2;
        str.getClass();
        if (e19Var == e19.f7035j) {
            return null;
        }
        w73 w73Var = this.f19173g;
        if (((Boolean) w73Var.mo240b()).booleanValue() || (str2 = (String) this.f19179m.getValue()) == null) {
            return null;
        }
        long jLongValue = ((Number) this.f19180n.getValue()).longValue();
        long jM6558e = m6558e();
        n56 n56VarM2681n = dz3.m2681n(this.f19168b, str2, str, null, e19Var, null, jM6558e, 16);
        if (n56VarM2681n == null || m6570r(jLongValue, str2) || ((Boolean) w73Var.mo240b()).booleanValue() || m6558e() != jM6558e) {
            return null;
        }
        return n56VarM2681n;
    }

    /* JADX INFO: renamed from: d */
    public final dj9 m6557d(n56 n56Var) {
        h66 h66Var;
        String str = n56Var.f23284b;
        if (((Boolean) this.f19173g.mo240b()).booleanValue() || !n56Var.f23294l || nl8.m7654p0(str) || (h66Var = n56Var.f23293k) == null) {
            return null;
        }
        dj9 dj9Var = new dj9(str, n56Var.f23291i, true, Long.valueOf(h66Var.f12247j));
        if (!dj9Var.m2411a(((Number) this.f19174h.mo240b()).longValue())) {
            return null;
        }
        String str2 = (String) this.f19179m.getValue();
        long jLongValue = ((Number) this.f19180n.getValue()).longValue();
        if (z14.m12812k((String) h66Var.f12248k, str2) && h66Var.f12246i == jLongValue && ((mg8) h66Var.f12249l).m7179k(Boolean.FALSE, Boolean.TRUE)) {
            return dj9Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final long m6558e() {
        Number number = (Number) this.f19177k.getValue();
        this.f19168b.m2694d(number.longValue());
        return number.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ba, code lost:
    
        if (r0 != r1) goto L41;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6559f(java.lang.String r18, java.lang.String r19, p000.cb6 r20, boolean r21, p000.pn1 r22) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l58.m6559f(java.lang.String, java.lang.String, cb6, boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x024e A[LOOP:0: B:108:0x0248->B:110:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x026e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0274  */
    /* JADX WARN: Code duplicated, block: B:118:0x027e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0290  */
    /* JADX WARN: Code duplicated, block: B:133:0x02db  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:140:0x0305  */
    /* JADX WARN: Code duplicated, block: B:142:0x0308  */
    /* JADX WARN: Code duplicated, block: B:148:0x0315  */
    /* JADX WARN: Code duplicated, block: B:152:0x032d A[LOOP:2: B:150:0x0327->B:152:0x032d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x034e A[LOOP:3: B:154:0x0348->B:156:0x034e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x036b  */
    /* JADX WARN: Code duplicated, block: B:161:0x036f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0374  */
    /* JADX WARN: Code duplicated, block: B:165:0x037c  */
    /* JADX WARN: Code duplicated, block: B:166:0x037f  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:88:0x0209  */
    /* JADX WARN: Code duplicated, block: B:90:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x021b  */
    /* JADX WARN: Code duplicated, block: B:96:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0225  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:170:0x03a3 -> B:171:0x03b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m6560g(p000.kb6 r28, p000.n83 r29, p000.pn1 r30) {
        /*
            Method dump skipped, instruction units count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l58.m6560g(kb6, n83, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m6561h(String str, pn1 pn1Var) {
        y48 y48Var;
        String str2;
        String str3;
        long j;
        boolean z;
        if (pn1Var instanceof y48) {
            y48Var = (y48) pn1Var;
            int i = y48Var.f41309q;
            if ((i & Integer.MIN_VALUE) != 0) {
                y48Var.f41309q = i - Integer.MIN_VALUE;
            } else {
                y48Var = new y48(this, pn1Var);
            }
        } else {
            y48Var = new y48(this, pn1Var);
        }
        Object obj = y48Var.f41307o;
        int i2 = y48Var.f41309q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String str4 = (String) this.f19179m.getValue();
            if (str4 == null) {
                return Boolean.FALSE;
            }
            long jLongValue = ((Number) this.f19180n.getValue()).longValue();
            y48Var.f41304l = str;
            y48Var.f41305m = str4;
            y48Var.f41306n = jLongValue;
            y48Var.f41309q = 1;
            Object objM12944b = this.f19172f.m12944b(str, null, y48Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12944b == ap1Var) {
                return ap1Var;
            }
            str2 = str;
            str3 = str4;
            obj = objM12944b;
            j = jLongValue;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = y48Var.f41306n;
            str3 = y48Var.f41305m;
            str2 = y48Var.f41304l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = y48Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!m6570r(j, str3) && (qq7Var instanceof pq7)) {
            w69 w69Var = (w69) ((pq7) qq7Var).f27693a;
            z = z14.m12812k(w69Var.f38306b, str2) && !nl8.m7654p0(w69Var.f38305a) && w69Var.f38315k;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m6562i(String str, pn1 pn1Var) {
        z48 z48Var;
        long jLongValue;
        String str2;
        if (pn1Var instanceof z48) {
            z48Var = (z48) pn1Var;
            int i = z48Var.f42870p;
            if ((i & Integer.MIN_VALUE) != 0) {
                z48Var.f42870p = i - Integer.MIN_VALUE;
            } else {
                z48Var = new z48(this, pn1Var);
            }
        } else {
            z48Var = new z48(this, pn1Var);
        }
        Object obj = z48Var.f42868n;
        int i2 = z48Var.f42870p;
        w73 w73Var = this.f19173g;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String str3 = (String) this.f19179m.getValue();
            if (str3 == null) {
                return Boolean.FALSE;
            }
            jLongValue = ((Number) this.f19180n.getValue()).longValue();
            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                return Boolean.FALSE;
            }
            z48Var.f42866l = str3;
            z48Var.f42867m = jLongValue;
            z48Var.f42870p = 1;
            Object objM12951i = this.f19172f.m12951i(str, z48Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12951i == ap1Var) {
                return ap1Var;
            }
            obj = objM12951i;
            str2 = str3;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jLongValue = z48Var.f42867m;
            str2 = z48Var.f42866l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        return Boolean.valueOf((qq7Var instanceof pq7) && !((Boolean) ((pq7) qq7Var).f27693a).booleanValue() && ((Boolean) w73Var.mo240b()).booleanValue() && !m6570r(jLongValue, str2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: j */
    public final Object m6563j(String str, String str2, String str3, String str4, long j, cb6 cb6Var, pn1 pn1Var) {
        a58 a58Var;
        cb6 cb6Var2;
        String str5;
        String str6;
        String str7;
        long j2;
        n56 n56VarM2681n;
        if (pn1Var instanceof a58) {
            a58Var = (a58) pn1Var;
            int i = a58Var.f192s;
            if ((i & Integer.MIN_VALUE) != 0) {
                a58Var.f192s = i - Integer.MIN_VALUE;
            } else {
                a58Var = new a58(this, pn1Var);
            }
        } else {
            a58Var = new a58(this, pn1Var);
        }
        Object obj = a58Var.f190q;
        int i2 = a58Var.f192s;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (str4 == null) {
                return new nq7(sk5Var);
            }
            a58Var.f185l = str;
            a58Var.f186m = str3;
            a58Var.f187n = str4;
            cb6Var2 = cb6Var;
            a58Var.f188o = cb6Var2;
            a58Var.f189p = j;
            a58Var.f192s = 1;
            Object objM12944b = this.f19172f.m12944b(str, str2, a58Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12944b == ap1Var) {
                return ap1Var;
            }
            str5 = str;
            str6 = str4;
            str7 = str3;
            j2 = j;
            obj = objM12944b;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = a58Var.f189p;
            cb6Var2 = a58Var.f188o;
            str6 = a58Var.f187n;
            str7 = a58Var.f186m;
            str5 = a58Var.f185l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = a58Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m6570r(j2, str6)) {
            return new nq7(sk5Var);
        }
        boolean z = qq7Var instanceof nq7;
        w73 w73Var = this.f19173g;
        if (z) {
            nq7 nq7Var = (nq7) qq7Var;
            if (!z14.m12812k(nq7Var.f24238a, qk5.f28926i) || ((Boolean) w73Var.mo240b()).booleanValue()) {
                return nq7Var;
            }
            return null;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        w69 w69Var = (w69) ((pq7) qq7Var).f27693a;
        if (nl8.m7654p0(w69Var.f38305a) || !z14.m12812k(w69Var.f38306b, str5)) {
            return new nq7(new rk5("Invalid downloaded stream response"));
        }
        if (((Boolean) w73Var.mo240b()).booleanValue()) {
            n56VarM2681n = null;
        } else {
            xk7 xk7Var = db6.f5817a;
            n56VarM2681n = dz3.m2681n(this.f19168b, str6, str5, str7 != null ? nl8.m7661w0(str7, "downloaded:playlist:") : null, null, cb6Var2, m6558e(), 8);
        }
        String str8 = w69Var.f38305a;
        String str9 = n56VarM2681n != null ? n56VarM2681n.f23284b : null;
        if (str9 == null) {
            str9 = "";
        }
        return new pq7(new n56(str8, str9, w69Var.f38309e, w69Var.f38310f, w69Var.f38311g, w69Var.f38312h, null, n56VarM2681n != null ? n56VarM2681n.f23291i : null, w69Var.f38315k, n56VarM2681n != null ? n56VarM2681n.f23293k : null, n56VarM2681n != null && n56VarM2681n.f23294l, 64));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x011d  */
    /* JADX WARN: Code duplicated, block: B:74:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[Catch: Exception -> 0x0160, m48 -> 0x016d, IOException -> 0x0181, m58 -> 0x0187, qa1 -> 0x01a1, kd0 -> 0x01bb, CancellationException -> 0x0203, TRY_ENTER, TryCatch #5 {CancellationException -> 0x0203, kd0 -> 0x01bb, IOException -> 0x0181, m48 -> 0x016d, m58 -> 0x0187, qa1 -> 0x01a1, Exception -> 0x0160, blocks: (B:16:0x0046, B:78:0x0154, B:76:0x0147), top: B:127:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e8, code lost:
    
        if (r0 != r6) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0101, code lost:
    
        if (r0 != r6) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0152, code lost:
    
        if (r0 != r6) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [l58] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [long] */
    /* JADX WARN: Type inference failed for: r12v3, types: [long] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [long] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6564k(java.lang.String r12, java.lang.String r13, p000.pn1 r14) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l58.m6564k(java.lang.String, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: l */
    public final Object m6565l(String str, String str2, pn1 pn1Var) {
        e58 e58Var;
        String str3;
        long j;
        String str4;
        String str5;
        String str6;
        String str7;
        long j2;
        long j3;
        qq7 qq7Var;
        pq7 pq7Var;
        w69 w69Var;
        String str8;
        long jLongValue;
        dj9 dj9Var;
        if (pn1Var instanceof e58) {
            e58Var = (e58) pn1Var;
            int i = e58Var.f7163s;
            if ((i & Integer.MIN_VALUE) != 0) {
                e58Var.f7163s = i - Integer.MIN_VALUE;
            } else {
                e58Var = new e58(this, pn1Var);
            }
        } else {
            e58Var = new e58(this, pn1Var);
        }
        e58 e58Var2 = e58Var;
        Object obj = e58Var2.f7161q;
        int i2 = e58Var2.f7163s;
        w73 w73Var = this.f19174h;
        w73 w73Var2 = this.f19173g;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String str9 = (String) this.f19179m.getValue();
            if (str9 != null) {
                long jLongValue2 = ((Number) this.f19180n.getValue()).longValue();
                if (!((Boolean) w73Var2.mo240b()).booleanValue()) {
                    e58Var2.f7156l = str;
                    str3 = str2;
                    e58Var2.f7157m = str3;
                    e58Var2.f7158n = str9;
                    e58Var2.f7159o = jLongValue2;
                    e58Var2.f7163s = 1;
                    if (this.f19176j.mo37c(e58Var2) != obj2) {
                        j = jLongValue2;
                        str4 = str9;
                        str5 = str;
                    }
                    return obj2;
                }
            }
            return null;
        }
        if (i2 == 1) {
            long j4 = e58Var2.f7159o;
            String str10 = e58Var2.f7158n;
            String str11 = e58Var2.f7157m;
            String str12 = e58Var2.f7156l;
            yy4.m12769w(obj);
            j = j4;
            str5 = str12;
            str4 = str10;
            str3 = str11;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = e58Var2.f7160p;
            j2 = e58Var2.f7159o;
            str7 = e58Var2.f7158n;
            str6 = e58Var2.f7156l;
            yy4.m12769w(obj);
        }
        qq7Var = (qq7) obj;
        qo1 qo1Var = e58Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (qq7Var instanceof pq7) {
            pq7Var = (pq7) qq7Var;
        } else {
            pq7Var = null;
        }
        if (pq7Var != null && (w69Var = (w69) pq7Var.f27693a) != null) {
            str8 = w69Var.f38307c;
            if (!m6570r(j2, str7) && !((Boolean) w73Var2.mo240b()).booleanValue() && z14.m12812k(w69Var.f38306b, str6) && !nl8.m7654p0(str8)) {
                jLongValue = ((Number) w73Var.mo240b()).longValue();
                dj9Var = new dj9(str8, new Long(jLongValue), w69Var.f38316l, new Long(j3));
                if (dj9Var.m2411a(jLongValue)) {
                    return dj9Var;
                }
            }
        }
        return null;
        if (!m6570r(j, str4) && !((Boolean) w73Var2.mo240b()).booleanValue()) {
            long jLongValue3 = ((Number) w73Var.mo240b()).longValue();
            xk7 xk7Var = db6.f5817a;
            String strM7661w0 = str3 != null ? nl8.m7661w0(str3, "downloaded:playlist:") : null;
            cb6 cb6Var = (cb6) this.f19175i.getValue();
            e58Var2.f7156l = str5;
            e58Var2.f7157m = null;
            e58Var2.f7158n = str4;
            e58Var2.f7159o = j;
            e58Var2.f7160p = jLongValue3;
            e58Var2.f7163s = 2;
            Object objM6559f = m6559f(str5, strM7661w0, cb6Var, true, e58Var2);
            if (objM6559f != obj2) {
                str6 = str5;
                obj = objM6559f;
                str7 = str4;
                j2 = j;
                j3 = jLongValue3;
                qq7Var = (qq7) obj;
                qo1 qo1Var2 = e58Var2.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
                if (qq7Var instanceof pq7) {
                    pq7Var = (pq7) qq7Var;
                } else {
                    pq7Var = null;
                }
                if (pq7Var != null) {
                    str8 = w69Var.f38307c;
                    if (!m6570r(j2, str7)) {
                        jLongValue = ((Number) w73Var.mo240b()).longValue();
                        dj9Var = new dj9(str8, new Long(jLongValue), w69Var.f38316l, new Long(j3));
                        if (dj9Var.m2411a(jLongValue)) {
                            return dj9Var;
                        }
                    }
                }
            }
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258)) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:313|57|(5:59|60|61|99|(2:103|(2:106|(2:108|(8:307|110|294|111|112|310|114|(9:116|(7:309|118|119|120|171|255|(2:259|(1:275)(3:(1:268)(1:269)|270|(4:273|13|274|(2:53|(2:55|56)(3:313|57|(5:59|60|61|99|(2:103|(2:106|(2:108|(8:307|110|294|111|112|310|114|(2:116|(7:309|118|119|120|171|255|(3:259|(2:261|263)|275)(2:257|258))(2:121|122)))(6:174|290|175|292|176|(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258))))(2:280|281))(3:105|255|(3:259|(2:261|263)|275)(2:257|258)))(2:101|102))))(2:284|285))))(2:257|258))(2:121|122)|131|170|119|120|171|255|(3:259|(2:261|263)|275)(2:257|258)))(6:174|290|175|292|176|(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258))))(2:280|281))(3:105|255|(3:259|(2:261|263)|275)(2:257|258)))(2:101|102))|272) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:174|290|175|292|176|(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:309|118|119|120|171|255|(2:259|(1:275)(3:(1:268)(1:269)|270|(4:273|13|274|(2:53|(2:55|56)(3:313|57|(5:59|60|61|99|(2:103|(2:106|(2:108|(8:307|110|294|111|112|310|114|(2:116|(7:309|118|119|120|171|255|(3:259|(2:261|263)|275)(2:257|258))(2:121|122)))(6:174|290|175|292|176|(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258))))(2:280|281))(3:105|255|(3:259|(2:261|263)|275)(2:257|258)))(2:101|102))))(2:284|285))))(2:257|258)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:307|110|294|111|112|310|114|(9:116|(7:309|118|119|120|171|255|(2:259|(1:275)(3:(1:268)(1:269)|270|(4:273|13|274|(2:53|(2:55|56)(3:313|57|(5:59|60|61|99|(2:103|(2:106|(2:108|(8:307|110|294|111|112|310|114|(2:116|(7:309|118|119|120|171|255|(3:259|(2:261|263)|275)(2:257|258))(2:121|122)))(6:174|290|175|292|176|(14:178|305|179|180|303|181|182|183|242|(2:251|(1:253)(2:276|277))(4:244|(1:246)|247|(1:249))|250|254|255|(3:259|(2:261|263)|275)(2:257|258))))(2:280|281))(3:105|255|(3:259|(2:261|263)|275)(2:257|258)))(2:101|102))))(2:284|285))))(2:257|258))(2:121|122)|131|170|119|120|171|255|(3:259|(2:261|263)|275)(2:257|258))) */
    /* JADX WARN: Code duplicated, block: B:101:0x0316  */
    /* JADX WARN: Code duplicated, block: B:103:0x031c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0320  */
    /* JADX WARN: Code duplicated, block: B:106:0x0328  */
    /* JADX WARN: Code duplicated, block: B:108:0x032c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0373  */
    /* JADX WARN: Code duplicated, block: B:121:0x0391 A[Catch: Exception -> 0x0399, m48 -> 0x039c, m58 -> 0x039f, qa1 -> 0x03a2, kd0 -> 0x03a5, IOException -> 0x041b, CancellationException -> 0x04a5, TryCatch #50 {CancellationException -> 0x04a5, blocks: (B:110:0x033d, B:114:0x0350, B:118:0x037f, B:121:0x0391, B:122:0x0398, B:33:0x0179), top: B:299:0x0179 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x040e  */
    /* JADX WARN: Code duplicated, block: B:159:0x044d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0485  */
    /* JADX WARN: Code duplicated, block: B:174:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:178:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:221:0x055b  */
    /* JADX WARN: Code duplicated, block: B:222:0x055e  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:237:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:244:0x0616  */
    /* JADX WARN: Code duplicated, block: B:246:0x0623  */
    /* JADX WARN: Code duplicated, block: B:249:0x0628  */
    /* JADX WARN: Code duplicated, block: B:251:0x0631  */
    /* JADX WARN: Code duplicated, block: B:253:0x0635  */
    /* JADX WARN: Code duplicated, block: B:257:0x0662  */
    /* JADX WARN: Code duplicated, block: B:259:0x0668  */
    /* JADX WARN: Code duplicated, block: B:261:0x066c  */
    /* JADX WARN: Code duplicated, block: B:276:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:280:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:284:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:307:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x037f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x0217  */
    /* JADX WARN: Code duplicated, block: B:79:0x026c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f2  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x034e, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0399, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x039c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x039f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x03a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03a9, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r13 = r10;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x03b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x03b5, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r13 = r10;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03c0, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r13 = r10;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03cb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03cc, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r26 = r12;
        r12 = r2;
        r13 = r10;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03d8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03d9, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r26 = r12;
        r12 = r2;
        r13 = r10;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03e5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03e6, code lost:
    
        r14 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r13 = r10;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03f1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f2, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0400, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0401, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0418, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0429, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x042a, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0460, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0461, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x048f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0490, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x04e0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04e1, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04e3, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x04e6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x04e7, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04e9, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04ec, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04ee, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04f1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04f2, code lost:
    
        r2 = r10;
        r10 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r2;
        r26 = r12;
        r12 = r7;
        r7 = r9;
        r9 = r15;
        r15 = r14;
        r13 = r26;
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0503, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0504, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0506, code lost:
    
        r19 = r6;
        r6 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r9;
        r26 = r12;
        r12 = r7;
        r13 = r10;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0514, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0515, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0517, code lost:
    
        r19 = r6;
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x051c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x051e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0520, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0521, code lost:
    
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0524, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0526, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0528, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0530, code lost:
    
        r9 = r12;
        r12 = r2;
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0535, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0536, code lost:
    
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x054b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x054c, code lost:
    
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0567, code lost:
    
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0576, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0577, code lost:
    
        r15 = r10;
        r10 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r7;
        r7 = r9;
        r9 = r15;
        r15 = r14;
        r13 = r12;
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x05b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0603, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0604, code lost:
    
        r19 = r6;
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0241, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0242, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0257, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0258, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0274, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0284, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0285, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r12 = r2;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02c8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c9, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r12 = r2;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02fc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02fd, code lost:
    
        r14 = r2;
        r13 = r5;
        r2 = r9;
        r5 = r12;
        r26 = r3;
        r3 = r10;
        r9 = r26;
        r4 = r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:273:0x06b0 -> B:13:0x0050). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6566m(java.lang.String r31, long r32, p000.kb0 r34, p000.pn1 r35) {
        /*
            Method dump skipped, instruction units count: 1780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l58.m6566m(java.lang.String, long, kb0, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:35:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0127  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x0142  */
    /* JADX WARN: Code duplicated, block: B:47:0x015a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0172  */
    /* JADX WARN: Code duplicated, block: B:51:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r26v0, types: [l58] */
    /* JADX WARN: Type inference failed for: r30v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [y73] */
    /* JADX INFO: renamed from: n */
    public final Object m6567n(String str, String str2, boolean z, y73 y73Var, pn1 pn1Var) {
        g58 g58Var;
        String str3;
        String str4;
        long j;
        ?? r16;
        boolean z2;
        String str5;
        String str6;
        boolean z3;
        ?? r8;
        cb6 cb6Var;
        long j2;
        String str7;
        String str8;
        Object objM6563j;
        g58 g58Var2;
        String str9;
        cb6 cb6Var2;
        ?? r9;
        String str10;
        boolean z4;
        String str11;
        long j3;
        qq7 qq7Var;
        String strM7661w0;
        String str12;
        String str13;
        String str14;
        cb6 cb6Var3;
        String str15;
        String str16;
        boolean z5;
        String str17;
        cb6 cb6Var4;
        String str18;
        Object objM6571s;
        if (pn1Var instanceof g58) {
            g58Var = (g58) pn1Var;
            int i = g58Var.f10561v;
            if ((i & Integer.MIN_VALUE) != 0) {
                g58Var.f10561v = i - Integer.MIN_VALUE;
            } else {
                g58Var = new g58(this, pn1Var);
            }
        } else {
            g58Var = new g58(this, pn1Var);
        }
        g58 g58Var3 = g58Var;
        Object obj = g58Var3.f10559t;
        int i2 = g58Var3.f10561v;
        w73 w73Var = this.f19173g;
        ap1 ap1Var = ap1.f1423i;
        if (i2 != 0) {
            if (i2 == 1) {
                j = g58Var3.f10558s;
                z3 = g58Var3.f10557r;
                str3 = g58Var3.f10554o;
                y73 y73Var2 = (y73) g58Var3.f10553n;
                str5 = g58Var3.f10552m;
                str6 = g58Var3.f10551l;
                yy4.m12769w(obj);
                r8 = y73Var2;
            } else {
                if (i2 == 2) {
                    j3 = g58Var3.f10558s;
                    z4 = g58Var3.f10557r;
                    cb6 cb6Var5 = g58Var3.f10555p;
                    String str19 = g58Var3.f10554o;
                    y73 y73Var3 = (y73) g58Var3.f10553n;
                    String str20 = g58Var3.f10552m;
                    String str21 = g58Var3.f10551l;
                    yy4.m12769w(obj);
                    cb6Var2 = cb6Var5;
                    str10 = str19;
                    str11 = str20;
                    str9 = str21;
                    g58Var2 = g58Var3;
                    r9 = y73Var3;
                    qq7Var = (qq7) obj;
                    if (qq7Var != null) {
                        return qq7Var;
                    }
                    xk7 xk7Var = db6.f5817a;
                    if (str11 != null) {
                        strM7661w0 = nl8.m7661w0(str11, "downloaded:playlist:");
                    } else {
                        strM7661w0 = null;
                    }
                    if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                        str12 = str10;
                        str13 = str9;
                        str14 = strM7661w0;
                        cb6Var3 = cb6Var2;
                        if (dz3.m2681n(this.f19168b, str10, str9, strM7661w0, null, cb6Var2, m6558e(), 8) == null) {
                            g58Var2.f10551l = str13;
                            g58Var2.f10552m = null;
                            g58Var2.f10553n = null;
                            g58Var2.f10554o = str12;
                            g58Var2.f10555p = cb6Var3;
                            g58Var2.f10556q = str14;
                            g58Var2.f10557r = z4;
                            g58Var2.f10558s = j3;
                            g58Var2.f10561v = 3;
                            if (r9.mo37c(g58Var2) != ap1Var) {
                                str18 = str12;
                            }
                        }
                        return ap1Var;
                    }
                    str12 = str10;
                    str13 = str9;
                    str14 = strM7661w0;
                    cb6Var3 = cb6Var2;
                    str15 = str12;
                    str16 = str13;
                    z5 = z4;
                    str17 = str14;
                    cb6Var4 = cb6Var3;
                    g58Var2.f10551l = null;
                    g58Var2.f10552m = null;
                    g58Var2.f10553n = null;
                    g58Var2.f10554o = null;
                    g58Var2.f10555p = null;
                    g58Var2.f10556q = null;
                    g58Var2.f10557r = z5;
                    g58Var2.f10558s = j3;
                    g58Var2.f10561v = 4;
                    long j4 = j3;
                    String str22 = str15;
                    objM6571s = m6571s(str22, j4, true, new i58(this, str22, str16, str17, cb6Var4, z5, j4, null), g58Var2);
                    if (objM6571s == ap1Var) {
                        return ap1Var;
                    }
                    return objM6571s;
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = g58Var3.f10558s;
                z4 = g58Var3.f10557r;
                str14 = g58Var3.f10556q;
                cb6Var3 = g58Var3.f10555p;
                str18 = g58Var3.f10554o;
                str13 = g58Var3.f10551l;
                yy4.m12769w(obj);
                g58Var2 = g58Var3;
            }
            str15 = str18;
            z5 = z4;
            str17 = str14;
            cb6Var4 = cb6Var3;
            str16 = str13;
            g58Var2.f10551l = null;
            g58Var2.f10552m = null;
            g58Var2.f10553n = null;
            g58Var2.f10554o = null;
            g58Var2.f10555p = null;
            g58Var2.f10556q = null;
            g58Var2.f10557r = z5;
            g58Var2.f10558s = j3;
            g58Var2.f10561v = 4;
            long j5 = j3;
            String str23 = str15;
            objM6571s = m6571s(str23, j5, true, new i58(this, str23, str16, str17, cb6Var4, z5, j5, null), g58Var2);
            if (objM6571s == ap1Var) {
                return ap1Var;
            }
            return objM6571s;
        }
        yy4.m12769w(obj);
        str3 = (String) this.f19179m.getValue();
        long jLongValue = ((Number) this.f19180n.getValue()).longValue();
        if (((Boolean) w73Var.mo240b()).booleanValue()) {
            str4 = str;
            j = jLongValue;
            r16 = y73Var;
            z2 = z;
            str5 = str2;
            if (m6570r(j, str3)) {
                return new nq7(sk5.f32500i);
            }
            cb6Var = (cb6) this.f19175i.getValue();
            g58Var3.f10551l = str4;
            g58Var3.f10552m = str5;
            g58Var3.f10553n = (zo8) r16;
            g58Var3.f10554o = str3;
            g58Var3.f10555p = cb6Var;
            g58Var3.f10557r = z2;
            g58Var3.f10558s = j;
            g58Var3.f10561v = 2;
            j2 = j;
            str7 = str3;
            str8 = str5;
            objM6563j = m6563j(str4, null, str8, str7, j2, cb6Var, g58Var3);
            g58Var2 = g58Var3;
            if (objM6563j != ap1Var) {
                str9 = str4;
                obj = objM6563j;
                cb6Var2 = cb6Var;
                r9 = r16;
                str10 = str7;
                z4 = z2;
                str11 = str8;
                j3 = j2;
                qq7Var = (qq7) obj;
                if (qq7Var != null) {
                    return qq7Var;
                }
                xk7 xk7Var2 = db6.f5817a;
                if (str11 != null) {
                    strM7661w0 = nl8.m7661w0(str11, "downloaded:playlist:");
                } else {
                    strM7661w0 = null;
                }
                if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                    str12 = str10;
                    str13 = str9;
                    str14 = strM7661w0;
                    cb6Var3 = cb6Var2;
                    if (dz3.m2681n(this.f19168b, str10, str9, strM7661w0, null, cb6Var2, m6558e(), 8) == null) {
                        g58Var2.f10551l = str13;
                        g58Var2.f10552m = null;
                        g58Var2.f10553n = null;
                        g58Var2.f10554o = str12;
                        g58Var2.f10555p = cb6Var3;
                        g58Var2.f10556q = str14;
                        g58Var2.f10557r = z4;
                        g58Var2.f10558s = j3;
                        g58Var2.f10561v = 3;
                        if (r9.mo37c(g58Var2) != ap1Var) {
                            str18 = str12;
                            str15 = str18;
                            z5 = z4;
                            str17 = str14;
                            cb6Var4 = cb6Var3;
                            str16 = str13;
                            g58Var2.f10551l = null;
                            g58Var2.f10552m = null;
                            g58Var2.f10553n = null;
                            g58Var2.f10554o = null;
                            g58Var2.f10555p = null;
                            g58Var2.f10556q = null;
                            g58Var2.f10557r = z5;
                            g58Var2.f10558s = j3;
                            g58Var2.f10561v = 4;
                            long j6 = j3;
                            String str24 = str15;
                            objM6571s = m6571s(str24, j6, true, new i58(this, str24, str16, str17, cb6Var4, z5, j6, null), g58Var2);
                            if (objM6571s == ap1Var) {
                                return objM6571s;
                            }
                        }
                    }
                } else {
                    str12 = str10;
                    str13 = str9;
                    str14 = strM7661w0;
                    cb6Var3 = cb6Var2;
                }
                str15 = str12;
                str16 = str13;
                z5 = z4;
                str17 = str14;
                cb6Var4 = cb6Var3;
                g58Var2.f10551l = null;
                g58Var2.f10552m = null;
                g58Var2.f10553n = null;
                g58Var2.f10554o = null;
                g58Var2.f10555p = null;
                g58Var2.f10556q = null;
                g58Var2.f10557r = z5;
                g58Var2.f10558s = j3;
                g58Var2.f10561v = 4;
                long j7 = j3;
                String str25 = str15;
                objM6571s = m6571s(str25, j7, true, new i58(this, str25, str16, str17, cb6Var4, z5, j7, null), g58Var2);
                if (objM6571s == ap1Var) {
                    return objM6571s;
                }
            }
        } else {
            g58Var3.f10551l = str;
            g58Var3.f10552m = str2;
            g58Var3.f10553n = (zo8) y73Var;
            g58Var3.f10554o = str3;
            g58Var3.f10557r = z;
            g58Var3.f10558s = jLongValue;
            g58Var3.f10561v = 1;
            if (this.f19176j.mo37c(g58Var3) != ap1Var) {
                str6 = str;
                j = jLongValue;
                z3 = z;
                str5 = str2;
                r8 = y73Var;
            }
        }
        return ap1Var;
        r16 = r8;
        str4 = str6;
        z2 = z3;
        if (m6570r(j, str3)) {
            return new nq7(sk5.f32500i);
        }
        cb6Var = (cb6) this.f19175i.getValue();
        g58Var3.f10551l = str4;
        g58Var3.f10552m = str5;
        g58Var3.f10553n = (zo8) r16;
        g58Var3.f10554o = str3;
        g58Var3.f10555p = cb6Var;
        g58Var3.f10557r = z2;
        g58Var3.f10558s = j;
        g58Var3.f10561v = 2;
        j2 = j;
        str7 = str3;
        str8 = str5;
        objM6563j = m6563j(str4, null, str8, str7, j2, cb6Var, g58Var3);
        g58Var2 = g58Var3;
        if (objM6563j != ap1Var) {
            str9 = str4;
            obj = objM6563j;
            cb6Var2 = cb6Var;
            r9 = r16;
            str10 = str7;
            z4 = z2;
            str11 = str8;
            j3 = j2;
            qq7Var = (qq7) obj;
            if (qq7Var != null) {
                return qq7Var;
            }
            xk7 xk7Var3 = db6.f5817a;
            if (str11 != null) {
                strM7661w0 = nl8.m7661w0(str11, "downloaded:playlist:");
            } else {
                strM7661w0 = null;
            }
            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                str12 = str10;
                str13 = str9;
                str14 = strM7661w0;
                cb6Var3 = cb6Var2;
                if (dz3.m2681n(this.f19168b, str10, str9, strM7661w0, null, cb6Var2, m6558e(), 8) == null) {
                    g58Var2.f10551l = str13;
                    g58Var2.f10552m = null;
                    g58Var2.f10553n = null;
                    g58Var2.f10554o = str12;
                    g58Var2.f10555p = cb6Var3;
                    g58Var2.f10556q = str14;
                    g58Var2.f10557r = z4;
                    g58Var2.f10558s = j3;
                    g58Var2.f10561v = 3;
                    if (r9.mo37c(g58Var2) != ap1Var) {
                        str18 = str12;
                        str15 = str18;
                        z5 = z4;
                        str17 = str14;
                        cb6Var4 = cb6Var3;
                        str16 = str13;
                        g58Var2.f10551l = null;
                        g58Var2.f10552m = null;
                        g58Var2.f10553n = null;
                        g58Var2.f10554o = null;
                        g58Var2.f10555p = null;
                        g58Var2.f10556q = null;
                        g58Var2.f10557r = z5;
                        g58Var2.f10558s = j3;
                        g58Var2.f10561v = 4;
                        long j8 = j3;
                        String str26 = str15;
                        objM6571s = m6571s(str26, j8, true, new i58(this, str26, str16, str17, cb6Var4, z5, j8, null), g58Var2);
                        if (objM6571s == ap1Var) {
                            return objM6571s;
                        }
                    }
                }
            } else {
                str12 = str10;
                str13 = str9;
                str14 = strM7661w0;
                cb6Var3 = cb6Var2;
            }
            str15 = str12;
            str16 = str13;
            z5 = z4;
            str17 = str14;
            cb6Var4 = cb6Var3;
            g58Var2.f10551l = null;
            g58Var2.f10552m = null;
            g58Var2.f10553n = null;
            g58Var2.f10554o = null;
            g58Var2.f10555p = null;
            g58Var2.f10556q = null;
            g58Var2.f10557r = z5;
            g58Var2.f10558s = j3;
            g58Var2.f10561v = 4;
            long j9 = j3;
            String str27 = str15;
            objM6571s = m6571s(str27, j9, true, new i58(this, str27, str16, str17, cb6Var4, z5, j9, null), g58Var2);
            if (objM6571s == ap1Var) {
                return objM6571s;
            }
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: p */
    public final Object m6568p(String str, String str2, e19 e19Var, pn1 pn1Var) {
        h58 h58Var;
        h58 h58Var2;
        long j;
        String str3;
        String str4;
        String str5;
        e19 e19Var2;
        if (pn1Var instanceof h58) {
            h58Var = (h58) pn1Var;
            int i = h58Var.f12215s;
            if ((i & Integer.MIN_VALUE) != 0) {
                h58Var.f12215s = i - Integer.MIN_VALUE;
            } else {
                h58Var = new h58(this, pn1Var);
            }
        } else {
            h58Var = new h58(this, pn1Var);
        }
        h58 h58Var3 = h58Var;
        Object obj = h58Var3.f12213q;
        int i2 = h58Var3.f12215s;
        int i3 = 1;
        nn1 nn1Var = null;
        Object obj2 = ap1.f1423i;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    long j2 = h58Var3.f12212p;
                    String str6 = h58Var3.f12211o;
                    String str7 = h58Var3.f12210n;
                    e19 e19Var3 = h58Var3.f12209m;
                    String str8 = h58Var3.f12208l;
                    yy4.m12769w(obj);
                    h58Var2 = h58Var3;
                    str4 = str7;
                    str5 = str6;
                    e19Var2 = e19Var3;
                    str3 = str8;
                    j = j2;
                } else if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            yy4.m12769w(obj);
            return obj;
        }
        yy4.m12769w(obj);
        String str9 = e19Var.f7041i;
        if (str9 == null) {
            h58Var3.f12208l = null;
            h58Var3.f12209m = null;
            h58Var3.f12215s = 1;
            Object objM6567n = m6567n(str, str2, false, new jc0(i3, nn1Var, (byte) 8), h58Var3);
            if (objM6567n != obj2) {
                return objM6567n;
            }
        } else {
            String str10 = (String) this.f19179m.getValue();
            if (str10 == null) {
                return new nq7(sk5.f32500i);
            }
            long jLongValue = ((Number) this.f19180n.getValue()).longValue();
            h58Var3.f12208l = str;
            h58Var3.f12209m = e19Var;
            h58Var3.f12210n = str9;
            h58Var3.f12211o = str10;
            h58Var3.f12212p = jLongValue;
            h58Var3.f12215s = 2;
            Object objM6563j = m6563j(str, str9, str2, str10, jLongValue, cb6.f4037k, h58Var3);
            h58Var2 = h58Var3;
            if (objM6563j != obj2) {
                obj = objM6563j;
                j = jLongValue;
                str3 = str;
                str4 = str9;
                str5 = str10;
                e19Var2 = e19Var;
            }
        }
        qq7 qq7Var = (qq7) obj;
        if (qq7Var != null) {
            return qq7Var;
        }
        m83 zv6Var = new zv6(this, str5, str3, e19Var2, str4, j, null);
        String str11 = str5;
        long j3 = j;
        h58Var2.f12208l = null;
        h58Var2.f12209m = null;
        h58Var2.f12210n = null;
        h58Var2.f12211o = null;
        h58Var2.f12212p = j3;
        h58Var2.f12215s = 3;
        Object objM6571s = m6571s(str11, j3, false, zv6Var, h58Var2);
        return objM6571s == obj2 ? obj2 : objM6571s;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01de  */
    /* JADX WARN: Code duplicated, block: B:132:0x0208  */
    /* JADX WARN: Code duplicated, block: B:139:0x0223  */
    /* JADX WARN: Code duplicated, block: B:141:0x0228  */
    /* JADX WARN: Code duplicated, block: B:143:0x022c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0231  */
    /* JADX WARN: Code duplicated, block: B:146:0x0235  */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100 A[Catch: Exception -> 0x016e, m48 -> 0x0170, IOException -> 0x0172, m58 -> 0x0174, qa1 -> 0x0176, kd0 -> 0x0178, CancellationException -> 0x0242, TRY_LEAVE, TryCatch #21 {CancellationException -> 0x0242, blocks: (B:20:0x0060, B:71:0x0145, B:97:0x0180, B:23:0x006d, B:61:0x0117, B:39:0x0098, B:56:0x00f4, B:58:0x0100, B:68:0x012c, B:49:0x00ce, B:51:0x00d8, B:53:0x00de, B:95:0x017a), top: B:154:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:68:0x012c A[Catch: Exception -> 0x016e, m48 -> 0x0170, IOException -> 0x0172, m58 -> 0x0174, qa1 -> 0x0176, kd0 -> 0x0178, CancellationException -> 0x0242, TRY_ENTER, TRY_LEAVE, TryCatch #21 {CancellationException -> 0x0242, blocks: (B:20:0x0060, B:71:0x0145, B:97:0x0180, B:23:0x006d, B:61:0x0117, B:39:0x0098, B:56:0x00f4, B:58:0x0100, B:68:0x012c, B:49:0x00ce, B:51:0x00d8, B:53:0x00de, B:95:0x017a), top: B:154:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0140  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: q */
    public final Object m6569q(m83 m83Var, y73 y73Var, y73 y73Var2, pn1 pn1Var) {
        j58 j58Var;
        long jLongValue;
        String str;
        Object objMo37c;
        long j;
        y73 y73Var3;
        long j2;
        v02 v02Var;
        Object objM6409a;
        v02 v02Var2;
        y73 y73Var4;
        qq7 nq7Var;
        y73 y73Var5;
        String str2;
        String message;
        qq7 nq7Var2;
        y73 y73Var6 = y73Var2;
        if (pn1Var instanceof j58) {
            j58Var = (j58) pn1Var;
            int i = j58Var.f15750t;
            if ((i & Integer.MIN_VALUE) != 0) {
                j58Var.f15750t = i - Integer.MIN_VALUE;
            } else {
                j58Var = new j58(this, pn1Var);
            }
        } else {
            j58Var = new j58(this, pn1Var);
        }
        Object objMo5o = j58Var.f15748r;
        int i2 = j58Var.f15750t;
        qk5 qk5Var = qk5.f28926i;
        sk5 sk5Var = sk5.f32500i;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo5o);
                String str3 = (String) this.f19179m.getValue();
                if (str3 == null) {
                    return y73Var6.mo37c(sk5Var);
                }
                jLongValue = ((Number) this.f19180n.getValue()).longValue();
                if (((Boolean) this.f19173g.mo240b()).booleanValue()) {
                    return y73Var6.mo37c(qk5Var);
                }
                try {
                    Object obj2 = (String) this.f19178l.mo37c(str3);
                    if (obj2 != null && !m6570r(jLongValue, str3)) {
                        j58Var.f15742l = y73Var;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str3;
                        j58Var.f15747q = jLongValue;
                        j58Var.f15750t = 1;
                        objMo5o = m83Var.mo5o(obj2, j58Var);
                        if (objMo5o != obj) {
                            str = str3;
                            y73Var3 = y73Var;
                            v02Var = (v02) objMo5o;
                            if (v02Var.m10861e().f9762i == 200) {
                                j58Var.f15742l = null;
                                j58Var.f15743m = y73Var6;
                                j58Var.f15744n = str;
                                j58Var.f15745o = null;
                                j58Var.f15746p = y73Var3;
                                j58Var.f15747q = jLongValue;
                                j58Var.f15750t = 2;
                                objMo5o = kf2.m6230j(v02Var, z81.f43002a, j58Var);
                                if (objMo5o != obj) {
                                    j = jLongValue;
                                    objMo37c = y73Var3.mo37c(objMo5o);
                                }
                            } else {
                                j58Var.f15742l = null;
                                j58Var.f15743m = y73Var6;
                                j58Var.f15744n = str;
                                j58Var.f15745o = v02Var;
                                j58Var.f15746p = y73Var6;
                                j58Var.f15747q = jLongValue;
                                j58Var.f15750t = 3;
                                objM6409a = AbstractC0405kw.m6409a(v02Var, null, j58Var);
                                if (objM6409a != obj) {
                                    v02Var2 = v02Var;
                                    objMo5o = objM6409a;
                                    j = jLongValue;
                                    y73Var4 = y73Var6;
                                    objMo37c = y73Var6.mo37c(pk5.m8441e((pk5) objMo5o, null, db6.m2291b(v02Var2), null, 11));
                                    y73Var6 = y73Var4;
                                }
                            }
                        }
                        return obj;
                    }
                    objMo37c = y73Var6.mo37c(sk5Var);
                    str = str3;
                    j = jLongValue;
                    nq7Var = new pq7(objMo37c);
                } catch (kd0 e) {
                    e = e;
                    str = str3;
                    j = jLongValue;
                    nq7Var = new nq7(e.f17620i);
                } catch (IOException unused) {
                    str = str3;
                    j = jLongValue;
                    nq7Var = new nq7(qk5Var);
                } catch (m48 e2) {
                    e = e2;
                    str = str3;
                    j = jLongValue;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e3) {
                    e = e3;
                    str = str3;
                    j2 = jLongValue;
                    j58Var.f15742l = null;
                    j58Var.f15743m = y73Var6;
                    j58Var.f15744n = str;
                    j58Var.f15745o = null;
                    j58Var.f15746p = null;
                    j58Var.f15747q = j2;
                    j58Var.f15750t = 5;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                    if (objMo5o != obj) {
                        y73Var5 = y73Var6;
                        str2 = str;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                        str = str2;
                        y73Var6 = y73Var5;
                        j = j2;
                        nq7Var = nq7Var2;
                        if (m6570r(j, str)) {
                            return y73Var6.mo37c(sk5Var);
                        }
                        if (nq7Var instanceof pq7) {
                            return ((pq7) nq7Var).f27693a;
                        }
                        if (nq7Var instanceof nq7) {
                            return y73Var6.mo37c(((nq7) nq7Var).f24238a);
                        }
                        fr2.m3615n();
                        return null;
                    }
                } catch (qa1 e4) {
                    e = e4;
                    str = str3;
                    j2 = jLongValue;
                    j58Var.f15742l = null;
                    j58Var.f15743m = y73Var6;
                    j58Var.f15744n = str;
                    j58Var.f15745o = null;
                    j58Var.f15746p = null;
                    j58Var.f15747q = j2;
                    j58Var.f15750t = 4;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                    if (objMo5o != obj) {
                        y73Var5 = y73Var6;
                        str2 = str;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                        str = str2;
                        y73Var6 = y73Var5;
                        j = j2;
                        nq7Var = nq7Var2;
                        if (m6570r(j, str)) {
                            return y73Var6.mo37c(sk5Var);
                        }
                        if (nq7Var instanceof pq7) {
                            return ((pq7) nq7Var).f27693a;
                        }
                        if (nq7Var instanceof nq7) {
                            return y73Var6.mo37c(((nq7) nq7Var).f24238a);
                        }
                        fr2.m3615n();
                        return null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = str3;
                    j = jLongValue;
                    nq7Var = new nq7(new tk5(e));
                }
            } else {
                if (i2 == 1) {
                    jLongValue = j58Var.f15747q;
                    str = j58Var.f15744n;
                    y73Var6 = j58Var.f15743m;
                    y73Var3 = j58Var.f15742l;
                    try {
                        yy4.m12769w(objMo5o);
                        v02Var = (v02) objMo5o;
                        if (v02Var.m10861e().f9762i == 200) {
                            j58Var.f15742l = null;
                            j58Var.f15743m = y73Var6;
                            j58Var.f15744n = str;
                            j58Var.f15745o = null;
                            j58Var.f15746p = y73Var3;
                            j58Var.f15747q = jLongValue;
                            j58Var.f15750t = 2;
                            objMo5o = kf2.m6230j(v02Var, z81.f43002a, j58Var);
                            if (objMo5o != obj) {
                                j = jLongValue;
                                objMo37c = y73Var3.mo37c(objMo5o);
                                nq7Var = new pq7(objMo37c);
                            }
                        } else {
                            j58Var.f15742l = null;
                            j58Var.f15743m = y73Var6;
                            j58Var.f15744n = str;
                            j58Var.f15745o = v02Var;
                            j58Var.f15746p = y73Var6;
                            j58Var.f15747q = jLongValue;
                            j58Var.f15750t = 3;
                            objM6409a = AbstractC0405kw.m6409a(v02Var, null, j58Var);
                            if (objM6409a != obj) {
                                v02Var2 = v02Var;
                                objMo5o = objM6409a;
                                j = jLongValue;
                                y73Var4 = y73Var6;
                                objMo37c = y73Var6.mo37c(pk5.m8441e((pk5) objMo5o, null, db6.m2291b(v02Var2), null, 11));
                                y73Var6 = y73Var4;
                                nq7Var = new pq7(objMo37c);
                            }
                        }
                    } catch (kd0 e6) {
                        e = e6;
                        j = jLongValue;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused2) {
                        j = jLongValue;
                        nq7Var = new nq7(qk5Var);
                    } catch (m48 e7) {
                        e = e7;
                        j = jLongValue;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e8) {
                        e = e8;
                        j2 = jLongValue;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 5;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                            if (m6570r(j, str)) {
                                return y73Var6.mo37c(sk5Var);
                            }
                            if (nq7Var instanceof pq7) {
                                return ((pq7) nq7Var).f27693a;
                            }
                            if (nq7Var instanceof nq7) {
                                return y73Var6.mo37c(((nq7) nq7Var).f24238a);
                            }
                            fr2.m3615n();
                            return null;
                        }
                    } catch (qa1 e9) {
                        e = e9;
                        j2 = jLongValue;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 4;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                            if (m6570r(j, str)) {
                                return y73Var6.mo37c(sk5Var);
                            }
                            if (nq7Var instanceof pq7) {
                                return ((pq7) nq7Var).f27693a;
                            }
                            if (nq7Var instanceof nq7) {
                                return y73Var6.mo37c(((nq7) nq7Var).f24238a);
                            }
                            fr2.m3615n();
                            return null;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        j = jLongValue;
                        nq7Var = new nq7(new tk5(e));
                    }
                    return obj;
                }
                if (i2 == 2) {
                    j = j58Var.f15747q;
                    y73 y73Var7 = j58Var.f15746p;
                    str = j58Var.f15744n;
                    y73 y73Var8 = j58Var.f15743m;
                    try {
                        yy4.m12769w(objMo5o);
                        y73Var3 = y73Var7;
                        y73Var6 = y73Var8;
                        try {
                            objMo37c = y73Var3.mo37c(objMo5o);
                            nq7Var = new pq7(objMo37c);
                        } catch (kd0 e11) {
                            e = e11;
                            nq7Var = new nq7(e.f17620i);
                        } catch (IOException unused3) {
                            nq7Var = new nq7(qk5Var);
                        } catch (m48 e12) {
                            e = e12;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Unknown serialization error";
                            }
                            nq7Var = new nq7(new rk5(message));
                        } catch (m58 e13) {
                            e = e13;
                            j2 = j;
                            j58Var.f15742l = null;
                            j58Var.f15743m = y73Var6;
                            j58Var.f15744n = str;
                            j58Var.f15745o = null;
                            j58Var.f15746p = null;
                            j58Var.f15747q = j2;
                            j58Var.f15750t = 5;
                            objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                            if (objMo5o != obj) {
                                y73Var5 = y73Var6;
                                str2 = str;
                                nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                                str = str2;
                                y73Var6 = y73Var5;
                                j = j2;
                                nq7Var = nq7Var2;
                            }
                            return obj;
                        } catch (qa1 e14) {
                            e = e14;
                            j2 = j;
                            j58Var.f15742l = null;
                            j58Var.f15743m = y73Var6;
                            j58Var.f15744n = str;
                            j58Var.f15745o = null;
                            j58Var.f15746p = null;
                            j58Var.f15747q = j2;
                            j58Var.f15750t = 4;
                            objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                            if (objMo5o != obj) {
                                y73Var5 = y73Var6;
                                str2 = str;
                                nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                                str = str2;
                                y73Var6 = y73Var5;
                                j = j2;
                                nq7Var = nq7Var2;
                            }
                            return obj;
                        } catch (Exception e15) {
                            e = e15;
                            nq7Var = new nq7(new tk5(e));
                        }
                    } catch (kd0 e16) {
                        e = e16;
                        y73Var6 = y73Var8;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused4) {
                        y73Var6 = y73Var8;
                        nq7Var = new nq7(qk5Var);
                    } catch (m48 e17) {
                        e = e17;
                        y73Var6 = y73Var8;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e18) {
                        e = e18;
                        y73Var6 = y73Var8;
                        j2 = j;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 5;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                        }
                        return obj;
                    } catch (qa1 e19) {
                        e = e19;
                        y73Var6 = y73Var8;
                        j2 = j;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 4;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                        }
                        return obj;
                    } catch (Exception e20) {
                        e = e20;
                        y73Var6 = y73Var8;
                        nq7Var = new nq7(new tk5(e));
                    }
                } else if (i2 == 3) {
                    j = j58Var.f15747q;
                    y73Var6 = j58Var.f15746p;
                    v02Var2 = j58Var.f15745o;
                    str = j58Var.f15744n;
                    y73Var4 = j58Var.f15743m;
                    try {
                        yy4.m12769w(objMo5o);
                        objMo37c = y73Var6.mo37c(pk5.m8441e((pk5) objMo5o, null, db6.m2291b(v02Var2), null, 11));
                        y73Var6 = y73Var4;
                        nq7Var = new pq7(objMo37c);
                    } catch (kd0 e21) {
                        e = e21;
                        y73Var6 = y73Var4;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused5) {
                        y73Var6 = y73Var4;
                        nq7Var = new nq7(qk5Var);
                    } catch (m48 e22) {
                        e = e22;
                        y73Var6 = y73Var4;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e23) {
                        e = e23;
                        j2 = j;
                        y73Var6 = y73Var4;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 5;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                        }
                        return obj;
                    } catch (qa1 e24) {
                        e = e24;
                        j2 = j;
                        y73Var6 = y73Var4;
                        j58Var.f15742l = null;
                        j58Var.f15743m = y73Var6;
                        j58Var.f15744n = str;
                        j58Var.f15745o = null;
                        j58Var.f15746p = null;
                        j58Var.f15747q = j2;
                        j58Var.f15750t = 4;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, j58Var);
                        if (objMo5o != obj) {
                            y73Var5 = y73Var6;
                            str2 = str;
                            nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                            str = str2;
                            y73Var6 = y73Var5;
                            j = j2;
                            nq7Var = nq7Var2;
                        }
                        return obj;
                    } catch (Exception e25) {
                        e = e25;
                        y73Var6 = y73Var4;
                        nq7Var = new nq7(new tk5(e));
                    }
                } else if (i2 == 4) {
                    j2 = j58Var.f15747q;
                    str2 = j58Var.f15744n;
                    y73Var5 = j58Var.f15743m;
                    yy4.m12769w(objMo5o);
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                    str = str2;
                    y73Var6 = y73Var5;
                    j = j2;
                    nq7Var = nq7Var2;
                } else {
                    if (i2 != 5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = j58Var.f15747q;
                    str2 = j58Var.f15744n;
                    y73Var5 = j58Var.f15743m;
                    yy4.m12769w(objMo5o);
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo5o);
                    str = str2;
                    y73Var6 = y73Var5;
                    j = j2;
                    nq7Var = nq7Var2;
                }
            }
            if (m6570r(j, str)) {
                return y73Var6.mo37c(sk5Var);
            }
            if (nq7Var instanceof pq7) {
                return ((pq7) nq7Var).f27693a;
            }
            if (nq7Var instanceof nq7) {
                return y73Var6.mo37c(((nq7) nq7Var).f24238a);
            }
            fr2.m3615n();
            return null;
        } catch (CancellationException e26) {
            throw e26;
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6570r(long j, String str) {
        return (z14.m12812k(this.f19179m.getValue(), str) && ((Number) this.f19180n.getValue()).longValue() == j) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0095 -> B:28:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: s */
    public final java.lang.Object m6571s(java.lang.String r20, long r21, boolean r23, p000.m83 r24, p000.pn1 r25) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l58.m6571s(java.lang.String, long, boolean, m83, pn1):java.lang.Object");
    }
}
