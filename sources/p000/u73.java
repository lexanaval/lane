package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u73 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final l86 f35230b;

    /* JADX INFO: renamed from: c */
    public final r69 f35231c;

    /* JADX INFO: renamed from: d */
    public final wo6 f35232d;

    /* JADX INFO: renamed from: e */
    public final c50 f35233e;

    /* JADX INFO: renamed from: f */
    public final C0866xb f35234f;

    /* JADX INFO: renamed from: g */
    public final x63 f35235g;

    /* JADX INFO: renamed from: h */
    public final ah7 f35236h;

    /* JADX INFO: renamed from: i */
    public final se7 f35237i;

    /* JADX INFO: renamed from: j */
    public final se7 f35238j;

    /* JADX INFO: renamed from: k */
    public final vf6 f35239k;

    /* JADX INFO: renamed from: l */
    public final mg8 f35240l;

    public u73(l86 l86Var, r69 r69Var, wo6 wo6Var, ig9 ig9Var, id0 id0Var, xh7 xh7Var, c50 c50Var, C0866xb c0866xb, l49 l49Var) {
        this.f35230b = l86Var;
        this.f35231c = r69Var;
        this.f35232d = wo6Var;
        this.f35233e = c50Var;
        this.f35234f = c0866xb;
        nn1 nn1Var = null;
        x63 x63Var = new x63(r00.m9066R(this), l86Var.f19399y, new p73(this, nn1Var, (byte) 0), new p73(this, nn1Var, (byte) 1), new q73(this, null), new C0308i8(2, ig9Var, ig9.class, "isTrackExcluded", "isTrackExcluded$Lane_shared(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22), new r73(ig9Var, null), new C0455m8(id0Var, ig9Var, nn1Var, (byte) 4), new e03(0, l86Var, l86.class, "pause", "pause()V", 0, (byte) 26));
        this.f35235g = x63Var;
        int i = 0;
        Class<xh7> cls = xh7.class;
        byte b = 1;
        ah7 ah7Var = new ah7(r00.m9066R(this), new xh2(this, (byte) 7), new r60(4, xh7Var, cls, "setFeedback", "setFeedback(Lcom/skiy/lane/data/model/ActivityEntityKind;Ljava/lang/String;Lcom/skiy/lane/data/model/RecommendationFeedbackValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 2), new C0056bf(3, xh7Var, cls, "removeFeedback", "removeFeedback(Lcom/skiy/lane/data/model/ActivityEntityKind;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 6), new C0850ww(id0Var, (byte) 21), new C0850ww(id0Var, (byte) 22), new s60(xh7Var, nn1Var, b), new o60(xh7Var, (byte) 1));
        this.f35236h = ah7Var;
        this.f35237i = ah7Var.f803j;
        this.f35238j = x63Var.f39810l;
        vf6 vf6Var = new vf6(r00.m9066R(this), new C0056bf(3, l49Var, l49.class, "load", "load(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7), new C0850ww(id0Var, (byte) 23), new C0850ww(id0Var, (byte) 24));
        this.f35239k = vf6Var;
        this.f35240l = vf6Var.f36998e;
        e65.m2776G(r00.m9066R(this), null, null, new eo1(id0Var, this, nn1Var, (byte) 20), 3);
        e65.m2776G(r00.m9066R(this), null, null, new x42((Object) ig9Var, (Object) id0Var, (Object) this, nn1Var, (byte) 7), 3);
        e65.m2776G(r00.m9066R(this), null, null, new m73(this, nn1Var, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new m73(this, nn1Var, b), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        String str = null;
        this.f35235g.m11910j(null);
        this.f35236h.m298b();
        vf6 vf6Var = this.f35239k;
        vf6Var.f37001h = true;
        vf6Var.f37000g = false;
        vf6Var.m11015b();
        vf6Var.f37004k = false;
        vf6Var.f37005l = sf6.f32215i;
        vf6Var.f37006m = false;
        mg8 mg8Var = vf6Var.f36998e;
        xf6 xf6Var = new xf6(127, str, str);
        mg8Var.getClass();
        mg8Var.m7181m(null, xf6Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r14 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (r14 != r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d5, code lost:
    
        if (r14 == r0) goto L51;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10644t(p000.s96 r13, p000.nn1 r14) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.u73.m10644t(s96, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: u */
    public final void m10645u() {
        String str;
        byte b = 1;
        this.f35235g.m11907g(true);
        j39 j39Var = ((i73) this.f35238j.f32186i.getValue()).f13937a;
        if (j39Var == null || (str = j39Var.f15651a) == null) {
            return;
        }
        nn1 nn1Var = null;
        if (nl8.m7654p0(str)) {
            str = null;
        }
        if (str != null) {
            e65.m2776G(r00.m9066R(this), null, null, new t73(this, str, nn1Var, b), 3);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m10646v(boolean z) {
        Object value;
        i73 i73Var;
        j39 j39Var;
        String str;
        vf6 vf6Var = this.f35239k;
        if (!z) {
            vf6Var.m11022i(false);
        }
        x63 x63Var = this.f35235g;
        if (x63Var.f39820v != z) {
            x63Var.f39820v = z;
            if (z) {
                sa6 sa6Var = (sa6) x63Var.f39800b.f32186i.getValue();
                ox5 ox5Var = x63Var.f39811m;
                j39 j39VarM9709c = sa6Var.m9709c();
                boolean z2 = z14.m12812k(ox5Var, j39VarM9709c != null ? mr9.m7310r(j39VarM9709c) : null) && sa6Var.m9709c() != null;
                x63Var.m11903c(sa6Var.m9709c(), sa6Var.f32015i, false);
                if (z2) {
                    x63Var.m11908h();
                    x63Var.m11907g(false);
                }
                x63Var.m11906f();
            } else {
                x63Var.f39813o++;
                xf8 xf8Var = x63Var.f39823y;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                x63Var.f39823y = null;
                x63Var.m11902b();
                x63Var.m11901a();
                mg8 mg8Var = x63Var.f39809k;
                do {
                    value = mg8Var.getValue();
                    i73Var = (i73) value;
                    j39Var = i73Var.f13937a;
                } while (!mg8Var.m7179k(value, i73.m4897a(i73Var, null, null, false, null, false, false, null, (j39Var == null || (str = j39Var.f15651a) == null || !(nl8.m7654p0(str) ^ true) || (x63Var.f39818t instanceof r96)) ? false : true, false, false, null, null, 0L, false, false, false, null, 130427)));
            }
        }
        m10647w();
        if (z) {
            vf6Var.m11022i(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX INFO: renamed from: w */
    public final void m10647w() {
        boolean z;
        String str;
        String lowerCase;
        sf6 sf6Var;
        String str2;
        String string;
        j39 j39VarM9709c = ((sa6) this.f35230b.f19399y.f32186i.getValue()).m9709c();
        i73 i73Var = (i73) this.f35238j.f32186i.getValue();
        if (j39VarM9709c != null) {
            ox5 ox5VarM7310r = mr9.m7310r(j39VarM9709c);
            j39 j39Var = i73Var.f13937a;
            if (ox5VarM7310r.equals(j39Var != null ? mr9.m7310r(j39Var) : null)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        l69 l69Var = i73Var.f13938b;
        if (!z) {
            l69Var = null;
        }
        vf6 vf6Var = this.f35239k;
        mg8 mg8Var = vf6Var.f36998e;
        if (vf6Var.f37001h) {
            return;
        }
        vf6Var.m11016c();
        if (j39VarM9709c == null || (str = j39VarM9709c.f15651a) == null || nl8.m7654p0(str)) {
            str = null;
        }
        if (j39VarM9709c == null || (str2 = j39VarM9709c.f15652b) == null || (string = nl8.m7639L0(str2).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (str == null) {
                lowerCase = null;
            }
        }
        xf6 xf6Var = (xf6) mg8Var.getValue();
        sf6 sf6Var2 = sf6.f32215i;
        sf6 sf6Var3 = sf6.f32218l;
        if (str == null || l69Var == null) {
            sf6Var = sf6Var2;
        } else {
            String str3 = l69Var.f19232e;
            if (ul8.m10755S(nl8.m7639L0(str3).toString(), "available", true)) {
                sf6Var = sf6.f32216j;
            } else {
                sf6Var = ul8.m10755S(nl8.m7639L0(str3).toString(), "not_found", true) ? sf6.f32217k : sf6Var3;
            }
        }
        if (!z14.m12812k(xf6Var.f40243b, str) || !z14.m12812k(xf6Var.f40244c, lowerCase)) {
            vf6Var.m11015b();
            vf6Var.f37004k = false;
            vf6Var.f37006m = false;
            vf6Var.f37005l = sf6Var2;
            mg8Var.m7181m(null, new xf6(121, str, lowerCase));
        }
        sf6 sf6Var4 = vf6Var.f37005l;
        vf6Var.f37005l = sf6Var;
        int iOrdinal = sf6Var.ordinal();
        bf6 bf6Var = bf6.f2585i;
        if (iOrdinal == 0) {
            vf6Var.m11015b();
            vf6Var.f37004k = false;
            vf6Var.f37006m = false;
            mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), bf6Var, false, false, null, null, 6));
        } else if (iOrdinal == 1) {
            mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), null, true, false, null, null, 119));
        } else if (iOrdinal == 2) {
            vf6Var.m11015b();
            vf6Var.f37004k = false;
            vf6Var.f37006m = false;
            mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), bf6Var, false, false, null, null, 6));
        } else {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return;
            }
            xf6 xf6Var2 = (xf6) mg8Var.getValue();
            boolean z2 = xf6Var2.f40248g != null;
            if (sf6Var4 != sf6Var3) {
                vf6Var.f37004k = z2;
                vf6Var.f37006m = vf6Var.f37002i != null;
            }
            if (z2) {
                bf6Var = xf6Var2.f40242a;
            }
            mg8Var.m7181m(null, xf6.m12125a(xf6Var2, bf6Var, z2, z2 && xf6Var2.f40246e, z2 ? xf6Var2.f40247f : null, null, 70));
        }
        vf6Var.m11018e();
    }
}
