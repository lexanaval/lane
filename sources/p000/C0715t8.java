package p000;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: t8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0715t8 {

    /* JADX INFO: renamed from: a */
    public final C0953zo f33500a;

    /* JADX INFO: renamed from: b */
    public final kg8 f33501b;

    /* JADX INFO: renamed from: c */
    public final w73 f33502c;

    /* JADX INFO: renamed from: d */
    public final w73 f33503d;

    /* JADX INFO: renamed from: e */
    public final m83 f33504e;

    /* JADX INFO: renamed from: f */
    public final y73 f33505f;

    /* JADX INFO: renamed from: g */
    public final kg8 f33506g;

    /* JADX INFO: renamed from: h */
    public final kg8 f33507h;

    /* JADX INFO: renamed from: i */
    public final String f33508i;

    /* JADX INFO: renamed from: j */
    public final String f33509j;

    /* JADX INFO: renamed from: k */
    public String f33510k;

    /* JADX INFO: renamed from: l */
    public final s58 f33511l;

    /* JADX INFO: renamed from: m */
    public final f11 f33512m;

    /* JADX INFO: renamed from: n */
    public final f11 f33513n;

    /* JADX INFO: renamed from: o */
    public final mg8 f33514o;

    /* JADX INFO: renamed from: p */
    public long f33515p;

    /* JADX INFO: renamed from: q */
    public xf8 f33516q;

    /* JADX INFO: renamed from: r */
    public final mg8 f33517r;

    /* JADX INFO: renamed from: s */
    public final mg8 f33518s;

    /* JADX INFO: renamed from: t */
    public final mg8 f33519t;

    /* JADX INFO: renamed from: u */
    public final se7 f33520u;

    /* JADX INFO: renamed from: v */
    public final C0197f8 f33521v;

    /* JADX INFO: renamed from: w */
    public final C0194f5 f33522w;

    /* JADX INFO: renamed from: x */
    public final boolean f33523x;

    public C0715t8(C0953zo c0953zo, vr7 vr7Var, kg8 kg8Var, se7 se7Var, kg8 kg8Var2, String str) {
        C0450m3 c0450m3 = new C0450m3((byte) 15);
        C0450m3 c0450m4 = new C0450m3((byte) 16);
        C0271h8 c0271h8 = new C0271h8(2, null, (byte) 0);
        C0856x1 c0856x1 = new C0856x1((byte) 12);
        this.f33500a = c0953zo;
        this.f33501b = kg8Var;
        this.f33502c = c0450m3;
        this.f33503d = c0450m4;
        this.f33504e = c0271h8;
        this.f33505f = c0856x1;
        this.f33506g = se7Var;
        this.f33507h = kg8Var2;
        this.f33508i = str;
        this.f33509j = (String) c0450m4.mo240b();
        s58 s58Var = new s58(vr7Var, new C0673s3(0, this, C0715t8.class, "currentOwnerKey", "currentOwnerKey()Ljava/lang/String;", 0, (byte) 2), c0450m3);
        this.f33511l = s58Var;
        this.f33512m = fy5.m3814c(-1, 6, null);
        this.f33513n = fy5.m3814c(-1, 6, null);
        this.f33514o = a25.m51e(0L);
        this.f33517r = a25.m51e(0L);
        this.f33518s = a25.m51e(new C0416l6(false, null, wn2.f38991i));
        mg8 mg8VarM51e = a25.m51e(0L);
        this.f33519t = mg8VarM51e;
        this.f33520u = ni0.m7572t(mg8VarM51e);
        this.f33521v = new C0197f8(s58Var, new C0673s3(0, this, C0715t8.class, "currentOwnerKey", "currentOwnerKey()Ljava/lang/String;", 0, (byte) 3), kg8Var, c0271h8, new C0557p(1, this, C0715t8.class, "backoff", "backoff(I)J", 0, (byte) 3), new C0234g8(this, (byte) 0), new C0673s3(0, this, C0715t8.class, "flush", "flush()V", 0, (byte) 4), c0450m3);
        C0673s3 c0673s3 = new C0673s3(0, this, C0715t8.class, "captureAdmissionIdentity", "captureAdmissionIdentity()Lcom/skiy/lane/activity/ActivityAdmissionIdentity;", 0, (byte) 1);
        C0557p c0557p = new C0557p(1, this, C0715t8.class, "backoff", "backoff(I)J", 0, (byte) 1);
        C0308i8 c0308i8 = new C0308i8(2, this, C0715t8.class, "diagnose", "diagnose(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 0);
        C0557p c0557p2 = new C0557p(1, this, C0715t8.class, "signalQueued", "signalQueued(Lcom/skiy/lane/activity/PendingActivity;)V", 0, (byte) 2);
        C0194f5 c0194f5 = new C0194f5();
        c0194f5.f8818a = s58Var;
        c0194f5.f8819b = c0673s3;
        c0194f5.f8820c = c0271h8;
        c0194f5.f8821d = c0557p;
        c0194f5.f8822e = c0308i8;
        c0194f5.f8823f = c0557p2;
        c0194f5.f8824g = c0450m3;
        c0194f5.f8825h = new xf5();
        c0194f5.f8826i = new LinkedHashMap();
        c0194f5.f8827j = fy5.m3814c(-1, 6, null);
        c0194f5.f8828k = a25.m51e(0L);
        this.f33522w = c0194f5;
        this.f33523x = true;
    }

    /* JADX INFO: renamed from: a */
    public final Object m10098a(String str, zo8 zo8Var) {
        return this.f33521v.m3320a(str, this.f33509j, zo8Var);
    }

    /* JADX INFO: renamed from: b */
    public final long m10099b(int i) {
        long jM7752k = 1000 << nv4.m7752k(i - 1, 0, 8);
        return ((Number) this.f33505f.mo37c(Long.valueOf(jM7752k))).longValue() + jM7752k;
    }

    /* JADX INFO: renamed from: c */
    public final void m10100c(xp2 xp2Var, C0785v4 c0785v4) {
        m06 m06Var = new m06(xp2Var);
        C0194f5 c0194f5 = this.f33522w;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0194f5.f8826i;
        xf5 xf5Var = (xf5) c0194f5.f8825h;
        if (xf5Var.m12124e()) {
            try {
                C0822w4 c0822w4 = new C0822w4(c0785v4, xp2Var.mo3486b());
                C0859x4 c0859x4 = (C0859x4) linkedHashMap.get(c0822w4);
                if (z14.m12812k(c0859x4 != null ? c0859x4.f39690b : null, m06Var) && !c0859x4.f39692d) {
                    linkedHashMap.remove(c0822w4);
                }
                c0194f5.m3309g();
            } finally {
                xf5Var.mo11013g(null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C0785v4 m10101d() {
        t07 t07Var;
        String strM10105h = m10105h();
        if (strM10105h == null || !((t07Var = (t07) this.f33506g.getValue()) == null || z14.m12812k(t07Var.f33184a, this.f33501b.getValue()))) {
            return null;
        }
        return new C0785v4(strM10105h, t07Var != null ? Long.valueOf(t07Var.f33185b) : null, ((Number) this.f33517r.getValue()).longValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m10102e(pn1 pn1Var) throws Throwable {
        C0343j8 c0343j8;
        if (pn1Var instanceof C0343j8) {
            c0343j8 = (C0343j8) pn1Var;
            int i = c0343j8.f15880n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0343j8.f15880n = i - Integer.MIN_VALUE;
            } else {
                c0343j8 = new C0343j8(this, pn1Var);
            }
        } else {
            c0343j8 = new C0343j8(this, pn1Var);
        }
        Object obj = c0343j8.f15878l;
        int i2 = c0343j8.f15880n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                String str = (String) this.f33501b.getValue();
                this.f33510k = str != null ? AbstractC0454m7.m7106a(str) : null;
                m10116s();
                s58 s58Var = this.f33511l;
                c0343j8.f15880n = 1;
                Object objM9628s = s58Var.m9628s(c0343j8);
                ap1 ap1Var = ap1.f1423i;
                if (objM9628s == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (IOException unused) {
            m10108k("ACTIVITY_STORAGE_UNAVAILABLE", null);
        }
        f11 f11Var = this.f33512m;
        dc9 dc9Var = dc9.f5870a;
        f11Var.mo3253d(dc9Var);
        this.f33513n.mo3253d(dc9Var);
        return dc9Var;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10103f(List list, Set set) {
        if (list.isEmpty() || list.size() >= 100) {
            return false;
        }
        long jM10112o = m10112o();
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t06 t06Var = (t06) it.next();
            m06 m06Var = t06Var instanceof m06 ? (m06) t06Var : null;
            fe9 fe9Var = m06Var != null ? m06Var.f20643a : null;
            qh7 qh7Var = fe9Var instanceof qh7 ? (qh7) fe9Var : null;
            if (qh7Var == null || !z14.m12812k(qh7Var.f28832b, this.f33509j)) {
                return false;
            }
            long j = jM10112o - qh7Var.f28833c;
            if (0 > j || j >= 2001 || set.contains(((m06) t06Var).f20643a.mo3486b())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10104g(xp2 xp2Var, C0785v4 c0785v4) {
        m06 m06Var = new m06(xp2Var);
        C0194f5 c0194f5 = this.f33522w;
        xf5 xf5Var = (xf5) c0194f5.f8825h;
        if (!c0194f5.m3306d() || !z14.m12812k(((C0673s3) c0194f5.f8819b).mo240b(), c0785v4) || !xf5Var.m12124e()) {
            return false;
        }
        try {
            C0859x4 c0859x4 = (C0859x4) ((LinkedHashMap) c0194f5.f8826i).get(new C0822w4(c0785v4, xp2Var.mo3486b()));
            if (c0859x4 == null || !c0859x4.f39690b.equals(m06Var)) {
                return false;
            }
            c0859x4.f39692d = true;
            c0194f5.m3309g();
            return true;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m10105h() {
        String str = (String) this.f33501b.getValue();
        if (str == null) {
            return null;
        }
        String strM7106a = AbstractC0454m7.m7106a(str);
        if (strM7106a.equals(this.f33510k)) {
            return null;
        }
        return strM7106a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x0742 -> B:57:0x03c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x07d2 -> B:15:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21201. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: i */
    public final java.lang.Object m10106i(java.lang.String r27, p000.pn1 r28) {
        /*
            Method dump skipped, instruction units count: 2120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0715t8.m10106i(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x029b -> B:72:0x01ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x03f2 -> B:72:0x01ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:263:0x057d -> B:72:0x01ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:336:0x06eb -> B:395:0x0877). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:345:0x071d -> B:72:0x01ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:389:0x0843 -> B:15:0x004e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:393:0x0874 -> B:15:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22121. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: j */
    public final java.lang.Object m10107j(java.lang.String r34, p000.pn1 r35) {
        /*
            Method dump skipped, instruction units count: 2212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0715t8.m10107j(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    public final void m10108k(String str, String str2) {
        mg8 mg8Var;
        Object value;
        C0416l6 c0416l6;
        C0453m6 c0453m6 = new C0453m6(nl8.m7637J0(80, str), str2);
        do {
            mg8Var = this.f33518s;
            value = mg8Var.getValue();
            c0416l6 = (C0416l6) value;
        } while (!mg8Var.m7179k(value, C0416l6.m6572a(c0416l6, false, c0453m6.f20928a, xb1.m12034N0(100, xb1.m12074y0(c0416l6.f19189c, c0453m6)), 1)));
    }

    /* JADX INFO: renamed from: l */
    public final void m10109l() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f33514o;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        this.f33512m.mo3253d(dc9.f5870a);
    }

    /* JADX INFO: renamed from: m */
    public final String m10110m() {
        return this.f33509j;
    }

    /* JADX INFO: renamed from: n */
    public final String m10111n() {
        return (String) this.f33503d.mo240b();
    }

    /* JADX INFO: renamed from: o */
    public final long m10112o() {
        return ((Number) this.f33502c.mo240b()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d A[Catch: IOException -> 0x00eb, TryCatch #2 {IOException -> 0x00eb, blocks: (B:37:0x00ae, B:39:0x00b4, B:51:0x00e0, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:46:0x00ce, B:32:0x0095, B:34:0x009d, B:29:0x0083), top: B:62:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[Catch: IOException -> 0x00eb, TRY_LEAVE, TryCatch #2 {IOException -> 0x00eb, blocks: (B:37:0x00ae, B:39:0x00b4, B:51:0x00e0, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:46:0x00ce, B:32:0x0095, B:34:0x009d, B:29:0x0083), top: B:62:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        if (r2 == r10) goto L36;
     */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10113p(java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, long r27, java.lang.Long r29, p000.nn1 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0715t8.m10113p(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.Long, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10114q(xp2 xp2Var, C0785v4 c0785v4) {
        m06 m06Var = new m06(xp2Var);
        C0194f5 c0194f5 = this.f33522w;
        c0194f5.getClass();
        return c0194f5.m3305c(m06Var, c0785v4, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:72|33|74|34|(4:36|37|(1:38)|40)|58) */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ab, code lost:
    
        if (m10106i(r15, r2) != r14) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c3, code lost:
    
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e1, code lost:
    
        if (r6.mo5o(r1, r2) == r14) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f6, code lost:
    
        r16 = r11 == true ? 1 : 0;
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0114, code lost:
    
        if (r6.mo5o(r1, r2) == r14) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [t8] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00bd -> B:31:0x006d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e1 -> B:17:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0126 -> B:61:0x0128). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10115r(java.lang.String r18, p000.pn1 r19) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0715t8.m10115r(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: s */
    public final void m10116s() {
        this.f33521v.m3324e();
        this.f33522w.m3309g();
    }
}
