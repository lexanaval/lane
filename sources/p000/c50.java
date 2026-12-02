package p000;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c50 {

    /* JADX INFO: renamed from: a */
    public final tx9 f3712a;

    /* JADX INFO: renamed from: b */
    public final id0 f3713b;

    /* JADX INFO: renamed from: c */
    public final ig9 f3714c;

    /* JADX INFO: renamed from: f */
    public String f3717f;

    /* JADX INFO: renamed from: h */
    public final qe7 f3719h;

    /* JADX INFO: renamed from: d */
    public final xf5 f3715d = new xf5();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f3716e = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public long f3718g = -1;

    public c50(tx9 tx9Var, id0 id0Var, ig9 ig9Var) {
        this.f3712a = tx9Var;
        this.f3713b = id0Var;
        this.f3714c = ig9Var;
        this.f3719h = ig9Var.f14557g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1575a(String str, pn1 pn1Var) {
        v40 v40Var;
        xf5 xf5Var;
        u40 u40Var;
        if (pn1Var instanceof v40) {
            v40Var = (v40) pn1Var;
            int i = v40Var.f36522p;
            if ((i & Integer.MIN_VALUE) != 0) {
                v40Var.f36522p = i - Integer.MIN_VALUE;
            } else {
                v40Var = new v40(this, pn1Var);
            }
        } else {
            v40Var = new v40(this, pn1Var);
        }
        Object obj = v40Var.f36520n;
        int i2 = v40Var.f36522p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            v40Var.f36518l = str;
            xf5Var = this.f3715d;
            v40Var.f36519m = xf5Var;
            v40Var.f36522p = 1;
            Object objMo11012f = xf5Var.mo11012f(v40Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = v40Var.f36519m;
            String str2 = v40Var.f36518l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            return (!m1576b() || (u40Var = (u40) this.f3716e.get(str)) == null) ? null : u40Var.f35070a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1576b() {
        id0 id0Var = this.f3713b;
        String strM5004m = id0Var.m5004m();
        long jM5005n = id0Var.m5005n();
        if (!z14.m12812k(strM5004m, this.f3717f) || jM5005n != this.f3718g) {
            this.f3716e.clear();
            this.f3717f = strM5004m;
            this.f3718g = jM5005n;
        }
        return (strM5004m == null || id0Var.f14301A) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m1577c(fb4 fb4Var, pn1 pn1Var) {
        w40 w40Var;
        if (pn1Var instanceof w40) {
            w40Var = (w40) pn1Var;
            int i = w40Var.f38098o;
            if ((i & Integer.MIN_VALUE) != 0) {
                w40Var.f38098o = i - Integer.MIN_VALUE;
            } else {
                w40Var = new w40(this, pn1Var);
            }
        } else {
            w40Var = new w40(this, pn1Var);
        }
        Object objM7612c = w40Var.f38096m;
        int i2 = w40Var.f38098o;
        boolean z = false;
        if (i2 == 0) {
            yy4.m12769w(objM7612c);
            w40Var.f38095l = fb4Var;
            w40Var.f38098o = 1;
            objM7612c = this.f3714c.f14560j.m7612c(false, w40Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7612c == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb4Var = w40Var.f38095l;
            yy4.m12769w(objM7612c);
        }
        qq7 qq7Var = (qq7) objM7612c;
        if (!(qq7Var instanceof pq7)) {
            if (qq7Var instanceof nq7) {
                return qq7Var;
            }
            fr2.m3615n();
            return null;
        }
        zl4 zl4Var = (zl4) ((pq7) qq7Var).f27693a;
        zl4Var.getClass();
        fb4Var.getClass();
        List list = zl4Var.f43537a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (e65.m2777H((ul4) it.next(), fb4Var)) {
                    z = true;
                    break;
                }
            }
        }
        return new pq7(Boolean.valueOf(z));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12921. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m1578d(java.lang.String r29, boolean r30, p000.nn1 r31) {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c50.m1578d(java.lang.String, boolean, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:90:0x0191  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a2  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r7 != r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        if (r7 != r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c7, code lost:
    
        if (r7 != r4) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0115, code lost:
    
        if (r7 != r4) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r10v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1579e(p000.v02 r8, int r9, int r10, p000.nn1 r11) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c50.m1579e(v02, int, int, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:104:0x01da  */
    /* JADX WARN: Code duplicated, block: B:107:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194  */
    /* JADX WARN: Code duplicated, block: B:93:0x0198  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0158, code lost:
    
        if (r0 != r15) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0178, code lost:
    
        if (r0 != r15) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ad, code lost:
    
        if (r0 == r15) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r17v0, types: [c50] */
    /* JADX WARN: Type inference failed for: r19v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1580f(int r18, int r19, p000.pn1 r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c50.m1580f(int, int, pn1, java.lang.String):java.lang.Object");
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1581g(long j, String str) {
        id0 id0Var = this.f3713b;
        return z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j && !id0Var.f14301A;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c7, code lost:
    
        if (r14 != r8) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e1, code lost:
    
        if (r14 == r8) goto L60;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1582h(java.lang.String r12, java.lang.String r13, p000.nn1 r14) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c50.m1582h(java.lang.String, java.lang.String, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: i */
    public final Object m1583i(fb4 fb4Var, boolean z, pn1 pn1Var) {
        b50 b50Var;
        String strM5004m;
        sk5 sk5Var;
        long jM5005n;
        String str;
        String str2;
        Object nq7Var;
        fb4 fb4Var2;
        boolean z2;
        long j;
        String message;
        long j2;
        nq7 nq7Var2;
        String str3;
        long j3;
        fb4 fb4Var3 = fb4Var;
        boolean z3 = z;
        if (pn1Var instanceof b50) {
            b50Var = (b50) pn1Var;
            int i = b50Var.f2087r;
            if ((i & Integer.MIN_VALUE) != 0) {
                b50Var.f2087r = i - Integer.MIN_VALUE;
            } else {
                b50Var = new b50(this, pn1Var);
            }
        } else {
            b50Var = new b50(this, pn1Var);
        }
        b50 b50Var2 = b50Var;
        Object objM10458I1 = b50Var2.f2085p;
        int i2 = b50Var2.f2087r;
        sk5 sk5Var2 = sk5.f32500i;
        id0 id0Var = this.f3713b;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM10458I1);
                strM5004m = id0Var.m5004m();
                if (strM5004m == null) {
                    return new nq7(sk5Var2);
                }
                sk5Var = sk5Var2;
                jM5005n = id0Var.m5005n();
                try {
                    String strM6760m = ld0.m6760m(id0Var, strM5004m);
                    tx9 tx9Var = this.f3712a;
                    if (z3) {
                        String str4 = fb4Var3.f9151b;
                        b50Var2.f2081l = fb4Var3;
                        b50Var2.f2082m = strM5004m;
                        b50Var2.f2083n = z3;
                        b50Var2.f2084o = jM5005n;
                        b50Var2.f2087r = 1;
                        objM10458I1 = tx9Var.m10453H(str4, strM6760m, b50Var2);
                        if (objM10458I1 == ap1Var) {
                            return ap1Var;
                        }
                        str = strM5004m;
                        nq7Var = new pq7((v02) objM10458I1);
                        j2 = jM5005n;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    String str5 = fb4Var3.f9151b;
                    b50Var2.f2081l = fb4Var3;
                    b50Var2.f2082m = strM5004m;
                    b50Var2.f2083n = z3;
                    b50Var2.f2084o = jM5005n;
                    b50Var2.f2087r = 2;
                    objM10458I1 = tx9Var.m10458I1(str5, strM6760m, b50Var2);
                    if (objM10458I1 != ap1Var) {
                        str = strM5004m;
                        nq7Var = new pq7((v02) objM10458I1);
                        j2 = jM5005n;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    return ap1Var;
                } catch (kd0 e) {
                    e = e;
                    str = strM5004m;
                    nq7Var = new nq7(e.f17620i);
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (IOException unused) {
                    str = strM5004m;
                    nq7Var = new nq7(qk5.f28926i);
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (m48 e2) {
                    e = e2;
                    str = strM5004m;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (m58 e3) {
                    e = e3;
                    b50Var2.f2081l = fb4Var3;
                    b50Var2.f2082m = strM5004m;
                    b50Var2.f2083n = z3;
                    b50Var2.f2084o = jM5005n;
                    b50Var2.f2087r = 4;
                    objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                    if (objM10458I1 != ap1Var) {
                        fb4Var2 = fb4Var3;
                        str2 = strM5004m;
                        z2 = z3;
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                        long j4 = j;
                        z3 = z2;
                        fb4Var3 = fb4Var2;
                        nq7Var = nq7Var2;
                        str = str2;
                        j2 = j4;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    return ap1Var;
                } catch (qa1 e4) {
                    e = e4;
                    str2 = strM5004m;
                    b50Var2.f2081l = fb4Var3;
                    b50Var2.f2082m = str2;
                    b50Var2.f2083n = z3;
                    b50Var2.f2084o = jM5005n;
                    b50Var2.f2087r = 3;
                    objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                    if (objM10458I1 != ap1Var) {
                        fb4Var2 = fb4Var3;
                        z2 = z3;
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                        long j5 = j;
                        z3 = z2;
                        fb4Var3 = fb4Var2;
                        nq7Var = nq7Var2;
                        str = str2;
                        j2 = j5;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    return ap1Var;
                } catch (Exception e5) {
                    e = e5;
                    str = strM5004m;
                    nq7Var = new nq7(new tk5(e));
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                }
            }
            if (i2 == 1 || i2 == 2) {
                long j6 = b50Var2.f2084o;
                boolean z4 = b50Var2.f2083n;
                str = b50Var2.f2082m;
                fb4 fb4Var4 = b50Var2.f2081l;
                try {
                    yy4.m12769w(objM10458I1);
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    try {
                        nq7Var = new pq7((v02) objM10458I1);
                    } catch (kd0 e6) {
                        e = e6;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused2) {
                        nq7Var = new nq7(qk5.f28926i);
                    } catch (m48 e7) {
                        e = e7;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e8) {
                        e = e8;
                        strM5004m = str;
                        b50Var2.f2081l = fb4Var3;
                        b50Var2.f2082m = strM5004m;
                        b50Var2.f2083n = z3;
                        b50Var2.f2084o = jM5005n;
                        b50Var2.f2087r = 4;
                        objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                        if (objM10458I1 != ap1Var) {
                            fb4Var2 = fb4Var3;
                            str2 = strM5004m;
                            z2 = z3;
                            j = jM5005n;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                            long j7 = j;
                            z3 = z2;
                            fb4Var3 = fb4Var2;
                            nq7Var = nq7Var2;
                            str = str2;
                            j2 = j7;
                            if (z14.m12812k(id0Var.m5004m(), str)) {
                            }
                            return new nq7(sk5Var);
                        }
                        return ap1Var;
                    } catch (qa1 e9) {
                        e = e9;
                        str2 = str;
                        b50Var2.f2081l = fb4Var3;
                        b50Var2.f2082m = str2;
                        b50Var2.f2083n = z3;
                        b50Var2.f2084o = jM5005n;
                        b50Var2.f2087r = 3;
                        objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                        if (objM10458I1 != ap1Var) {
                            fb4Var2 = fb4Var3;
                            z2 = z3;
                            j = jM5005n;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                            long j8 = j;
                            z3 = z2;
                            fb4Var3 = fb4Var2;
                            nq7Var = nq7Var2;
                            str = str2;
                            j2 = j8;
                            if (z14.m12812k(id0Var.m5004m(), str)) {
                            }
                            return new nq7(sk5Var);
                        }
                        return ap1Var;
                    } catch (Exception e10) {
                        e = e10;
                        nq7Var = new nq7(new tk5(e));
                    }
                } catch (kd0 e11) {
                    e = e11;
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    nq7Var = new nq7(e.f17620i);
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (IOException unused3) {
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    nq7Var = new nq7(qk5.f28926i);
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (m48 e12) {
                    e = e12;
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                } catch (m58 e13) {
                    e = e13;
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    strM5004m = str;
                    fb4Var3 = fb4Var4;
                    b50Var2.f2081l = fb4Var3;
                    b50Var2.f2082m = strM5004m;
                    b50Var2.f2083n = z3;
                    b50Var2.f2084o = jM5005n;
                    b50Var2.f2087r = 4;
                    objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                    if (objM10458I1 != ap1Var) {
                        fb4Var2 = fb4Var3;
                        str2 = strM5004m;
                        z2 = z3;
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                        long j9 = j;
                        z3 = z2;
                        fb4Var3 = fb4Var2;
                        nq7Var = nq7Var2;
                        str = str2;
                        j2 = j9;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    return ap1Var;
                } catch (qa1 e14) {
                    e = e14;
                    str2 = str;
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    b50Var2.f2081l = fb4Var3;
                    b50Var2.f2082m = str2;
                    b50Var2.f2083n = z3;
                    b50Var2.f2084o = jM5005n;
                    b50Var2.f2087r = 3;
                    objM10458I1 = AbstractC0405kw.m6409a(e.f13224i, null, b50Var2);
                    if (objM10458I1 != ap1Var) {
                        fb4Var2 = fb4Var3;
                        z2 = z3;
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                        long j10 = j;
                        z3 = z2;
                        fb4Var3 = fb4Var2;
                        nq7Var = nq7Var2;
                        str = str2;
                        j2 = j10;
                        if (z14.m12812k(id0Var.m5004m(), str)) {
                        }
                        return new nq7(sk5Var);
                    }
                    return ap1Var;
                } catch (Exception e15) {
                    e = e15;
                    sk5Var = sk5Var2;
                    jM5005n = j6;
                    z3 = z4;
                    fb4Var3 = fb4Var4;
                    nq7Var = new nq7(new tk5(e));
                    j2 = jM5005n;
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                    }
                    return new nq7(sk5Var);
                }
                j2 = jM5005n;
                if (z14.m12812k(id0Var.m5004m(), str) || id0Var.m5005n() != j2) {
                    return new nq7(sk5Var);
                }
                if (nq7Var instanceof nq7) {
                    return nq7Var;
                }
                if (!(nq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                v02 v02Var = (v02) ((pq7) nq7Var).f27693a;
                if (!kg3.m6270E(v02Var.m10861e())) {
                    return new nq7(new pk5(v02Var.m10861e().f9762i, v02Var.m10861e().f9763j, null, null, 12));
                }
                om5 om5Var = om5.f25906j;
                String str6 = str;
                C0792vb c0792vb = new C0792vb(this, fb4Var3, z3, str6, j2, null, (byte) 3);
                b50Var2.f2081l = null;
                b50Var2.f2082m = str6;
                b50Var2.f2083n = z3;
                b50Var2.f2084o = j2;
                b50Var2.f2087r = 5;
                if (e65.m2782O(om5Var, c0792vb, b50Var2) != ap1Var) {
                    str3 = str6;
                    j3 = j2;
                }
                return ap1Var;
            }
            if (i2 == 3) {
                j = b50Var2.f2084o;
                z2 = b50Var2.f2083n;
                str2 = b50Var2.f2082m;
                fb4Var2 = b50Var2.f2081l;
                yy4.m12769w(objM10458I1);
                sk5Var = sk5Var2;
                nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                long j11 = j;
                z3 = z2;
                fb4Var3 = fb4Var2;
                nq7Var = nq7Var2;
                str = str2;
                j2 = j11;
                if (z14.m12812k(id0Var.m5004m(), str)) {
                }
                return new nq7(sk5Var);
            }
            if (i2 == 4) {
                j = b50Var2.f2084o;
                z2 = b50Var2.f2083n;
                str2 = b50Var2.f2082m;
                fb4Var2 = b50Var2.f2081l;
                yy4.m12769w(objM10458I1);
                sk5Var = sk5Var2;
                nq7Var2 = new nq7((InterfaceC0518ny) objM10458I1);
                long j12 = j;
                z3 = z2;
                fb4Var3 = fb4Var2;
                nq7Var = nq7Var2;
                str = str2;
                j2 = j12;
                if (z14.m12812k(id0Var.m5004m(), str)) {
                }
                return new nq7(sk5Var);
            }
            if (i2 != 5) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = b50Var2.f2084o;
            str3 = b50Var2.f2082m;
            yy4.m12769w(objM10458I1);
            sk5Var = sk5Var2;
            return (z14.m12812k(id0Var.m5004m(), str3) && id0Var.m5005n() == j3) ? new pq7(dc9.f5870a) : new nq7(sk5Var);
        } catch (CancellationException e16) {
            throw e16;
        }
    }
}
