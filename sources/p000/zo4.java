package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zo4 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f43683a;

    /* JADX INFO: renamed from: b */
    public final Object f43684b;

    public /* synthetic */ zo4(Object obj, byte b) {
        this.f43683a = b;
        this.f43684b = obj;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        int i;
        Float fValueOf;
        int iMax;
        int iMax2;
        int i2;
        int i3;
        int iM5435C;
        byte b = this.f43683a;
        xn2 xn2Var = xn2.f40641i;
        switch (b) {
            case 0:
                return u15Var.mo7507T(nl1.m7603h(j), nl1.m7602g(j), xn2Var, new sa3(list, this, (byte) 29));
            default:
                dc8 dc8Var = (dc8) this.f43684b;
                byte b2 = dc8Var.f5851a;
                float[] fArr = dc8Var.f5857g;
                bv5 bv5Var = dc8Var.f5863m;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    o15 o15Var = (o15) list.get(i4);
                    if (C0860x5.m11872z(o15Var) == ub8.f35399i) {
                        final l36 l36VarMo30s = o15Var.mo30s(j);
                        int size2 = list.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            o15 o15Var2 = (o15) list.get(i5);
                            if (C0860x5.m11872z(o15Var2) == ub8.f35400j) {
                                int i6 = 1;
                                bv5 bv5Var2 = bv5.f3294i;
                                l36 l36VarMo30s2 = bv5Var == bv5Var2 ? o15Var2.mo30s(nl1.m7596a(ol1.m8080j(0, -l36VarMo30s.f19044j, 1, j), 0, 0, 0, 0, 14)) : o15Var2.mo30s(nl1.m7596a(ol1.m8080j(-l36VarMo30s.f19043i, 0, 2, j), 0, 0, 0, 0, 11));
                                final ak7 ak7Var = new ak7();
                                fb1 fb1Var = dc8Var.f5853c;
                                float f = fb1Var.f9141a;
                                float f2 = fb1Var.f9142b;
                                float fM7751j = nv4.m7751j(dc8Var.f5854d.m4324h(), f, f2);
                                float f3 = f2 - f;
                                float fM7751j2 = nv4.m7751j(f3 == 0.0f ? 0.0f : (fM7751j - f) / f3, 0.0f, 1.0f);
                                fArr.getClass();
                                if (fArr.length == 0) {
                                    fValueOf = null;
                                    i = 0;
                                } else {
                                    i = 0;
                                    fValueOf = Float.valueOf(fArr[0]);
                                }
                                if (!z14.m12810i(fM7751j2, fValueOf) && !z14.m12810i(fM7751j2, r00.m9070V(fArr))) {
                                    i6 = i;
                                }
                                int iMo3179W = l36VarMo30s2.mo3179W(bc8.f2475c);
                                if (iMo3179W != Integer.MIN_VALUE) {
                                    i = iMo3179W;
                                }
                                if (bv5Var == bv5Var2) {
                                    iMax = Math.max(l36VarMo30s2.f19043i, l36VarMo30s.f19043i);
                                    int i7 = l36VarMo30s.f19044j;
                                    int i8 = l36VarMo30s2.f19044j;
                                    iMax2 = i7 + i8;
                                    i2 = (iMax - l36VarMo30s2.f19043i) / 2;
                                    i3 = i7 / 2;
                                    iM5435C = (iMax - l36VarMo30s.f19043i) / 2;
                                    ak7Var.f987i = (b2 <= 0 || i6 != 0) ? j15.m5435C(i8 * fM7751j2) : j15.m5435C((i8 - (i << 1)) * fM7751j2) + i;
                                } else {
                                    iMax = l36VarMo30s.f19043i + l36VarMo30s2.f19043i;
                                    iMax2 = Math.max(l36VarMo30s2.f19044j, l36VarMo30s.f19044j);
                                    i2 = l36VarMo30s.f19043i / 2;
                                    i3 = (iMax2 - l36VarMo30s2.f19044j) / 2;
                                    iM5435C = (b2 <= 0 || i6 != 0) ? j15.m5435C(l36VarMo30s2.f19043i * fM7751j2) : j15.m5435C((l36VarMo30s2.f19043i - (i << 1)) * fM7751j2) + i;
                                    ak7Var.f987i = (iMax2 - l36VarMo30s.f19044j) / 2;
                                }
                                final int i9 = i3;
                                final int i10 = i2;
                                final int i11 = iM5435C;
                                dc8Var.f5858h.m4728i(iMax);
                                dc8Var.f5859i.m4728i(iMax2);
                                final l36 l36Var = l36VarMo30s2;
                                return u15Var.mo7507T(iMax, iMax2, xn2Var, new y73() { // from class: zb8
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        k36 k36Var = (k36) obj;
                                        k36.m5998j(k36Var, l36Var, i10, i9);
                                        k36.m5998j(k36Var, l36VarMo30s, i11, ak7Var.f987i);
                                        return dc9.f5870a;
                                    }
                                });
                            }
                        }
                        rp4.m9373b("Collection contains no element matching the predicate.");
                        fr2.m3617p();
                        return null;
                    }
                }
                rp4.m9373b("Collection contains no element matching the predicate.");
                fr2.m3617p();
                return null;
        }
    }
}
