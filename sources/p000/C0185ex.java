package p000;

import java.util.Set;

/* JADX INFO: renamed from: ex */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0185ex implements kz6 {

    /* JADX INFO: renamed from: g */
    public static final Set f8511g = r00.m9108q0(new String[]{"monthly", "yearly", "lifetime"});

    /* JADX INFO: renamed from: h */
    public static final xk7 f8512h = new xk7("[A-Za-z0-9_-]{43}");

    /* JADX INFO: renamed from: i */
    public static final xk7 f8513i = new xk7("[A-Za-z0-9_-]{1,128}");

    /* JADX INFO: renamed from: j */
    public static final xk7 f8514j = new xk7("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}");

    /* JADX INFO: renamed from: a */
    public final tx9 f8515a;

    /* JADX INFO: renamed from: b */
    public final C0850ww f8516b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f8517c;

    /* JADX INFO: renamed from: d */
    public final C0887xw f8518d;

    /* JADX INFO: renamed from: e */
    public final w73 f8519e;

    /* JADX INFO: renamed from: f */
    public final C0557p f8520f;

    public C0185ex(tx9 tx9Var, id0 id0Var, ig9 ig9Var) {
        byte b = 0;
        C0850ww c0850ww = new C0850ww(id0Var, b);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 1);
        C0887xw c0887xw = new C0887xw(ig9Var, null, b);
        C0557p c0557p = new C0557p(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 7);
        C0061bk c0061bk = new C0061bk((byte) 11);
        this.f8515a = tx9Var;
        this.f8516b = c0850ww;
        this.f8517c = c0850ww2;
        this.f8518d = c0887xw;
        this.f8519e = c0061bk;
        this.f8520f = c0557p;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3199c(iy6 iy6Var, String str) {
        String str2 = iy6Var.f15372a;
        Long l = iy6Var.f15380i;
        Long l2 = iy6Var.f15379h;
        long j = iy6Var.f15378g;
        re9 re9Var = iy6Var.f15373b;
        if (f8513i.m12222d(str2) && z14.m12812k(iy6Var.f15374c, str) && m3200d(re9Var.f30389g) && !z14.m12812k(re9Var.f30389g, str) && f8511g.contains(iy6Var.f15375d) && j > 0) {
            String str3 = iy6Var.f15376e;
            if ((str3 != null ? str3.length() : 0) <= 1000) {
                String str4 = iy6Var.f15377f;
                if (z14.m12812k(str4, "pending")) {
                    if (l2 == null && l == null) {
                        return true;
                    }
                } else if (z14.m12812k(str4, "claimed") && l2 != null && l2.longValue() >= j) {
                    if ((l != null ? l.longValue() : 0L) > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3200d(String str) {
        if (!nl8.m7654p0(str)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!vv6.m11133s(cCharAt) && !Character.isISOControl(cCharAt)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf A[Catch: Exception -> 0x00d5, m48 -> 0x00e2, IOException -> 0x00f6, m58 -> 0x00fe, qa1 -> 0x0117, kd0 -> 0x0131, CancellationException -> 0x019a, TryCatch #2 {kd0 -> 0x0131, IOException -> 0x00f6, CancellationException -> 0x019a, m48 -> 0x00e2, m58 -> 0x00fe, qa1 -> 0x0117, Exception -> 0x00d5, blocks: (B:20:0x0044, B:40:0x00b3, B:42:0x00bf, B:44:0x00cf, B:43:0x00c5, B:21:0x0048, B:33:0x0087, B:24:0x0055, B:29:0x006d, B:31:0x0079, B:34:0x008f, B:36:0x0099, B:37:0x00a4, B:27:0x005c), top: B:95:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5 A[Catch: Exception -> 0x00d5, m48 -> 0x00e2, IOException -> 0x00f6, m58 -> 0x00fe, qa1 -> 0x0117, kd0 -> 0x0131, CancellationException -> 0x019a, TryCatch #2 {kd0 -> 0x0131, IOException -> 0x00f6, CancellationException -> 0x019a, m48 -> 0x00e2, m58 -> 0x00fe, qa1 -> 0x0117, Exception -> 0x00d5, blocks: (B:20:0x0044, B:40:0x00b3, B:42:0x00bf, B:44:0x00cf, B:43:0x00c5, B:21:0x0048, B:33:0x0087, B:24:0x0055, B:29:0x006d, B:31:0x0079, B:34:0x008f, B:36:0x0099, B:37:0x00a4, B:27:0x005c), top: B:95:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0142  */
    /* JADX WARN: Code duplicated, block: B:73:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x0192  */
    /* JADX WARN: Code duplicated, block: B:91:0x0196  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r9 != r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010d, code lost:
    
        if (r9 != r8) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0126, code lost:
    
        if (r9 == r8) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3201a(p000.y73 r10, p000.fp3 r11, p000.m83 r12, p000.y73 r13, p000.pn1 r14) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0185ex.m3201a(y73, fp3, m83, y73, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3202b(long j, String str) {
        return z14.m12812k(this.f8516b.mo240b(), str) && ((Number) this.f8517c.mo240b()).longValue() == j;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: e */
    public final java.lang.Object m3203e(p000.n83 r18, p000.nn1 r19) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0185ex.m3203e(n83, nn1):java.lang.Object");
    }
}
