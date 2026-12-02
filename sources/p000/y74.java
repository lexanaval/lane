package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y74 implements se2 {

    /* JADX INFO: renamed from: a */
    public final x74 f41448a;

    public y74(x74 x74Var) {
        this.f41448a = x74Var;
    }

    @Override // p000.se2, p000.InterfaceC0181et
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ri9 mo704a(l99 l99Var) {
        int[] iArr;
        Object[] objArr;
        x74 x74Var = this.f41448a;
        ce5 ce5Var = x74Var.f39873b;
        be5 be5Var = new be5(ce5Var.f23085e + 2);
        ce5 ce5Var2 = new ce5(ce5Var.f23085e);
        int[] iArr2 = ce5Var.f23082b;
        Object[] objArr2 = ce5Var.f23083c;
        long[] jArr = ce5Var.f23081a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            w74 w74Var = (w74) objArr2[i5];
                            be5Var.m1122a(i6);
                            ce5Var2.m1685i(i6, new qi9((AbstractC0476mt) l99Var.f19430a.mo37c(w74Var.f38328a), w74Var.f38329b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!ce5Var.m7395a(0)) {
            int i7 = be5Var.f2555b;
            if (i7 < 0) {
                fr2.m3616o("Index must be between 0 and size");
                return null;
            }
            be5Var.m1123b(i7 + 1);
            int[] iArr3 = be5Var.f2554a;
            int i8 = be5Var.f2555b;
            if (i8 != 0) {
                r00.m9107q(1, 0, i8, iArr3, iArr3);
            }
            iArr3[0] = 0;
            be5Var.f2555b++;
        }
        if (!ce5Var.m7395a(x74Var.f39872a)) {
            be5Var.m1122a(x74Var.f39872a);
        }
        int i9 = be5Var.f2555b;
        if (i9 != 0) {
            int[] iArr4 = be5Var.f2554a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i9);
        }
        return new ri9(be5Var, ce5Var2, x74Var.f39872a, cf2.f4166c);
    }
}
