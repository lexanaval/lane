package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b18 extends x83 implements m83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f1955p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b18(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f1955p = b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        k07 k07Var;
        Object value;
        C0785v4 c0785v4M10101d;
        EnumC0527o6 enumC0527o6;
        byte b = this.f1955p;
        Object obj3 = this.f41330j;
        switch (b) {
            case 0:
                wb4 wb4Var = (wb4) obj;
                w73 w73Var = (w73) obj2;
                wb4Var.getClass();
                w73Var.getClass();
                j18 j18Var = (j18) obj3;
                j18Var.getClass();
                l08 l08Var = j18Var.f15536b;
                id0 id0Var = l08Var.f18892b;
                C0715t8 c0715t8 = l08Var.f18893c;
                String strM7632E0 = nl8.m7632E0(wb4Var.m11450a(), ':');
                String str = !nl8.m7654p0(strM7632E0) ? strM7632E0 : null;
                if (str == null || (c0785v4M10101d = c0715t8.m10101d()) == null) {
                    k07Var = null;
                } else {
                    String strM5004m = id0Var.m5004m();
                    if (z14.m12812k(strM5004m != null ? AbstractC0454m7.m7106a(strM5004m) : null, c0785v4M10101d.f36515a)) {
                        String strM10111n = c0715t8.m10111n();
                        String str2 = c0715t8.f33509j;
                        long jM10112o = c0715t8.m10112o();
                        if (wb4Var instanceof vb4) {
                            enumC0527o6 = EnumC0527o6.f24866j;
                        } else if (wb4Var instanceof rb4) {
                            enumC0527o6 = EnumC0527o6.f24867k;
                        } else {
                            if (!(wb4Var instanceof ob4)) {
                                fr2.m3615n();
                                return null;
                            }
                            enumC0527o6 = EnumC0527o6.f24868l;
                        }
                        k07Var = new k07(new xp2(strM10111n, str2, jM10112o, enumC0527o6, str, new C0563p5(EnumC0309i9.f14078j), null, 192), c0785v4M10101d, id0Var.m5005n());
                    } else {
                        k07Var = null;
                    }
                }
                if (k07Var != null) {
                    C0785v4 c0785v4 = k07Var.f17115b;
                    xp2 xp2Var = k07Var.f17114a;
                    if (l08Var.m6437e(k07Var)) {
                        if (c0715t8.m10114q(xp2Var, c0785v4)) {
                            boolean z = false;
                            try {
                                if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                    boolean z2 = l08Var.m6437e(k07Var) && c0715t8.m10104g(xp2Var, c0785v4);
                                    if (z2) {
                                        if (!z2) {
                                            l08Var.m6433a(k07Var);
                                        }
                                        mg8 mg8Var = j18Var.f15537c;
                                        do {
                                            value = mg8Var.getValue();
                                        } while (!mg8Var.m7179k(value, e18.m2729a((e18) value, null, null, null, null, null, null, null, null, null, null, 1023)));
                                        long j = j18Var.f15539e + 1;
                                        j18Var.f15539e = j;
                                        e65.m2776G(r00.m9066R(j18Var), null, null, new C0631r(j18Var, wb4Var, k07Var, j, (nn1) null, (byte) 11), 3);
                                    } else {
                                        try {
                                            j18Var.m5473v();
                                            if (!z2) {
                                                l08Var.m6433a(k07Var);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            z = z2;
                                            k07 k07Var2 = k07Var;
                                            if (!z) {
                                                l08Var.m6433a(k07Var2);
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    l08Var.m6433a(k07Var);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            j18Var.m5473v();
                        }
                    } else {
                        j18Var.m5473v();
                    }
                } else {
                    j18Var.m5473v();
                }
                return dc9.f5870a;
            case 1:
                return ((lb0) obj3).m6682c((Long) obj, (nn1) obj2);
            default:
                return ((ig9) obj3).m5098x((String) obj, (nn1) obj2);
        }
    }
}
