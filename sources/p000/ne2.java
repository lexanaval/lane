package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ne2 extends i78 {

    /* JADX INFO: renamed from: i */
    public final f78 f23717i;

    /* JADX INFO: renamed from: j */
    public final C0617qm f23718j;

    /* JADX INFO: renamed from: k */
    public C0765ul f23719k;

    /* JADX INFO: renamed from: l */
    public aj1 f23720l;

    public ne2(f78 f78Var, cr4 cr4Var) {
        super(cr4Var);
        this.f23717i = f78Var;
        this.f23718j = zl5.m13028g();
    }

    @Override // p000.i78
    /* JADX INFO: renamed from: a */
    public final void mo1385a(md2 md2Var, long j, long j2, C0951zm c0951zm) {
        C0765ul c0765ulM13025d;
        f78 f78Var = this.f23717i;
        float fMo859r0 = md2Var.mo859r0(f78Var.f8940a);
        float fMo859r1 = md2Var.mo859r0(f78Var.f8941b);
        C0617qm c0617qm = this.f23718j;
        if (c0951zm != null) {
            float f = 2.0f * fMo859r1;
            float f2 = (fMo859r0 * 2.0f) + f;
            c0765ulM13025d = zl5.m13025d((int) Math.ceil(Float.intBitsToFloat((int) (j >> 32)) + f2), (int) Math.ceil(Float.intBitsToFloat((int) (j & 4294967295L)) + f2), 1, 24);
            C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
            if (fMo859r1 > 0.0f) {
                float f3 = fMo859r1 + fMo859r0;
                c0725tiM10713a.mo9347o(f3, f3);
                iz1.m5369s(c0617qm, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 11);
                c0725tiM10713a.mo9337e(c0951zm, c0617qm);
                iz1.m5369s(c0617qm, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 3);
                c0617qm.m8766q(f);
                c0725tiM10713a.mo9337e(c0951zm, c0617qm);
            } else {
                iz1.m5369s(c0617qm, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 11);
                c0725tiM10713a.mo9347o(fMo859r0, fMo859r0);
                c0725tiM10713a.mo9337e(c0951zm, c0617qm);
            }
        } else {
            float f4 = (fMo859r1 * 2.0f) + (fMo859r0 * 2.0f);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f4;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f4;
            c0765ulM13025d = zl5.m13025d((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), 1, 24);
            C0725ti c0725tiM10713a2 = AbstractC0762ui.m10713a(c0765ulM13025d);
            float f5 = fIntBitsToFloat - fMo859r0;
            float f6 = fIntBitsToFloat2 - fMo859r0;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            iz1.m5369s(c0617qm, 0, fMo859r0 > 0.0f ? kf2.m6222b(fMo859r0) : null, 11);
            c0725tiM10713a2.f33971a.drawRoundRect(fMo859r0, fMo859r0, f5, f6, fIntBitsToFloat3, fIntBitsToFloat4, (Paint) c0617qm.f28970b);
        }
        this.f23719k = c0765ulM13025d;
    }

    @Override // p000.i78
    /* JADX INFO: renamed from: c */
    public final void mo1386c(md2 md2Var, long j, C0951zm c0951zm, float f, fc1 fc1Var, o01 o01Var, int i) {
        aj1 aj1Var;
        o01 p01Var = o01Var;
        C0765ul c0765ul = this.f23719k;
        if (c0765ul != null) {
            Bitmap bitmap = c0765ul.f35826a;
            f78 f78Var = this.f23717i;
            float f2 = -(md2Var.mo859r0(f78Var.f8941b) + md2Var.mo859r0(f78Var.f8940a));
            if (p01Var == null || fc1Var != null) {
                md2.m7140K(md2Var, c0765ul, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), f, fc1Var, i, 8);
                return;
            }
            aj1 aj1Var2 = this.f23720l;
            if (aj1Var2 == null || !aj1Var2.f879e.equals(p01Var)) {
                p01 p01Var2 = new p01(v15.m10891b(c0765ul));
                if (p01Var instanceof d78) {
                    p01Var = new p01(((d78) p01Var).mo321c((((long) Float.floatToRawIntBits(bitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L)));
                }
                aj1Var = new aj1(j15.m5441I(p01Var2), j15.m5441I(p01Var));
                this.f23720l = aj1Var;
            } else {
                aj1Var = aj1Var2;
            }
            ((ct7) md2Var.mo194y0().f25076j).m2131x(f2, f2);
            try {
                md2.m7144Q0(md2Var, aj1Var, 0L, (((long) Float.floatToRawIntBits(bitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L), f, null, null, i, 50);
            } finally {
                float f3 = -f2;
                ((ct7) md2Var.mo194y0().f25076j).m2131x(f3, f3);
            }
        }
    }
}
