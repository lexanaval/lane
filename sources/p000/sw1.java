package p000;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sw1 implements gv1 {

    /* JADX INFO: renamed from: a */
    public final fu2 f32956a;

    /* JADX INFO: renamed from: b */
    public final gp1 f32957b;

    /* JADX INFO: renamed from: c */
    public final zo1 f32958c;

    /* JADX INFO: renamed from: d */
    public final iw1 f32959d;

    /* JADX INFO: renamed from: f */
    public int f32961f;

    /* JADX INFO: renamed from: g */
    public xf8 f32962g;

    /* JADX INFO: renamed from: i */
    public final s58 f32964i;

    /* JADX INFO: renamed from: j */
    public final rp8 f32965j;

    /* JADX INFO: renamed from: k */
    public final rp8 f32966k;

    /* JADX INFO: renamed from: l */
    public final s58 f32967l;

    /* JADX INFO: renamed from: e */
    public final xf5 f32960e = new xf5();

    /* JADX INFO: renamed from: h */
    public final ct7 f32963h = new ct7((byte) 6);

    public sw1(fu2 fu2Var, List list, gp1 gp1Var, zo1 zo1Var) {
        this.f32956a = fu2Var;
        this.f32957b = gp1Var;
        this.f32958c = zo1Var;
        nn1 nn1Var = null;
        this.f32959d = new iw1(new C0177ep(this, nn1Var, (byte) 5), (byte) 11);
        this.f32964i = new s58(this, list);
        final byte b = 0;
        this.f32965j = new rp8(new w73(this) { // from class: bw1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ sw1 f3329j;

            {
                this.f3329j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() throws IOException {
                byte b2 = b;
                sw1 sw1Var = this.f3329j;
                switch (b2) {
                    case 0:
                        fu2 fu2Var2 = sw1Var.f32956a;
                        File canonicalFile = ((File) fu2Var2.f10020b.mo240b()).getCanonicalFile();
                        synchronized (fu2.f10018d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = fu2.f10017c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new iu2(canonicalFile, (wa8) fu2Var2.f10019a.mo37c(canonicalFile), new eu2(canonicalFile, (byte) 0));
                    default:
                        return ((iu2) sw1Var.f32965j.getValue()).f15219b;
                }
            }
        });
        final byte b2 = 1;
        this.f32966k = new rp8(new w73(this) { // from class: bw1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ sw1 f3329j;

            {
                this.f3329j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() throws IOException {
                byte b3 = b2;
                sw1 sw1Var = this.f3329j;
                switch (b3) {
                    case 0:
                        fu2 fu2Var2 = sw1Var.f32956a;
                        File canonicalFile = ((File) fu2Var2.f10020b.mo240b()).getCanonicalFile();
                        synchronized (fu2.f10018d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = fu2.f10017c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new iu2(canonicalFile, (wa8) fu2Var2.f10019a.mo37c(canonicalFile), new eu2(canonicalFile, (byte) 0));
                    default:
                        return ((iu2) sw1Var.f32965j.getValue()).f15219b;
                }
            }
        });
        this.f32967l = new s58(zo1Var, new s11(this, (byte) 10), new qh1((byte) 15), new eo1((Object) this, nn1Var, (byte) 6));
    }

    @Override // p000.gv1
    /* JADX INFO: renamed from: a */
    public final Object mo3195a(m83 m83Var, nn1 nn1Var) {
        od9 od9Var = (od9) nn1Var.mo914q().mo89O(hf3.f12682M);
        if (od9Var != null) {
            od9Var.m7989a(this);
        }
        return e65.m2782O(new od9(od9Var, this), new C0594q(this, m83Var, null, (byte) 24), nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m9940b(pn1 pn1Var) {
        jw1 jw1Var;
        xf5 xf5Var;
        if (pn1Var instanceof jw1) {
            jw1Var = (jw1) pn1Var;
            int i = jw1Var.f16846o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jw1Var.f16846o = i - Integer.MIN_VALUE;
            } else {
                jw1Var = new jw1(this, pn1Var);
            }
        } else {
            jw1Var = new jw1(this, pn1Var);
        }
        Object obj = jw1Var.f16844m;
        int i2 = jw1Var.f16846o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = this.f32960e;
            jw1Var.f16843l = xf5Var2;
            jw1Var.f16846o = 1;
            Object objMo11012f = xf5Var2.mo11012f(jw1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = jw1Var.f16843l;
            yy4.m12769w(obj);
        }
        try {
            int i3 = this.f32961f - 1;
            this.f32961f = i3;
            if (i3 == 0) {
                xf8 xf8Var = this.f32962g;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                this.f32962g = null;
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final wa8 m9941c() {
        return (wa8) this.f32966k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m9942d(t95 t95Var, pn1 pn1Var) {
        kw1 kw1Var;
        ff1 ff1Var;
        if (pn1Var instanceof kw1) {
            kw1Var = (kw1) pn1Var;
            int i = kw1Var.f18628o;
            if ((i & Integer.MIN_VALUE) != 0) {
                kw1Var.f18628o = i - Integer.MIN_VALUE;
            } else {
                kw1Var = new kw1(this, pn1Var);
            }
        } else {
            kw1Var = new kw1(this, pn1Var);
        }
        Object oq7Var = kw1Var.f18626m;
        int i2 = kw1Var.f18628o;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(oq7Var);
            ff1 ff1Var2 = t95Var.f33579b;
            try {
                qo1 qo1Var = t95Var.f33581d;
                try {
                    qo1 qo1Var2 = kw1Var.f27540j;
                    qo1Var2.getClass();
                    qo1 qo1VarMo88J = qo1Var.mo88J(qo1Var2);
                    C0092cf c0092cf = new C0092cf(this, t95Var, nn1Var, (byte) 7);
                    kw1Var.f18625l = ff1Var2;
                    kw1Var.f18628o = 1;
                    Object objM2782O = e65.m2782O(qo1VarMo88J, c0092cf, kw1Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                    oq7Var = objM2782O;
                    ff1Var = ff1Var2;
                } catch (Throwable th) {
                    th = th;
                    ff1Var = ff1Var2;
                    oq7Var = new oq7(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ff1Var = kw1Var.f18625l;
            try {
                yy4.m12769w(oq7Var);
            } catch (Throwable th3) {
                th = th3;
                oq7Var = new oq7(th);
            }
        }
        Throwable thM9410a = rq7.m9410a(oq7Var);
        if (thM9410a == null) {
            ff1Var.m889d0(oq7Var);
        } else {
            ff1Var.getClass();
            ff1Var.m889d0(new of1(thM9410a, false));
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m9943e(pn1 pn1Var) {
        lw1 lw1Var;
        xf5 xf5Var;
        if (pn1Var instanceof lw1) {
            lw1Var = (lw1) pn1Var;
            int i = lw1Var.f20474o;
            if ((i & Integer.MIN_VALUE) != 0) {
                lw1Var.f20474o = i - Integer.MIN_VALUE;
            } else {
                lw1Var = new lw1(this, pn1Var);
            }
        } else {
            lw1Var = new lw1(this, pn1Var);
        }
        Object obj = lw1Var.f20472m;
        int i2 = lw1Var.f20474o;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = this.f32960e;
            lw1Var.f20471l = xf5Var2;
            lw1Var.f20474o = 1;
            Object objMo11012f = xf5Var2.mo11012f(lw1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = lw1Var.f20471l;
            yy4.m12769w(obj);
        }
        try {
            int i3 = this.f32961f + 1;
            this.f32961f = i3;
            if (i3 == 1) {
                this.f32962g = e65.m2776G(this.f32958c, null, null, new mw1(this, nn1Var, (byte) 0), 3);
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r1.m9614X(r0) == r4) goto L25;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9944f(p000.pn1 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.nw1
            if (r0 == 0) goto L13
            r0 = r7
            nw1 r0 = (p000.nw1) r0
            int r1 = r0.f24475o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24475o = r1
            goto L18
        L13:
            nw1 r0 = new nw1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f24473m
            int r1 = r0.f24475o
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            int r0 = r0.f24472l
            p000.yy4.m12769w(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5b
        L2c:
            r7 = move-exception
            goto L62
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            r6 = 0
            return r6
        L35:
            p000.yy4.m12769w(r7)
            goto L48
        L39:
            p000.yy4.m12769w(r7)
            wa8 r7 = r6.m9941c()
            r0.f24475o = r3
            java.lang.Integer r7 = r7.m11447a()
            if (r7 == r4) goto L5a
        L48:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            s58 r1 = r6.f32964i     // Catch: java.lang.Throwable -> L5e
            r0.f24472l = r7     // Catch: java.lang.Throwable -> L5e
            r0.f24475o = r2     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r1.m9614X(r0)     // Catch: java.lang.Throwable -> L5e
            if (r6 != r4) goto L5b
        L5a:
            return r4
        L5b:
            dc9 r6 = p000.dc9.f5870a
            return r6
        L5e:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L62:
            ne7 r1 = new ne7
            r1.<init>(r7, r0)
            ct7 r6 = r6.f32963h
            r6.m2132y(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sw1.m9944f(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r12 != r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r12 == r7) goto L35;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9945g(boolean r11, p000.nn1 r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.ow1
            if (r0 == 0) goto L13
            r0 = r12
            ow1 r0 = (p000.ow1) r0
            int r1 = r0.f26376p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26376p = r1
            goto L18
        L13:
            ow1 r0 = new ow1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f26374n
            int r1 = r0.f26376p
            ct7 r2 = r10.f32963h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            ap1 r7 = p000.ap1.f1423i
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            p000.yy4.m12769w(r12)
            goto La1
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r10)
            return r6
        L37:
            p000.yy4.m12769w(r12)
            goto L89
        L3b:
            boolean r11 = r0.f26372l
            ig8 r1 = r0.f26373m
            p000.yy4.m12769w(r12)
            goto L5e
        L43:
            p000.yy4.m12769w(r12)
            ig8 r1 = r2.m2122n()
            boolean r12 = r1 instanceof p000.qb9
            if (r12 != 0) goto Lb5
            wa8 r12 = r10.m9941c()
            r0.f26373m = r1
            r0.f26372l = r11
            r0.f26376p = r5
            java.lang.Integer r12 = r12.m11447a()
            if (r12 == r7) goto La0
        L5e:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            boolean r8 = r1 instanceof p000.wu1
            if (r8 == 0) goto L6e
            r9 = r1
            wu1 r9 = (p000.wu1) r9
            int r9 = r9.f14550a
            goto L6f
        L6e:
            r9 = -1
        L6f:
            if (r8 == 0) goto L74
            if (r12 != r9) goto L74
            return r1
        L74:
            if (r11 == 0) goto L8c
            wa8 r11 = r10.m9941c()
            ib0 r12 = new ib0
            r12.<init>(r10, r6, r5)
            r0.f26373m = r6
            r0.f26376p = r4
            java.lang.Object r12 = r11.m11448b(r0, r12)
            if (r12 == r7) goto La0
        L89:
            ox5 r12 = (p000.ox5) r12
            goto La3
        L8c:
            wa8 r11 = r10.m9941c()
            pw1 r12 = new pw1
            r1 = 0
            r12.<init>(r10, r9, r6, r1)
            r0.f26373m = r6
            r0.f26376p = r3
            java.lang.Object r12 = r11.m11449c(r12, r0)
            if (r12 != r7) goto La1
        La0:
            return r7
        La1:
            ox5 r12 = (p000.ox5) r12
        La3:
            java.lang.Object r10 = r12.f26456i
            ig8 r10 = (p000.ig8) r10
            java.lang.Object r11 = r12.f26457j
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lb4
            r2.m2132y(r10)
        Lb4:
            return r10
        Lb5:
            java.lang.String r10 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            p000.fr2.m3619r(r10)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sw1.m9945g(boolean, nn1):java.lang.Object");
    }

    @Override // p000.gv1
    public final ex2 getData() {
        return this.f32959d;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: fp1 -> 0x00f0, TRY_ENTER, TryCatch #2 {fp1 -> 0x00f0, blocks: (B:20:0x0059, B:52:0x00ed, B:23:0x0060, B:50:0x00d3, B:44:0x00b6, B:31:0x0078, B:39:0x009b, B:41:0x00a1), top: B:82:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:62:0x0117, B:64:0x012a, B:65:0x012f), top: B:81:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012f A[Catch: all -> 0x0153, TRY_LEAVE, TryCatch #1 {all -> 0x0153, blocks: (B:62:0x0117, B:64:0x012a, B:65:0x012f), top: B:81:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0147  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        if (r0 != r10) goto L52;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9946h(boolean r15, p000.pn1 r16) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sw1.m9946h(boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m9947i(Object obj, boolean z, pn1 pn1Var) {
        rw1 rw1Var;
        ak7 ak7Var;
        if (pn1Var instanceof rw1) {
            rw1Var = (rw1) pn1Var;
            int i = rw1Var.f31236o;
            if ((i & Integer.MIN_VALUE) != 0) {
                rw1Var.f31236o = i - Integer.MIN_VALUE;
            } else {
                rw1Var = new rw1(this, pn1Var);
            }
        } else {
            rw1Var = new rw1(this, pn1Var);
        }
        Object obj2 = rw1Var.f31234m;
        int i2 = rw1Var.f31236o;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            ak7 ak7Var2 = new ak7();
            iu2 iu2Var = (iu2) this.f32965j.getValue();
            C0515nv c0515nv = new C0515nv(ak7Var2, this, obj, z, null);
            rw1Var.f31233l = ak7Var2;
            rw1Var.f31236o = 1;
            Object objM5277b = iu2Var.m5277b(c0515nv, rw1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM5277b == ap1Var) {
                return ap1Var;
            }
            ak7Var = ak7Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ak7Var = rw1Var.f31233l;
            yy4.m12769w(obj2);
        }
        return new Integer(ak7Var.f987i);
    }
}
