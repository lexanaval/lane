package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ck5 {

    /* JADX INFO: renamed from: a */
    public gk5 f4574a;

    /* JADX INFO: renamed from: b */
    public gk5 f4575b;

    /* JADX INFO: renamed from: c */
    public w73 f4576c = new zj5(this, 0);

    /* JADX INFO: renamed from: d */
    public zo1 f4577d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r0 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        return r1;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1797a(long r8, long r10, p000.pn1 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof p000.ak5
            if (r0 == 0) goto L14
            r0 = r12
            ak5 r0 = (p000.ak5) r0
            int r1 = r0.f986n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f986n = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            ak5 r0 = new ak5
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.f984l
            int r1 = r12.f986n
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            p000.yy4.m12769w(r0)
            goto L6d
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L31:
            p000.yy4.m12769w(r0)
            goto L54
        L35:
            p000.yy4.m12769w(r0)
            gk5 r0 = r7.f4574a
            if (r0 == 0) goto L41
            gk5 r0 = r0.m4129o1()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            ap1 r1 = p000.ap1.f1423i
            if (r0 != 0) goto L59
            gk5 r7 = r7.f4575b
            if (r7 == 0) goto L71
            r12.f986n = r4
            java.lang.Object r0 = r7.mo4127J(r8, r10, r12)
            if (r0 == r1) goto L6c
        L54:
            wi9 r0 = (p000.wi9) r0
            long r5 = r0.f38829a
            goto L71
        L59:
            gk5 r7 = r7.f4574a
            if (r7 == 0) goto L61
            gk5 r2 = r7.m4129o1()
        L61:
            r7 = r2
            if (r7 == 0) goto L71
            r12.f986n = r3
            java.lang.Object r0 = r7.mo4127J(r8, r10, r12)
            if (r0 != r1) goto L6d
        L6c:
            return r1
        L6d:
            wi9 r0 = (p000.wi9) r0
            long r5 = r0.f38829a
        L71:
            wi9 r7 = new wi9
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ck5.m1797a(long, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m1798b(long j, pn1 pn1Var) {
        bk5 bk5Var;
        long j2;
        if (pn1Var instanceof bk5) {
            bk5Var = (bk5) pn1Var;
            int i = bk5Var.f2794n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bk5Var.f2794n = i - Integer.MIN_VALUE;
            } else {
                bk5Var = new bk5(this, pn1Var);
            }
        } else {
            bk5Var = new bk5(this, pn1Var);
        }
        Object objMo4003J0 = bk5Var.f2792l;
        int i2 = bk5Var.f2794n;
        if (i2 == 0) {
            yy4.m12769w(objMo4003J0);
            gk5 gk5Var = this.f4574a;
            gk5 gk5VarM4129o1 = gk5Var != null ? gk5Var.m4129o1() : null;
            if (gk5VarM4129o1 != null) {
                bk5Var.f2794n = 1;
                objMo4003J0 = gk5VarM4129o1.mo4003J0(j, bk5Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo4003J0 == ap1Var) {
                    return ap1Var;
                }
            } else {
                j2 = 0;
            }
            return new wi9(j2);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objMo4003J0);
        j2 = ((wi9) objMo4003J0).f38829a;
        return new wi9(j2);
    }

    /* JADX INFO: renamed from: c */
    public final zo1 m1799c() {
        zo1 zo1Var = (zo1) this.f4576c.mo240b();
        if (zo1Var != null) {
            return zo1Var;
        }
        fr2.m3619r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}
