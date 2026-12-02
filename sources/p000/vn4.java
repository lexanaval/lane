package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vn4 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final ce5 f37331b;

    public vn4() {
        ce5 ce5Var = o04.f24623a;
        this.f37331b = new ce5();
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        ce5 ce5Var = this.f37331b;
        int[] iArr = ce5Var.f23082b;
        Object[] objArr = ce5Var.f23083c;
        long[] jArr = ce5Var.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        pe5 pe5Var = (pe5) objArr[i4];
                        Object[] objArr2 = pe5Var.f27193a;
                        int i6 = pe5Var.f27194b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            un4 un4Var = (un4) objArr2[i7];
                            u61 u61Var = un4Var.f35920d;
                            if (u61Var != null) {
                                u61Var.cancel();
                            }
                            un4Var.f35920d = null;
                            b05 b05Var = (b05) un4Var.f35917a.f5083j;
                            b05Var.f1930j = true;
                            b05Var.f1929i = false;
                            b05Var.m789a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
