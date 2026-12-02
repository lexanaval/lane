package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bz3 extends i78 {

    /* JADX INFO: renamed from: i */
    public final f78 f3462i;

    /* JADX INFO: renamed from: j */
    public final C0617qm f3463j;

    /* JADX INFO: renamed from: k */
    public p01 f3464k;

    /* JADX INFO: renamed from: l */
    public aj1 f3465l;

    public bz3(f78 f78Var, cr4 cr4Var) {
        super(cr4Var);
        this.f3462i = f78Var;
        this.f3463j = zl5.m13028g();
    }

    @Override // p000.i78
    /* JADX INFO: renamed from: a */
    public final void mo1385a(md2 md2Var, long j, long j2, C0951zm c0951zm) {
        p01 p01Var;
        C0617qm c0617qm;
        C0765ul c0765ulM13025d;
        f78 f78Var = this.f3462i;
        float fMo859r0 = md2Var.mo859r0(f78Var.f8940a);
        float fMo859r1 = md2Var.mo859r0(f78Var.f8941b);
        long j3 = f78Var.f8942c;
        float fMo859r2 = md2Var.mo859r0(ib2.m4924a(j3));
        float fMo859r3 = md2Var.mo859r0(ib2.m4925b(j3));
        C0617qm c0617qm2 = this.f3463j;
        if (c0951zm != null) {
            int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j >> 32)));
            int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j & 4294967295L)));
            if (fMo859r1 > 0.0f) {
                uj7 uj7VarM13054f = c0951zm.m13054f();
                float f = uj7VarM13054f.f35801c - uj7VarM13054f.f35799a;
                float f2 = uj7VarM13054f.f35802d - uj7VarM13054f.f35800b;
                c0765ulM13025d = zl5.m13025d((int) Math.ceil(f), (int) Math.ceil(f2), 1, 24);
                C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                c0617qm = c0617qm2;
                c0725tiM10713a.mo9337e(c0951zm, c0617qm);
                c0725tiM10713a.mo9346n(0.0f, 0.0f, f, f2, 1);
                iz1.m5369s(c0617qm, 0, null, 5);
                c0617qm.m8766q(fMo859r1 * 2.0f);
                c0725tiM10713a.mo9337e(c0951zm, c0617qm);
            } else {
                c0617qm = c0617qm2;
                c0765ulM13025d = null;
            }
            int iCeil3 = ((int) Math.ceil(fMo859r0)) << 1;
            C0765ul c0765ulM13025d2 = zl5.m13025d(iCeil + iCeil3, iCeil2 + iCeil3, 1, 24);
            Bitmap bitmap = c0765ulM13025d2.f35826a;
            C0725ti c0725tiM10713a2 = AbstractC0762ui.m10713a(c0765ulM13025d2);
            if (c0765ulM13025d != null) {
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                iz1.m5369s(c0617qm, 0, null, 15);
                c0725tiM10713a2.f33971a.drawRect(0.0f, 0.0f, width, height, (Paint) c0617qm.f28970b);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMo859r2)) << 32) | (((long) Float.floatToRawIntBits(fMo859r3)) & 4294967295L);
                iz1.m5369s(c0617qm, 11, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 9);
                c0725tiM10713a2.mo9348p(c0765ulM13025d, jFloatToRawIntBits, c0617qm);
                p01Var = new p01(v15.m10891b(c0765ulM13025d2));
            } else {
                C0617qm c0617qm3 = c0617qm;
                c0725tiM10713a2.mo9341i();
                c0725tiM10713a2.mo9347o(fMo859r2, fMo859r3);
                iz1.m5369s(c0617qm3, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 11);
                c0725tiM10713a2.mo9337e(c0951zm, c0617qm3);
                c0725tiM10713a2.mo9349q();
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                iz1.m5369s(c0617qm3, 11, null, 13);
                c0725tiM10713a2.f33971a.drawRect(0.0f, 0.0f, width2, height2, (Paint) c0617qm3.f28970b);
                p01Var = new p01(v15.m10891b(c0765ulM13025d2));
            }
        } else {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            C0765ul c0765ulM13025d3 = zl5.m13025d((int) Math.ceil(Float.intBitsToFloat(i)), (int) Math.ceil(Float.intBitsToFloat(i2)), 1, 24);
            C0725ti c0725tiM10713a3 = AbstractC0762ui.m10713a(c0765ulM13025d3);
            float f3 = fMo859r2 + fMo859r1;
            float f4 = fMo859r3 + fMo859r1;
            float fMax = Math.max(f3, (Float.intBitsToFloat(i) + fMo859r2) - fMo859r1);
            float fMax2 = Math.max(f4, (Float.intBitsToFloat(i2) + fMo859r3) - fMo859r1);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            iz1.m5369s(c0617qm2, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 11);
            c0725tiM10713a3.f33971a.drawRoundRect(f3, f4, fMax, fMax2, fIntBitsToFloat, fIntBitsToFloat2, (Paint) c0617qm2.f28970b);
            Bitmap bitmap2 = c0765ulM13025d3.f35826a;
            float width3 = bitmap2.getWidth();
            float height3 = bitmap2.getHeight();
            iz1.m5369s(c0617qm2, 11, null, 13);
            c0725tiM10713a3.f33971a.drawRect(0.0f, 0.0f, width3, height3, (Paint) c0617qm2.f28970b);
            p01Var = new p01(v15.m10891b(c0765ulM13025d3));
        }
        this.f3464k = p01Var;
    }

    @Override // p000.i78
    /* JADX INFO: renamed from: c */
    public final void mo1386c(md2 md2Var, long j, C0951zm c0951zm, float f, fc1 fc1Var, o01 o01Var, int i) {
        o01 o01Var2 = this.f3464k;
        if (o01Var2 != null) {
            f78 f78Var = this.f3462i;
            o01 o01Var3 = f78Var.f8945f;
            if (o01Var3 instanceof d78) {
                aj1 aj1Var = this.f3465l;
                if (aj1Var == null || !aj1Var.f879e.equals(o01Var3)) {
                    aj1Var = new aj1(j15.m5441I(o01Var2), j15.m5441I(o01Var3));
                    this.f3465l = aj1Var;
                }
                o01Var2 = aj1Var;
            }
            o01 o01Var4 = o01Var2;
            if (c0951zm != null) {
                md2.m7153t(md2Var, c0951zm, o01Var4, f, null, fc1Var, i, 8);
            } else if (hz0.m4780n0(j, 0L)) {
                md2.m7144Q0(md2Var, o01Var4, 0L, 0L, f, null, fc1Var, i, 22);
            } else {
                md2.m7145V(md2Var, o01Var4, 0L, 0L, j, f, null, fc1Var, f78Var.f8943d, 38);
            }
        }
    }
}
