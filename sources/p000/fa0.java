package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fa0 {

    /* JADX INFO: renamed from: a */
    public final pv1 f9056a;

    /* JADX INFO: renamed from: b */
    public final se7 f9057b;

    /* JADX INFO: renamed from: c */
    public final xf5 f9058c = new xf5();

    /* JADX INFO: renamed from: d */
    public final mg8 f9059d;

    /* JADX INFO: renamed from: e */
    public final se7 f9060e;

    /* JADX INFO: renamed from: f */
    public final mg8 f9061f;

    /* JADX INFO: renamed from: g */
    public final se7 f9062g;

    public fa0(pv1 pv1Var, se7 se7Var, zo1 zo1Var) {
        this.f9056a = pv1Var;
        this.f9057b = se7Var;
        mg8 mg8VarM51e = a25.m51e(new xa0(null, 15));
        this.f9059d = mg8VarM51e;
        this.f9060e = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(cb6.f4037k);
        this.f9061f = mg8VarM51e2;
        this.f9062g = ni0.m7572t(mg8VarM51e2);
        e65.m2776G(zo1Var, null, null, new C0045b4(this, 0 == true ? 1 : 0, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:13:0x002b, B:26:0x0061, B:28:0x0077, B:30:0x007c, B:29:0x007a), top: B:39:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:13:0x002b, B:26:0x0061, B:28:0x0077, B:30:0x007c, B:29:0x007a), top: B:39:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (m3364e(r0) == r6) goto L24;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Enum m3360a(p000.pn1 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.aa0
            if (r0 == 0) goto L13
            r0 = r8
            aa0 r0 = (p000.aa0) r0
            int r1 = r0.f414o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f414o = r1
            goto L18
        L13:
            aa0 r0 = new aa0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f412m
            int r1 = r0.f414o
            mg8 r2 = r7.f9059d
            r3 = 2
            r4 = 1
            r5 = 0
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            xf5 r0 = r0.f411l
            p000.yy4.m12769w(r8)     // Catch: java.lang.Throwable -> L84
            goto L61
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r5
        L35:
            xf5 r1 = r0.f411l
            p000.yy4.m12769w(r8)
            r8 = r1
            goto L4b
        L3c:
            p000.yy4.m12769w(r8)
            xf5 r8 = r7.f9058c
            r0.f411l = r8
            r0.f414o = r4
            java.lang.Object r1 = r8.mo11012f(r0)
            if (r1 == r6) goto L5f
        L4b:
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L86
            xa0 r1 = (p000.xa0) r1     // Catch: java.lang.Throwable -> L86
            boolean r1 = r1.f39999b     // Catch: java.lang.Throwable -> L86
            if (r1 != 0) goto L60
            r0.f411l = r8     // Catch: java.lang.Throwable -> L86
            r0.f414o = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r7.m3364e(r0)     // Catch: java.lang.Throwable -> L86
            if (r0 != r6) goto L60
        L5f:
            return r6
        L60:
            r0 = r8
        L61:
            java.lang.Object r8 = r2.getValue()     // Catch: java.lang.Throwable -> L84
            xa0 r8 = (p000.xa0) r8     // Catch: java.lang.Throwable -> L84
            s90 r8 = r8.f39998a     // Catch: java.lang.Throwable -> L84
            se7 r7 = r7.f9057b     // Catch: java.lang.Throwable -> L84
            mg8 r7 = r7.f32186i     // Catch: java.lang.Throwable -> L84
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L84
            sw r7 = (p000.C0702sw) r7     // Catch: java.lang.Throwable -> L84
            boolean r7 = r7.f32951c     // Catch: java.lang.Throwable -> L84
            if (r7 == 0) goto L7a
            r90 r7 = r8.f31808d     // Catch: java.lang.Throwable -> L84
            goto L7c
        L7a:
            r90 r7 = r8.f31807c     // Catch: java.lang.Throwable -> L84
        L7c:
            cb6 r7 = p000.l14.m6451F(r7)     // Catch: java.lang.Throwable -> L84
            r0.mo11013g(r5)
            return r7
        L84:
            r7 = move-exception
            goto L88
        L86:
            r7 = move-exception
            r0 = r8
        L88:
            r0.mo11013g(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fa0.m3360a(pn1):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m3361b(pn1 pn1Var) throws Throwable {
        ba0 ba0Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (pn1Var instanceof ba0) {
            ba0Var = (ba0) pn1Var;
            int i = ba0Var.f2373o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ba0Var.f2373o = i - Integer.MIN_VALUE;
            } else {
                ba0Var = new ba0(this, pn1Var);
            }
        } else {
            ba0Var = new ba0(this, pn1Var);
        }
        Object obj = ba0Var.f2371m;
        int i2 = ba0Var.f2373o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f9058c;
                ba0Var.f2370l = xf5Var;
                ba0Var.f2373o = 1;
                if (xf5Var.mo11012f(ba0Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = ba0Var.f2370l;
                try {
                    yy4.m12769w(obj);
                    qq7 qq7Var = (qq7) obj;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = ba0Var.f2370l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            ba0Var.f2370l = xf5Var;
            ba0Var.f2373o = 2;
            Object objM3364e = m3364e(ba0Var);
            if (objM3364e != obj2) {
                xf5 xf5Var4 = xf5Var;
                obj = objM3364e;
                xf5Var2 = xf5Var4;
                qq7 qq7Var2 = (qq7) obj;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return obj2;
        } catch (Throwable th3) {
            xf5 xf5Var5 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var5;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: c */
    public final Object m3362c(nn1 nn1Var) throws Throwable {
        ca0 ca0Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        mg8 mg8Var = this.f9059d;
        if (nn1Var instanceof ca0) {
            ca0Var = (ca0) nn1Var;
            int i = ca0Var.f3959o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca0Var.f3959o = i - Integer.MIN_VALUE;
            } else {
                ca0Var = new ca0(this, nn1Var);
            }
        } else {
            ca0Var = new ca0(this, nn1Var);
        }
        Object obj = ca0Var.f3957m;
        int i2 = ca0Var.f3959o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f9058c;
                ca0Var.f3956l = xf5Var;
                ca0Var.f3959o = 1;
                if (xf5Var.mo11012f(ca0Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = ca0Var.f3956l;
                try {
                    yy4.m12769w(obj);
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = ca0Var.f3956l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            if (!((xa0) mg8Var.getValue()).f39999b) {
                ca0Var.f3956l = xf5Var;
                ca0Var.f3959o = 2;
                if (m3364e(ca0Var) != obj2) {
                    xf5Var2 = xf5Var;
                    xf5Var = xf5Var2;
                }
                return obj2;
            }
            m3363d(((xa0) mg8Var.getValue()).f39998a);
            xf5Var.mo11013g(null);
            return dc9.f5870a;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3363d(s90 s90Var) {
        cb6 cb6VarM6451F = l14.m6451F(((C0702sw) this.f9057b.f32186i.getValue()).f32951c ? s90Var.f31806b : s90Var.f31805a);
        mg8 mg8Var = this.f9061f;
        mg8Var.getClass();
        mg8Var.m7181m(null, cb6VarM6451F);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m3364e(nn1 nn1Var) {
        da0 da0Var;
        Object value;
        u90 u90Var;
        if (nn1Var instanceof da0) {
            da0Var = (da0) nn1Var;
            int i = da0Var.f5753n;
            if ((i & Integer.MIN_VALUE) != 0) {
                da0Var.f5753n = i - Integer.MIN_VALUE;
            } else {
                da0Var = new da0(this, nn1Var);
            }
        } else {
            da0Var = new da0(this, nn1Var);
        }
        Object objM6767t = da0Var.f5751l;
        int i2 = da0Var.f5753n;
        mg8 mg8Var = this.f9059d;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ov1 ov1Var = this.f9056a.f27914b;
                da0Var.f5753n = 1;
                objM6767t = ld0.m6767t(ov1Var, da0Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM6767t);
            }
            s90 s90Var = (s90) objM6767t;
            m3363d(s90Var);
            xa0 xa0Var = new xa0(s90Var, 12);
            mg8Var.getClass();
            mg8Var.m7181m(null, xa0Var);
            return new pq7(s90Var);
        } catch (IOException unused) {
            do {
                value = mg8Var.getValue();
                u90Var = u90.f35296i;
            } while (!mg8Var.m7179k(value, xa0.m11992a((xa0) value, false, u90Var, 7)));
            return new nq7(u90Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: all -> 0x00d7, PHI: r1 r10
  0x0078: PHI (r1v4 y73) = (r1v3 y73), (r1v8 y73) binds: [B:26:0x0064, B:30:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x0078: PHI (r10v5 xf5) = (r10v16 xf5), (r10v17 xf5) binds: [B:26:0x0064, B:30:0x0076] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00d7, blocks: (B:19:0x003d, B:29:0x0072, B:31:0x0078, B:33:0x008c, B:35:0x009f, B:36:0x00a6, B:38:0x00b7, B:25:0x005c, B:27:0x0066), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x00d7, LOOP:0: B:33:0x008c->B:56:?, LOOP_START, TryCatch #1 {all -> 0x00d7, blocks: (B:19:0x003d, B:29:0x0072, B:31:0x0078, B:33:0x008c, B:35:0x009f, B:36:0x00a6, B:38:0x00b7, B:25:0x005c, B:27:0x0066), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[Catch: all -> 0x00d7, LOOP:1: B:36:0x00a6->B:58:?, LOOP_START, TryCatch #1 {all -> 0x00d7, blocks: (B:19:0x003d, B:29:0x0072, B:31:0x0078, B:33:0x008c, B:35:0x009f, B:36:0x00a6, B:38:0x00b7, B:25:0x005c, B:27:0x0066), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r11 != r7) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8, types: [vf5] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [fa0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [xf5] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3365f(p000.y73 r10, p000.pn1 r11) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fa0.m3365f(y73, pn1):java.lang.Object");
    }
}
