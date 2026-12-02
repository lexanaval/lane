package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vy2 implements yt7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0927yz f37810a;

    /* JADX INFO: renamed from: b */
    public final b00 f37811b;

    /* JADX INFO: renamed from: c */
    public final float f37812c;

    /* JADX INFO: renamed from: d */
    public final ct1 f37813d;

    /* JADX INFO: renamed from: e */
    public final float f37814e;

    /* JADX INFO: renamed from: f */
    public final ty2 f37815f;

    public vy2(InterfaceC0927yz interfaceC0927yz, b00 b00Var, float f, ct1 ct1Var, float f2, ty2 ty2Var) {
        this.f37810a = interfaceC0927yz;
        this.f37811b = b00Var;
        this.f37812c = f;
        this.f37813d = ct1Var;
        this.f37814e = f2;
        this.f37815f = ty2Var;
    }

    /* JADX INFO: renamed from: a */
    public static int m11156a(List list, int i, int i2, int i3, ty2 ty2Var) {
        int iMo26S;
        int iMo28l;
        int iMo28l2;
        long jM5391a = j04.m5391a(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            py2 py2Var = new py2(ty2Var, ol1.m8071a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            o15 o15Var = (o15) xb1.m12061l0(0, list);
            if (o15Var != null) {
                iMo26S = o15Var.mo26S(i);
                iMo28l = o15Var.mo28l(iMo26S);
            } else {
                iMo26S = 0;
                iMo28l = 0;
            }
            boolean z = true;
            if (list.size() <= 1) {
                z = false;
            }
            int i5 = 0;
            if (py2Var.m8578b(z, 0, j04.m5391a(i, Integer.MAX_VALUE), o15Var == null ? null : new j04(j04.m5391a(iMo28l, iMo26S)), 0, 0, 0, false, false).f26484b) {
                ty2Var.getClass();
                jM5391a = jM5391a;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i9 < size) {
                    int i12 = i6 - iMo28l;
                    i9++;
                    int iMax = Math.max(i8, iMo26S);
                    o15 o15Var2 = (o15) xb1.m12061l0(i9, list);
                    if (o15Var2 != null) {
                        iMo26S = o15Var2.mo26S(i);
                        iMo28l2 = o15Var2.mo28l(iMo26S) + i2;
                    } else {
                        iMo26S = 0;
                        iMo28l2 = 0;
                    }
                    int i13 = i9 - i11;
                    int i14 = i7;
                    int i15 = iMo28l2;
                    oy2 oy2VarM8578b = py2Var.m8578b(i9 + 2 < list.size() ? z : false, i13, j04.m5391a(i12, i4), o15Var2 == null ? null : new j04(j04.m5391a(iMo28l2, iMo26S)), i14, i5, iMax, false, false);
                    if (oy2VarM8578b.f26483a) {
                        int i16 = iMax + i3 + i5;
                        py2Var.m8577a(oy2VarM8578b, o15Var2 != null, i14, i16, i12, i13);
                        int i17 = i15 - i2;
                        i7 = i14 + 1;
                        if (oy2VarM8578b.f26484b) {
                            i10 = i9;
                            i5 = i16;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        iMo28l = i17;
                        i5 = i16;
                        i8 = 0;
                    } else {
                        iMo28l = i15;
                        i6 = i12;
                        i7 = i14;
                        i8 = iMax;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                jM5391a = j04.m5391a(i5 - i3, i10);
            }
        }
        return (int) (jM5391a >> 32);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: b */
    public final void mo2146b(int i, int[] iArr, int[] iArr2, u15 u15Var) {
        this.f37810a.mo6875i(u15Var, i, iArr, u15Var.getLayoutDirection(), iArr2);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: c */
    public final long mo2147c(int i, int i2, int i3, boolean z) {
        cu7 cu7Var = au7.f1700a;
        return !z ? ol1.m8071a(i, i2, 0, i3) : e65.m2771B(i, i2, 0, i3);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: d */
    public final t15 mo2148d(final l36[] l36VarArr, u15 u15Var, final int i, final int[] iArr, int i2, final int i3, final int[] iArr2, final int i4, final int i5, final int i6) {
        final ce4 ce4Var = ce4.f4130i;
        return u15Var.mo7507T(i2, i3, xn2.f40641i, new y73() { // from class: uy2
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                z14 z14Var;
                k36 k36Var = (k36) obj;
                int[] iArr3 = iArr2;
                int i7 = iArr3 != null ? iArr3[i4] : 0;
                int i8 = i5;
                for (int i9 = i8; i9 < i6; i9++) {
                    l36 l36Var = l36VarArr[i9];
                    l36Var.getClass();
                    Object objMo31y = l36Var.mo31y();
                    zt7 zt7Var = objMo31y instanceof zt7 ? (zt7) objMo31y : null;
                    if (zt7Var == null || (z14Var = zt7Var.f43928c) == null) {
                        z14Var = this.f37813d;
                    }
                    k36Var.m6007f(l36Var, iArr[i9 - i8], z14Var.mo582h(i3, l36Var.mo3180X(), ce4Var, l36Var, i) + i7, 0.0f);
                }
                return dc9.f5870a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy2)) {
            return false;
        }
        vy2 vy2Var = (vy2) obj;
        return this.f37810a.equals(vy2Var.f37810a) && this.f37811b.equals(vy2Var.f37811b) && gb2.m3991c(this.f37812c, vy2Var.f37812c) && this.f37813d.equals(vy2Var.f37813d) && gb2.m3991c(this.f37814e, vy2Var.f37814e) && z14.m12812k(this.f37815f, vy2Var.f37815f);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: h */
    public final int mo2149h(l36 l36Var) {
        return l36Var.mo3180X();
    }

    public final int hashCode() {
        return this.f37815f.hashCode() + ((((((Float.hashCode(this.f37814e) + ((this.f37813d.f5073p.hashCode() + ml1.m7213a(this.f37812c, (this.f37811b.hashCode() + ((this.f37810a.hashCode() + 38161) * 31)) * 31, 31)) * 31)) * 31) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: j */
    public final int mo2150j(l36 l36Var) {
        return l36Var.mo3181Z();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f37810a + ", verticalArrangement=" + this.f37811b + ", mainAxisSpacing=" + gb2.m3992d(this.f37812c) + ", crossAxisAlignment=" + this.f37813d + ", crossAxisArrangementSpacing=" + gb2.m3992d(this.f37814e) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f37815f + ")";
    }
}
