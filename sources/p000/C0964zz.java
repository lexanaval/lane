package p000;

/* JADX INFO: renamed from: zz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0964zz implements InterfaceC0927yz, b00 {

    /* JADX INFO: renamed from: i */
    public final float f44121i;

    /* JADX INFO: renamed from: j */
    public final boolean f44122j;

    /* JADX INFO: renamed from: k */
    public final a00 f44123k;

    /* JADX INFO: renamed from: l */
    public final float f44124l;

    public C0964zz(float f, boolean z, a00 a00Var) {
        this.f44121i = f;
        this.f44122j = z;
        this.f44123k = a00Var;
        this.f44124l = f;
    }

    @Override // p000.InterfaceC0927yz, p000.b00
    /* JADX INFO: renamed from: a */
    public final float mo734a() {
        return this.f44124l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0964zz)) {
            return false;
        }
        C0964zz c0964zz = (C0964zz) obj;
        return gb2.m3991c(this.f44121i, c0964zz.f44121i) && this.f44122j == c0964zz.f44122j && z14.m12812k(this.f44123k, c0964zz.f44123k);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Float.hashCode(this.f44121i) * 31, 31, this.f44122j);
        a00 a00Var = this.f44123k;
        return iM11683b + (a00Var == null ? 0 : a00Var.hashCode());
    }

    @Override // p000.InterfaceC0927yz
    /* JADX INFO: renamed from: i */
    public final void mo6875i(e42 e42Var, int i, int[] iArr, ce4 ce4Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iMo849H0 = e42Var.mo849H0(this.f44121i);
            boolean z = this.f44122j && ce4Var == ce4.f4131j;
            if (z) {
                int length = iArr.length;
                int i3 = 0;
                int iMin = 0;
                int i4 = 0;
                while (i3 < length) {
                    int iMax = Math.max(0, i - iArr[i3]);
                    iArr2[i4] = iMax;
                    iMin = Math.min(iMo849H0, iMax);
                    i = iArr2[i4] - iMin;
                    i3++;
                    i4++;
                }
                i2 = i + iMin;
            } else {
                int length2 = iArr.length;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i5 < length2) {
                    int i9 = iArr[i5];
                    int iMin2 = Math.min(i6, i - i9);
                    iArr2[i8] = iMin2;
                    int iMin3 = Math.min(iMo849H0, (i - iMin2) - i9);
                    int i10 = iArr2[i8] + i9 + iMin3;
                    i5++;
                    i7 = iMin3;
                    i6 = i10;
                    i8++;
                }
                i2 = i - (i6 - i7);
            }
            a00 a00Var = this.f44123k;
            if (a00Var == null || i2 <= 0) {
                return;
            }
            int iMo2h = a00Var.mo2h(i2, ce4Var);
            if (z) {
                iMo2h -= i2;
            }
            if (iMo2h != 0) {
                int length3 = iArr2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    iArr2[i11] = iArr2[i11] + iMo2h;
                }
            }
        }
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: o */
    public final void mo735o(e42 e42Var, int i, int[] iArr, int[] iArr2) {
        mo6875i(e42Var, i, iArr, ce4.f4130i, iArr2);
    }

    public final String toString() {
        return (this.f44122j ? "" : "Absolute") + "Arrangement#spacedAligned(" + gb2.m3992d(this.f44121i) + ", " + this.f44123k + ")";
    }
}
