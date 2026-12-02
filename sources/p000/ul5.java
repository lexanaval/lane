package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ul5 {

    /* JADX INFO: renamed from: a */
    public final gv1 f35850a;

    /* JADX INFO: renamed from: b */
    public final w52 f35851b;

    /* JADX INFO: renamed from: c */
    public final fv6 f35852c;

    /* JADX INFO: renamed from: d */
    public final fv6 f35853d;

    /* JADX INFO: renamed from: e */
    public final xf5 f35854e;

    /* JADX INFO: renamed from: f */
    public boolean f35855f;

    /* JADX INFO: renamed from: g */
    public final mg8 f35856g;

    /* JADX INFO: renamed from: h */
    public final se7 f35857h;

    /* JADX INFO: renamed from: i */
    public final mg8 f35858i;

    /* JADX INFO: renamed from: j */
    public final se7 f35859j;

    /* JADX INFO: renamed from: k */
    public final mg8 f35860k;

    /* JADX INFO: renamed from: l */
    public final se7 f35861l;

    public ul5(gv1 gv1Var, w52 w52Var) {
        this.f35850a = gv1Var;
        this.f35851b = w52Var;
        Locale locale = Locale.ROOT;
        String lowerCase = "DEV".toLowerCase(locale);
        lowerCase.getClass();
        this.f35852c = new fv6("new_year_snow_enabled_".concat(lowerCase));
        String lowerCase2 = "DEV".toLowerCase(locale);
        lowerCase2.getClass();
        this.f35853d = new fv6("under_the_tree_enabled_".concat(lowerCase2));
        this.f35854e = new xf5();
        Boolean bool = Boolean.FALSE;
        mg8 mg8VarM51e = a25.m51e(bool);
        this.f35856g = mg8VarM51e;
        this.f35857h = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(bool);
        this.f35858i = mg8VarM51e2;
        this.f35859j = ni0.m7572t(mg8VarM51e2);
        mg8 mg8VarM51e3 = a25.m51e(bool);
        this.f35860k = mg8VarM51e3;
        this.f35861l = ni0.m7572t(mg8VarM51e3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10746a(vl5 vl5Var, nn1 nn1Var) {
        rl5 rl5Var;
        if (nn1Var instanceof rl5) {
            rl5Var = (rl5) nn1Var;
            int i = rl5Var.f30703n;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl5Var.f30703n = i - Integer.MIN_VALUE;
            } else {
                rl5Var = new rl5(this, nn1Var);
            }
        } else {
            rl5Var = new rl5(this, nn1Var);
        }
        Object obj = rl5Var.f30701l;
        int i2 = rl5Var.f30703n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            Boolean bool = vl5Var.f37248a;
            if (bool != null) {
                this.f35856g.m7181m(null, bool);
            }
            Boolean bool2 = vl5Var.f37249b;
            if (bool2 != null) {
                this.f35858i.m7181m(null, bool2);
            }
            om5 om5Var = om5.f25906j;
            tw3 tw3Var = new tw3(this, vl5Var, nn1Var2, (byte) 20);
            rl5Var.f30703n = 1;
            Object objM2782O = e65.m2782O(om5Var, tw3Var, rl5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m10747b(nn1 nn1Var) throws Throwable {
        sl5 sl5Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        if (nn1Var instanceof sl5) {
            sl5Var = (sl5) nn1Var;
            int i = sl5Var.f32517o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sl5Var.f32517o = i - Integer.MIN_VALUE;
            } else {
                sl5Var = new sl5(this, nn1Var);
            }
        } else {
            sl5Var = new sl5(this, nn1Var);
        }
        Object obj = sl5Var.f32515m;
        int i2 = sl5Var.f32517o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f35854e;
                sl5Var.f32514l = xf5Var;
                sl5Var.f32517o = 1;
                if (xf5Var.mo11012f(sl5Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = sl5Var.f32514l;
                try {
                    yy4.m12769w(obj);
                    this.f35860k.m7181m(null, Boolean.TRUE);
                    dc9 dc9Var = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = sl5Var.f32514l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            vl5 vl5Var = new vl5(null, Boolean.FALSE);
            sl5Var.f32514l = xf5Var;
            sl5Var.f32517o = 2;
            if (m10746a(vl5Var, sl5Var) != obj2) {
                xf5Var2 = xf5Var;
                this.f35860k.m7181m(null, Boolean.TRUE);
                dc9 dc9Var2 = dc9.f5870a;
                xf5Var2.mo11013g(null);
                return dc9Var2;
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: all -> 0x00f8, TRY_ENTER, TryCatch #5 {all -> 0x00f8, blocks: (B:48:0x00cb, B:50:0x00d2, B:52:0x00d7, B:34:0x0087, B:36:0x0095, B:38:0x009b, B:40:0x00ac, B:41:0x00b6, B:46:0x00bd, B:30:0x0071, B:32:0x0075), top: B:78:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[Catch: all -> 0x00f8, PHI: r1 r12 r13
  0x00cb: PHI (r1v9 java.lang.Object) = (r1v12 java.lang.Object), (r1v20 java.lang.Object) binds: [B:47:0x00c9, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r12v10 boolean) = (r12v12 boolean), (r12v16 boolean) binds: [B:47:0x00c9, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r13v9 xf5) = (r13v10 xf5), (r13v13 xf5) binds: [B:47:0x00c9, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {all -> 0x00f8, blocks: (B:48:0x00cb, B:50:0x00d2, B:52:0x00d7, B:34:0x0087, B:36:0x0095, B:38:0x009b, B:40:0x00ac, B:41:0x00b6, B:46:0x00bd, B:30:0x0071, B:32:0x0075), top: B:78:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #5 {all -> 0x00f8, blocks: (B:48:0x00cb, B:50:0x00d2, B:52:0x00d7, B:34:0x0087, B:36:0x0095, B:38:0x009b, B:40:0x00ac, B:41:0x00b6, B:46:0x00bd, B:30:0x0071, B:32:0x0075), top: B:78:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if (r1 != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e3, code lost:
    
        if (m10746a(r1, r0) == r8) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ul5] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [xf5] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10748c(boolean r12, p000.pn1 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ul5.m10748c(boolean, pn1):java.lang.Object");
    }
}
