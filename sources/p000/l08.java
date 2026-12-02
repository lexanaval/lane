package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l08 {

    /* JADX INFO: renamed from: a */
    public final tx9 f18891a;

    /* JADX INFO: renamed from: b */
    public final id0 f18892b;

    /* JADX INFO: renamed from: c */
    public final C0715t8 f18893c;

    /* JADX INFO: renamed from: d */
    public final ek3 f18894d;

    static {
        fv6 fv6Var = id0.f14298G;
    }

    public l08(tx9 tx9Var, id0 id0Var, rx1 rx1Var, C0715t8 c0715t8) {
        this.f18891a = tx9Var;
        this.f18892b = id0Var;
        this.f18893c = c0715t8;
        this.f18894d = new ek3(new h08(this, (byte) 0), new C0434lo(this, null, (byte) 4), new j08(this, null, (byte) 0), new j08(this, null, (byte) 1), rx1Var, new h08(this, (byte) 1));
    }

    /* JADX INFO: renamed from: a */
    public final void m6433a(k07 k07Var) {
        this.f18893c.m10100c(k07Var.f17114a, k07Var.f17115b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r9 != r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        if (r9 != r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0095, code lost:
    
        if (r9 == r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6434b(java.lang.String r8, p000.pn1 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.i08
            if (r0 == 0) goto L13
            r0 = r9
            i08 r0 = (p000.i08) r0
            int r1 = r0.f13590n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13590n = r1
            goto L18
        L13:
            i08 r0 = new i08
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f13588l
            int r1 = r0.f13590n
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            p000.yy4.m12769w(r9)
            goto L84
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L34:
            p000.yy4.m12769w(r9)
            goto L98
        L38:
            p000.yy4.m12769w(r9)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            goto L49
        L3c:
            p000.yy4.m12769w(r9)
            tx9 r7 = r7.f18891a     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            r0.f13590n = r5     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            java.lang.Object r9 = r7.m10471N0(r8, r0)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            if (r9 == r6) goto L97
        L49:
            qc8 r9 = (p000.qc8) r9     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            pq7 r7 = new pq7     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            r7.<init>(r9)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            return r7
        L51:
            r7 = move-exception
            nq7 r8 = new nq7
            tk5 r9 = new tk5
            r9.<init>(r7)
            r8.<init>(r9)
            goto La8
        L5d:
            r7 = move-exception
            nq7 r8 = new nq7
            rk5 r9 = new rk5
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L6a
            java.lang.String r7 = "Unknown serialization error"
        L6a:
            r9.<init>(r7)
            r8.<init>(r9)
            goto La8
        L71:
            nq7 r8 = new nq7
            qk5 r7 = p000.qk5.f28926i
            r8.<init>(r7)
            goto La8
        L79:
            r7 = move-exception
            r0.f13590n = r3
            v02 r7 = r7.f13224i
            java.lang.Object r9 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r9 == r6) goto L97
        L84:
            ny r9 = (p000.InterfaceC0518ny) r9
            nq7 r8 = new nq7
            r8.<init>(r9)
            goto La8
        L8c:
            r7 = move-exception
            r0.f13590n = r4
            v02 r7 = r7.f13224i
            java.lang.Object r9 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r9 != r6) goto L98
        L97:
            return r6
        L98:
            ny r9 = (p000.InterfaceC0518ny) r9
            nq7 r8 = new nq7
            r8.<init>(r9)
            goto La8
        La0:
            r7 = move-exception
            nq7 r8 = new nq7
            uk5 r7 = r7.f17620i
            r8.<init>(r7)
        La8:
            return r8
        La9:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l08.m6434b(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final qq7 m6435c(o07 o07Var) {
        boolean zM6438f = m6438f(o07Var);
        sk5 sk5Var = sk5.f32500i;
        if (!zM6438f) {
            return new nq7(sk5Var);
        }
        C0785v4 c0785v4 = o07Var.f24628e;
        if (c0785v4 == null) {
            return new nq7(sk5Var);
        }
        iz7 iz7Var = o07Var.f24624a;
        C0715t8 c0715t8 = this.f18893c;
        if (!z14.m12812k(c0715t8.m10101d(), c0785v4)) {
            return new nq7(sk5Var);
        }
        String strM10111n = iz7Var.f15439e;
        if (strM10111n == null) {
            strM10111n = c0715t8.m10111n();
        }
        String str = strM10111n;
        String str2 = iz7Var.f15440f;
        if (str2 == null) {
            str2 = c0715t8.f33509j;
        }
        String str3 = str2;
        Long l = iz7Var.f15441g;
        Long lValueOf = Long.valueOf(l != null ? l.longValue() : c0715t8.m10112o());
        String str4 = iz7Var.f15435a;
        String str5 = iz7Var.f15436b;
        String str6 = iz7Var.f15437c;
        String str7 = iz7Var.f15438d;
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        iz7 iz7Var2 = new iz7(str4, str5, str6, str7, str, str3, lValueOf);
        C0194f5 c0194f5 = c0715t8.f33522w;
        p06 p06Var = new p06(iz7Var2);
        c0194f5.getClass();
        return c0194f5.m3305c(p06Var, c0785v4, true) ? new pq7(dc9.f5870a) : new nq7(new pk5(429, "Activity admission queue is full or unavailable", null, null, 12));
    }

    /* JADX INFO: renamed from: d */
    public final o07 m6436d(String str, String str2, String str3) {
        String strM5004m;
        if (str3 != null && !nl8.m7654p0(str3) && !nl8.m7654p0(nl8.m7632E0(str, ':'))) {
            id0 id0Var = this.f18892b;
            String str4 = (String) id0Var.f14320n.f32186i.getValue();
            if (str4 != null && (strM5004m = id0Var.m5004m()) != null) {
                String strM7106a = AbstractC0454m7.m7106a(strM5004m);
                C0715t8 c0715t8 = this.f18893c;
                C0785v4 c0785v4M10101d = c0715t8.m10101d();
                if (z14.m12812k(c0785v4M10101d != null ? c0785v4M10101d.f36515a : null, strM7106a)) {
                    return new o07(new iz7(nl8.m7639L0(str2).toString(), nl8.m7632E0(str, ':'), nl8.m7634G0(str, ':'), str3, c0715t8.m10111n(), c0715t8.f33509j, Long.valueOf(c0715t8.m10112o())), strM7106a, id0Var.m5005n(), "Bearer ".concat(str4), c0785v4M10101d);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6437e(k07 k07Var) {
        id0 id0Var = this.f18892b;
        String strM5004m = id0Var.m5004m();
        return z14.m12812k(strM5004m != null ? AbstractC0454m7.m7106a(strM5004m) : null, k07Var.f17115b.f36515a) && id0Var.m5005n() == k07Var.f17116c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6438f(o07 o07Var) {
        id0 id0Var = this.f18892b;
        String strM5004m = id0Var.m5004m();
        return z14.m12812k(strM5004m != null ? AbstractC0454m7.m7106a(strM5004m) : null, o07Var.f24625b) && id0Var.m5005n() == o07Var.f24626c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r10 != r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        if (r10 != r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0095, code lost:
    
        if (r10 == r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6439g(java.lang.String r8, java.lang.String r9, p000.pn1 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.k08
            if (r0 == 0) goto L13
            r0 = r10
            k08 r0 = (p000.k08) r0
            int r1 = r0.f17119n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17119n = r1
            goto L18
        L13:
            k08 r0 = new k08
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f17117l
            int r1 = r0.f17119n
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            p000.yy4.m12769w(r10)
            goto L84
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L34:
            p000.yy4.m12769w(r10)
            goto L98
        L38:
            p000.yy4.m12769w(r10)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            goto L49
        L3c:
            p000.yy4.m12769w(r10)
            tx9 r7 = r7.f18891a     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            r0.f17119n = r5     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            java.lang.Object r10 = r7.m10570w1(r8, r9, r0)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            if (r10 == r6) goto L97
        L49:
            lb4 r10 = (p000.lb4) r10     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            pq7 r7 = new pq7     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            r7.<init>(r10)     // Catch: java.lang.Exception -> L51 p000.m48 -> L5d java.io.IOException -> L71 p000.m58 -> L79 p000.qa1 -> L8c p000.kd0 -> La0 java.util.concurrent.CancellationException -> La9
            return r7
        L51:
            r7 = move-exception
            nq7 r8 = new nq7
            tk5 r9 = new tk5
            r9.<init>(r7)
            r8.<init>(r9)
            goto La8
        L5d:
            r7 = move-exception
            nq7 r8 = new nq7
            rk5 r9 = new rk5
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L6a
            java.lang.String r7 = "Unknown serialization error"
        L6a:
            r9.<init>(r7)
            r8.<init>(r9)
            goto La8
        L71:
            nq7 r8 = new nq7
            qk5 r7 = p000.qk5.f28926i
            r8.<init>(r7)
            goto La8
        L79:
            r7 = move-exception
            r0.f17119n = r3
            v02 r7 = r7.f13224i
            java.lang.Object r10 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r10 == r6) goto L97
        L84:
            ny r10 = (p000.InterfaceC0518ny) r10
            nq7 r8 = new nq7
            r8.<init>(r10)
            goto La8
        L8c:
            r7 = move-exception
            r0.f17119n = r4
            v02 r7 = r7.f13224i
            java.lang.Object r10 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r10 != r6) goto L98
        L97:
            return r6
        L98:
            ny r10 = (p000.InterfaceC0518ny) r10
            nq7 r8 = new nq7
            r8.<init>(r10)
            goto La8
        La0:
            r7 = move-exception
            nq7 r8 = new nq7
            uk5 r7 = r7.f17620i
            r8.<init>(r7)
        La8:
            return r8
        La9:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l08.m6439g(java.lang.String, java.lang.String, pn1):java.lang.Object");
    }
}
