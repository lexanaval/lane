package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class el1 {

    /* JADX INFO: renamed from: a */
    public final qc1 f7911a;

    /* JADX INFO: renamed from: b */
    public final qc1 f7912b;

    /* JADX INFO: renamed from: c */
    public final qc1 f7913c;

    /* JADX INFO: renamed from: d */
    public final float[] f7914d;

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Illegal instructions before constructor call */
    public el1(qc1 qc1Var, qc1 qc1Var2, int i) {
        zl9 zl9Var;
        float[] fArrM13048a;
        qc1 qc1VarM7874t = ds7.m2506y(qc1Var.f28593b, 12884901888L) ? o99.m7874t(qc1Var) : qc1Var;
        qc1 qc1VarM7874t2 = ds7.m2506y(qc1Var2.f28593b, 12884901888L) ? o99.m7874t(qc1Var2) : qc1Var2;
        float[] fArrM13048a2 = zl5.f43560u;
        float[] fArr = null;
        if (i == 3) {
            boolean zM2506y = ds7.m2506y(qc1Var.f28593b, 12884901888L);
            boolean zM2506y2 = ds7.m2506y(qc1Var2.f28593b, 12884901888L);
            if (zM2506y) {
                if (!zM2506y2) {
                    zl9Var = ((ir7) qc1Var).f15064d;
                    if (zM2506y) {
                        fArrM13048a = zl9Var.m13048a();
                    } else {
                        fArrM13048a = fArrM13048a2;
                    }
                    fArrM13048a2 = zM2506y2 ? zl9Var.m13048a() : fArrM13048a2;
                    fArr = new float[]{fArrM13048a[0] / fArrM13048a2[0], fArrM13048a[1] / fArrM13048a2[1], fArrM13048a[2] / fArrM13048a2[2]};
                }
            } else if (zM2506y2) {
                qc1Var = qc1Var2;
                zl9Var = ((ir7) qc1Var).f15064d;
                if (zM2506y) {
                    fArrM13048a = zl9Var.m13048a();
                } else {
                    fArrM13048a = fArrM13048a2;
                }
                if (zM2506y2) {
                }
                fArr = new float[]{fArrM13048a[0] / fArrM13048a2[0], fArrM13048a[1] / fArrM13048a2[1], fArrM13048a[2] / fArrM13048a2[2]};
            }
        }
        this(qc1Var2, qc1VarM7874t, qc1VarM7874t2, fArr);
    }

    /* JADX INFO: renamed from: a */
    public long mo1810a(long j) {
        float fM1010h = bc1.m1010h(j);
        float fM1009g = bc1.m1009g(j);
        float fM1007e = bc1.m1007e(j);
        float fM1006d = bc1.m1006d(j);
        qc1 qc1Var = this.f7912b;
        long jMo5253d = qc1Var.mo5253d(fM1010h, fM1009g, fM1007e);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo5253d >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo5253d & 4294967295L));
        float fMo5254e = qc1Var.mo5254e(fM1010h, fM1009g, fM1007e);
        float[] fArr = this.f7914d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo5254e *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.f7913c.mo5255f(f, f2, fMo5254e, fM1006d, this.f7911a);
    }

    public el1(qc1 qc1Var, qc1 qc1Var2, qc1 qc1Var3, float[] fArr) {
        this.f7911a = qc1Var;
        this.f7912b = qc1Var2;
        this.f7913c = qc1Var3;
        this.f7914d = fArr;
    }
}
