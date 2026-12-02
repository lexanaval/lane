package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x84 implements fx2, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39952i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l86 f39953j;

    public /* synthetic */ x84(l86 l86Var, byte b) {
        this.f39952i = b;
        this.f39953j = l86Var;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        switch (this.f39952i) {
            case 0:
                return new C0567p9(2, this.f39953j, l86.class, "setAudioSettings", "setAudioSettings(Lcom/skiy/lane/player/PlaybackAudioSettings;)V", 4);
            default:
                return new C0567p9(2, this.f39953j, l86.class, "onEngineState", "onEngineState(Lcom/skiy/lane/player/PlaybackEngineState;)V", 4);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f39952i) {
            case 0:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            default:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.f39952i) {
            case 0:
                break;
        }
        return mo2293a().hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:166:0x031f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0344  */
    /* JADX WARN: Code duplicated, block: B:186:0x035c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0361  */
    /* JADX WARN: Code duplicated, block: B:190:0x0365  */
    /* JADX WARN: Code duplicated, block: B:192:0x0371  */
    /* JADX WARN: Code duplicated, block: B:199:0x0383 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x0388  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:214:0x03df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:224:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:227:0x0400  */
    /* JADX WARN: Code duplicated, block: B:230:0x0408  */
    /* JADX WARN: Code duplicated, block: B:232:0x0411  */
    /* JADX WARN: Code duplicated, block: B:236:0x041b  */
    /* JADX WARN: Code duplicated, block: B:239:0x0433  */
    /* JADX WARN: Code duplicated, block: B:289:0x0518  */
    /* JADX WARN: Code duplicated, block: B:291:0x051b  */
    /* JADX WARN: Code duplicated, block: B:295:0x0526  */
    /* JADX WARN: Code duplicated, block: B:296:0x0534  */
    /* JADX WARN: Code duplicated, block: B:298:0x0541  */
    /* JADX WARN: Code duplicated, block: B:299:0x0547  */
    /* JADX WARN: Code duplicated, block: B:300:0x0549  */
    /* JADX WARN: Code duplicated, block: B:303:0x0558  */
    /* JADX WARN: Code duplicated, block: B:305:0x055e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0564 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x0566  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        dc9 dc9Var;
        boolean z;
        sa6 sa6Var;
        vo2 vo2Var;
        vo2 vo2Var2;
        boolean z2;
        e19 e19Var;
        xa6 xa6Var;
        int i;
        xa6 xa6Var2;
        xa6 xa6Var3;
        xa6 xa6Var4;
        q86 q86Var;
        xa6 xa6Var5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j;
        long j2;
        String strM5641b;
        String str;
        boolean z7;
        sa6 sa6Var2;
        xa6 xa6Var6;
        boolean z8;
        t96 t96Var;
        l86 l86Var;
        l86 l86Var2;
        xf8 xf8Var;
        int i2;
        String strM1603b;
        u62 u62Var;
        p34 p34Var;
        j39 j39VarM9709c;
        Long lValueOf;
        o86 o86Var;
        byte b = this.f39952i;
        dc9 dc9Var2 = dc9.f5870a;
        switch (b) {
            case 0:
                v56 v56Var = (v56) obj;
                v56Var.getClass();
                long jM7754m = nv4.m7754m(v56Var.f36624b, 0L, 12000L);
                l86 l86Var3 = this.f39953j;
                v56 v56VarM10956a = v56.m10956a(v56Var, false, jM7754m, false, false, l86Var3.f19334R.f36627e, 13);
                l86Var3.f19334R = v56VarM10956a;
                if (!v56VarM10956a.f36623a || v56VarM10956a.f36624b == 0) {
                    xf8 xf8Var2 = l86Var3.f19330P;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    l86Var3.f19330P = null;
                }
                p86 p86Var = l86Var3.f19353b;
                v56 v56Var2 = l86Var3.f19334R;
                wh5 wh5Var = (wh5) p86Var;
                wh5Var.getClass();
                v56Var2.getClass();
                if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                    wh5Var.f38764w.mo3253d(new qh5((Object) wh5Var, (Object) v56Var2, (byte) 1));
                }
                return dc9Var2;
            default:
                q86 q86Var2 = (q86) obj;
                l86 l86Var4 = this.f39953j;
                l58 l58Var = l86Var4.f19351a;
                mg8 mg8Var = l86Var4.f19397x;
                p86 p86Var2 = l86Var4.f19353b;
                se7 se7Var = l86Var4.f19399y;
                bc0 bc0Var = l86Var4.f19338T;
                if (bc0Var != null) {
                    yq7 yq7Var = q86Var2.f28517f;
                    if (z14.m12812k(yq7Var != null ? yq7Var.f42250a : null, (String) bc0Var.f2442d)) {
                        l86Var4.m6609B(q86Var2.f28517f.f42251b);
                    } else {
                        int iOrdinal = q86Var2.f28512a.ordinal();
                        if (iOrdinal != 0) {
                            o86Var = iOrdinal != 4 ? o86.f24992j : o86.f24995m;
                        } else {
                            o86Var = o86.f24996n;
                        }
                        l86Var4.m6661u(o86Var);
                    }
                }
                mg8 mg8Var2 = se7Var.f32186i;
                sa6 sa6Var3 = (sa6) mg8Var2.getValue();
                j39 j39VarM9709c2 = sa6Var3.m9709c();
                boolean z9 = sa6Var3.f32010d;
                e19 e19Var2 = sa6Var3.f32021o;
                boolean z10 = sa6Var3.f32011e;
                xa6 xa6Var7 = sa6Var3.f32009c;
                if (j39VarM9709c2 == null || l86Var4.f19389t || xa6Var7 == xa6.f40017j) {
                    dc9Var = dc9Var2;
                } else {
                    boolean zM2731a = e19Var2.m2731a();
                    vo2 vo2Var3 = vo2.f37351k;
                    if (!zM2731a && l86Var4.f19318J == null && q86Var2.f28512a == vo2Var3) {
                        z = z10;
                        long j3 = q86Var2.f28515d;
                        if (j3 > 0) {
                            l86Var4.f19322L = j3;
                        }
                    } else {
                        z = z10;
                    }
                    d76 d76Var = l86Var4.f19318J;
                    vo2 vo2Var4 = vo2.f37352l;
                    vo2 vo2Var5 = vo2.f37353m;
                    if (d76Var != null) {
                        vo2 vo2Var6 = q86Var2.f28512a;
                        if (vo2Var6 == vo2Var3) {
                            long j4 = q86Var2.f28515d;
                            if (j4 > 0) {
                                dc9Var = dc9Var2;
                                l86Var4.f19318J = null;
                                l86Var4.f19320K = null;
                                Double d = d76Var.f5635a;
                                long jM7750i = d != null ? (long) (nv4.m7750i(d.doubleValue(), 0.0d, 1.0d) * q86Var2.f28515d) : nv4.m7754m(d76Var.f5636b, 0L, j4);
                                sa6 sa6VarM9707a = sa6.m9707a(sa6Var3, null, 0, null, false, false, jM7750i, q86Var2.f28515d, null, null, false, null, null, null, null, null, null, null, null, null, null, false, 2097055);
                                mg8Var.getClass();
                                mg8Var.m7181m(null, sa6VarM9707a);
                                wh5 wh5Var2 = (wh5) p86Var2;
                                wh5Var2.m11524i(jM7750i);
                                l86Var4.f19325M0 = jM7750i;
                                g66 g66Var = l86Var4.f19321K0;
                                if (g66Var != null) {
                                    g66Var.m3952k(jM7750i);
                                }
                                if (l86Var4.f19327N0) {
                                    wh5Var2.m11522g();
                                }
                            } else {
                                l86Var4 = l86Var4;
                            }
                        }
                        dc9Var = dc9Var2;
                        sa6Var = sa6Var3;
                        if (vo2Var6 == vo2Var5 || vo2Var6 == vo2Var4) {
                            l86Var4.f19318J = null;
                        }
                    } else {
                        dc9Var = dc9Var2;
                        sa6Var = sa6Var3;
                    }
                    vo2 vo2Var7 = q86Var2.f28512a;
                    boolean z11 = q86Var2.f28513b;
                    vo2 vo2Var8 = vo2.f37349i;
                    if (vo2Var7 != vo2Var8 || !l86Var4.f19400y0) {
                        boolean z12 = l86Var4.f19400y0 && (vo2Var7 == vo2.f37350j || vo2Var7 == vo2Var5);
                        if (vo2Var7 == vo2Var3 || vo2Var7 == vo2Var4) {
                            l86Var4.f19400y0 = false;
                        }
                        int iOrdinal2 = vo2Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            l86Var4.m6663v(l86Var4.f19361f, o86.f24996n);
                        } else if (iOrdinal2 == 3) {
                            l86Var4.m6663v(l86Var4.f19361f, o86.f24992j);
                        } else if (iOrdinal2 != 4) {
                            l86Var4.f19361f.m10624g(vo2Var7 == vo2Var3 && z11);
                        } else {
                            l86Var4.m6663v(l86Var4.f19361f, o86.f24995m);
                        }
                        if (vo2Var7 != vo2Var3 || l86Var4.f19396w0) {
                            vo2Var = vo2Var3;
                            vo2Var2 = vo2Var5;
                            z2 = z9;
                            e19Var = e19Var2;
                        } else {
                            l86Var4.f19396w0 = true;
                            yy8 yy8Var = l86Var4.f19394v0;
                            l86 l86Var5 = l86Var4;
                            if (yy8Var != null) {
                                lValueOf = Long.valueOf(re2.m9258d(yy8.m12773a(yy8Var.f42536i)));
                                vo2Var2 = vo2Var5;
                            } else {
                                vo2Var2 = vo2Var5;
                                lValueOf = null;
                            }
                            z2 = z9;
                            vo2Var = vo2Var3;
                            e19Var = e19Var2;
                            l86Var4 = l86Var5;
                            l86.m6596S(l86Var4, 6, 2, lValueOf, null, 24);
                        }
                        if (z11 != 0 && !l86Var4.f19398x0) {
                            l86Var4.f19398x0 = true;
                            yy8 yy8Var2 = l86Var4.f19394v0;
                            l86.m6596S(l86Var4, 7, 2, yy8Var2 != null ? Long.valueOf(re2.m9258d(yy8.m12773a(yy8Var2.f42536i))) : null, null, 24);
                        }
                        xa6 xa6Var8 = xa6.f40021n;
                        if (vo2Var7 != vo2Var2 || xa6Var7 == xa6Var8) {
                            xa6Var = xa6Var8;
                            i = 1;
                        } else {
                            yy8 yy8Var3 = l86Var4.f19394v0;
                            xa6Var = xa6Var8;
                            l86.m6596S(l86Var4, 12, 3, yy8Var3 != null ? Long.valueOf(re2.m9258d(yy8.m12773a(yy8Var3.f42536i))) : null, 13, 16);
                            i = 1;
                            l86Var4.f19305C0 = true;
                        }
                        int iOrdinal3 = vo2Var7.ordinal();
                        xa6 xa6Var9 = xa6.f40018k;
                        xa6 xa6Var10 = xa6.f40019l;
                        xa6 xa6Var11 = xa6.f40020m;
                        if (iOrdinal3 == 0) {
                            xa6Var2 = xa6Var;
                        } else if (iOrdinal3 == i) {
                            xa6Var2 = xa6Var9;
                        } else if (iOrdinal3 == 2) {
                            xa6Var2 = xa6Var10;
                        } else if (iOrdinal3 != 3) {
                            if (iOrdinal3 != 4) {
                                fr2.m3615n();
                                return null;
                            }
                            xa6Var2 = xa6Var;
                        } else {
                            xa6Var2 = xa6Var11;
                        }
                        if (xa6Var2 != xa6Var9 || xa6Var7 == xa6Var9) {
                            xa6Var3 = xa6Var11;
                            xa6Var4 = xa6Var2;
                        } else {
                            xa6Var3 = xa6Var11;
                            xa6Var4 = xa6Var2;
                            l86.m6596S(l86Var4, 8, 0, null, null, 30);
                        }
                        if (xa6Var4 == xa6Var3 && xa6Var7 != xa6Var3) {
                            l86.m6596S(l86Var4, 11, 2, null, null, 28);
                            l86Var4.f19305C0 = true;
                        }
                        e19 e19Var3 = e19.f7035j;
                        if (vo2Var7 == vo2Var2 && xa6Var7 != xa6Var && (j39VarM9709c = sa6Var.m9709c()) != null) {
                            String str2 = j39VarM9709c.f15651a;
                            String str3 = l86Var4.m6618N(sa6Var.f32008b).f15858a;
                            kg8 kg8Var = l58Var.f19179m;
                            dz3 dz3Var = l58Var.f19168b;
                            str2.getClass();
                            if (e19Var == e19Var3) {
                                String str4 = (String) kg8Var.getValue();
                                xk7 xk7Var = db6.f5817a;
                                String strM7661w0 = str3 != null ? nl8.m7661w0(str3, "downloaded:playlist:") : null;
                                Iterator it = cb6.f4043q.iterator();
                                while (it.hasNext()) {
                                    dz3.m2682t(dz3Var, str4, str2, strM7661w0, null, (cb6) it.next(), 8);
                                }
                            } else {
                                dz3.m2682t(dz3Var, (String) kg8Var.getValue(), str2, null, e19Var, null, 16);
                            }
                        }
                        l86Var4.m6608A(vo2Var7 == vo2Var && z11 != 0);
                        if (xa6Var4 == xa6Var3 || xa6Var4 == xa6Var) {
                            q86Var = q86Var2;
                            xa6Var5 = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0324: MOVE (r6v4 'xa6Var5' xa6) = (r16v1 xa6) (LINE:805) in method: x84.j(java.lang.Object, nn1):java.lang.Object, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v1 xa6
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 1492
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: p000.x84.mo104j(java.lang.Object, nn1):java.lang.Object");
                        }
                    }
