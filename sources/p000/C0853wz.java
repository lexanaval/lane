package p000;

/* JADX INFO: renamed from: wz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0853wz implements InterfaceC0927yz {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39462i;

    public /* synthetic */ C0853wz(byte b) {
        this.f39462i = b;
    }

    @Override // p000.InterfaceC0927yz
    /* JADX INFO: renamed from: i */
    public final void mo6875i(e42 e42Var, int i, int[] iArr, ce4 ce4Var, int[] iArr2) {
        byte b = this.f39462i;
        ce4 ce4Var2 = ce4.f4130i;
        int i2 = 0;
        switch (b) {
            case 0:
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i2 < length) {
                    int i5 = iArr[i2];
                    iArr2[i3] = i4;
                    i4 += i5;
                    i2++;
                    i3++;
                }
                break;
            case 1:
                int i6 = 0;
                for (int i7 : iArr) {
                    i6 += i7;
                }
                int i8 = i - i6;
                int length2 = iArr.length;
                int i9 = 0;
                while (i2 < length2) {
                    int i10 = iArr[i2];
                    iArr2[i9] = i8;
                    i8 += i10;
                    i2++;
                    i9++;
                }
                break;
            case 2:
                if (ce4Var == ce4Var2) {
                    r00.m9076a0(i, iArr, iArr2, false);
                } else {
                    r00.m9074Z(iArr, iArr2, true);
                }
                break;
            default:
                if (ce4Var == ce4Var2) {
                    r00.m9074Z(iArr, iArr2, false);
                } else {
                    r00.m9076a0(i, iArr, iArr2, true);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f39462i) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
