package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ yw8 f41706m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ float f41707n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ short f41708o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yd3(yw8 yw8Var, float f, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f41706m = yw8Var;
        this.f41707n = f;
        this.f41708o = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((yd3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new yd3(this.f41706m, this.f41707n, this.f41708o, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        double d;
        double d2;
        yy4.m12769w(obj);
        yw8 yw8Var = this.f41706m;
        int[] iArr = yw8Var.f42477a;
        int i = yw8Var.f42478b;
        int i2 = yw8Var.f42479c;
        float f = yw8Var.f42480d;
        float f2 = this.f41707n * f;
        if (i <= 0 || i2 <= 0 || iArr.length != i * i2) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        short s = this.f41708o;
        boolean z = true;
        if (1 > s || s >= 100001 || Math.abs(f2) > Float.MAX_VALUE || f2 <= 0.0f) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        float f3 = i;
        float f4 = i2;
        float fMax = Math.max(f2, (float) Math.sqrt((f3 * f4) / s));
        while (true) {
            d = f3 / fMax;
            d2 = f4 / fMax;
            boolean z2 = z;
            if (((long) ((int) Math.ceil(d))) * ((long) ((int) Math.ceil(d2))) <= s) {
                break;
            }
            fMax *= 1.01f;
            z = z2;
        }
        int iCeil = (int) Math.ceil(d);
        int iCeil2 = (int) Math.ceil(d2);
        float[] fArr = new float[iCeil * iCeil2 * 7];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iCeil2) {
            int i5 = 0;
            while (i5 < iCeil) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 >= 3) {
                        break;
                    }
                    int i8 = 0;
                    for (int i9 = 3; i8 < i9; i9 = 3) {
                        int[] iArr2 = iArr;
                        int i10 = i;
                        i7 += iArr2[(Math.min(i2 - 1, (int) Math.floor((((i6 + 0.5f) * fMax) / 3.0f) + (i3 * fMax))) * i10) + Math.min(i - 1, (int) Math.floor((((i8 + 0.5f) * fMax) / 3.0f) + (i5 * fMax)))] >>> 24;
                        i8++;
                        f = f;
                        iArr = iArr2;
                        iCeil = iCeil;
                        i = i10;
                    }
                    i6++;
                }
                int i11 = iCeil;
                float f5 = f;
                int[] iArr3 = iArr;
                int i12 = i;
                float f6 = i7 / 2295.0f;
                if (f6 >= 0.06f) {
                    int i13 = i4 * 7;
                    float f7 = fMax / 2.0f;
                    float f8 = (i5 * fMax) + f7;
                    float f9 = (i3 * fMax) + f7;
                    fArr[i13] = f8;
                    fArr[i13 + 1] = f9;
                    fArr[i13 + 4] = f8;
                    fArr[i13 + 5] = f9;
                    fArr[i13 + 6] = ((float) Math.sqrt(nv4.m7751j(f6, 0.0f, 1.0f))) * fMax * 0.56f;
                    i4++;
                }
                i5++;
                f = f5;
                iArr = iArr3;
                iCeil = i11;
                i = i12;
            }
            i3++;
            i = i;
        }
        float f10 = f;
        float[] fArrCopyOf = Arrays.copyOf(fArr, i4 * 7);
        ja2 ja2Var = new ja2(fArrCopyOf, fMax);
        if (f10 == 1.0f) {
            return ja2Var;
        }
        for (int i14 = 0; i14 < fArrCopyOf.length; i14 += 7) {
            fArrCopyOf[i14] = fArrCopyOf[i14] / f10;
            int i15 = i14 + 1;
            fArrCopyOf[i15] = fArrCopyOf[i15] / f10;
            int i16 = i14 + 4;
            fArrCopyOf[i16] = fArrCopyOf[i16] / f10;
            int i17 = i14 + 5;
            fArrCopyOf[i17] = fArrCopyOf[i17] / f10;
            int i18 = i14 + 6;
            fArrCopyOf[i18] = fArrCopyOf[i18] / f10;
        }
        return new ja2(fArrCopyOf, ja2Var.f15955b / f10);
    }
}
