package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wa8 {

    /* JADX INFO: renamed from: a */
    public final xf5 f38452a = new xf5();

    /* JADX INFO: renamed from: b */
    public final b0a f38453b = new b0a((byte) 4);

    /* JADX INFO: renamed from: c */
    public final iw1 f38454c = new iw1(new C0006a5(2, null, (byte) 27), (byte) 11);

    public wa8(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m11447a() {
        return new Integer(((AtomicInteger) this.f38453b.f1944i).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r7 == r5) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [wa8] */
    /* JADX WARN: Type inference failed for: r6v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11448b(p000.nn1 r7, p000.y73 r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.ua8
            if (r0 == 0) goto L13
            r0 = r7
            ua8 r0 = (p000.ua8) r0
            int r1 = r0.f35362p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35362p = r1
            goto L18
        L13:
            ua8 r0 = new ua8
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f35360n
            int r1 = r0.f35362p
            r2 = 2
            r3 = 1
            r4 = 0
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            java.lang.Object r6 = r0.f35358l
            vf5 r6 = (p000.vf5) r6
            p000.yy4.m12769w(r7)     // Catch: java.lang.Throwable -> L61
            goto L5d
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r4
        L35:
            xf5 r6 = r0.f35359m
            java.lang.Object r8 = r0.f35358l
            y73 r8 = (p000.y73) r8
            p000.yy4.m12769w(r7)
            goto L50
        L3f:
            p000.yy4.m12769w(r7)
            r0.f35358l = r8
            xf5 r6 = r6.f38452a
            r0.f35359m = r6
            r0.f35362p = r3
            java.lang.Object r7 = r6.mo11012f(r0)
            if (r7 == r5) goto L5c
        L50:
            r0.f35358l = r6     // Catch: java.lang.Throwable -> L61
            r0.f35359m = r4     // Catch: java.lang.Throwable -> L61
            r0.f35362p = r2     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r8.mo37c(r0)     // Catch: java.lang.Throwable -> L61
            if (r7 != r5) goto L5d
        L5c:
            return r5
        L5d:
            r6.mo11013g(r4)
            return r7
        L61:
            r7 = move-exception
            r6.mo11013g(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wa8.m11448b(nn1, y73):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m11449c(m83 m83Var, nn1 nn1Var) throws Throwable {
        va8 va8Var;
        xf5 xf5Var;
        boolean z;
        Throwable th;
        if (nn1Var instanceof va8) {
            va8Var = (va8) nn1Var;
            int i = va8Var.f36815p;
            if ((i & Integer.MIN_VALUE) != 0) {
                va8Var.f36815p = i - Integer.MIN_VALUE;
            } else {
                va8Var = new va8(this, nn1Var);
            }
        } else {
            va8Var = new va8(this, nn1Var);
        }
        Object obj = va8Var.f36813n;
        int i2 = va8Var.f36815p;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = va8Var.f36812m;
            xf5Var = va8Var.f36811l;
            try {
                yy4.m12769w(obj);
                if (z) {
                    xf5Var.mo11013g(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    xf5Var.mo11013g(null);
                }
                throw th;
            }
        }
        yy4.m12769w(obj);
        xf5 xf5Var2 = this.f38452a;
        boolean zM12124e = xf5Var2.m12124e();
        try {
            Object objValueOf = Boolean.valueOf(zM12124e);
            va8Var.f36811l = xf5Var2;
            va8Var.f36812m = zM12124e;
            va8Var.f36815p = 1;
            Object objMo5o = m83Var.mo5o(objValueOf, va8Var);
            Object obj2 = ap1.f1423i;
            if (objMo5o == obj2) {
                return obj2;
            }
            xf5Var = xf5Var2;
            z = zM12124e;
            obj = objMo5o;
            if (z) {
                xf5Var.mo11013g(null);
            }
            return obj;
        } catch (Throwable th3) {
            xf5Var = xf5Var2;
            z = zM12124e;
            th = th3;
            if (z) {
                xf5Var.mo11013g(null);
            }
            throw th;
        }
    }
}
