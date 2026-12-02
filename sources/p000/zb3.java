package p000;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zb3 extends k32 implements kd2 {

    /* JADX INFO: renamed from: A */
    public final iw5 f43108A;

    /* JADX INFO: renamed from: y */
    public final C0098cl f43109y;

    /* JADX INFO: renamed from: z */
    public final il2 f43110z;

    public zb3(fp8 fp8Var, C0098cl c0098cl, il2 il2Var, iw5 iw5Var) {
        this.f43109y = c0098cl;
        this.f43110z = il2Var;
        this.f43108A = iw5Var;
        m5993n1(fp8Var);
    }

    /* JADX INFO: renamed from: q1 */
    public static boolean m12916q1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        boolean zM12916q1;
        a71 a71Var = ve4Var.f36969i;
        long jMo7155h = a71Var.mo7155h();
        C0098cl c0098cl = this.f43109y;
        c0098cl.m1809j(jMo7155h);
        if (ib8.m4956e(a71Var.mo7155h())) {
            ve4Var.m11009a();
            return;
        }
        ve4Var.m11009a();
        c0098cl.f4590d.getValue();
        Canvas canvasM10714b = AbstractC0762ui.m10714b(a71Var.f301j.m7923v());
        il2 il2Var = this.f43110z;
        boolean zM5131f = il2.m5131f(il2Var.f14725f);
        iw5 iw5Var = this.f43108A;
        if (zM5131f) {
            zM12916q1 = m12916q1(270.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)))) << 32) | (((long) Float.floatToRawIntBits(ve4Var.mo859r0(iw5Var.mo1368b(ve4Var.getLayoutDirection())))) & 4294967295L), il2Var.m5135c(), canvasM10714b);
        } else {
            zM12916q1 = false;
        }
        if (il2.m5131f(il2Var.f14723d)) {
            zM12916q1 = m12916q1(0.0f, ((long) Float.floatToRawIntBits(ve4Var.mo859r0(iw5Var.f15307b))) & 4294967295L, il2Var.m5137e(), canvasM10714b) || zM12916q1;
        }
        if (il2.m5131f(il2Var.f14726g)) {
            zM12916q1 = m12916q1(90.0f, ((long) Float.floatToRawIntBits(ve4Var.mo859r0(iw5Var.mo1369c(ve4Var.getLayoutDirection())) + (-((float) j15.m5435C(Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32))))))) & 4294967295L, il2Var.m5136d(), canvasM10714b) || zM12916q1;
        }
        if (il2.m5131f(il2Var.f14724e)) {
            EdgeEffect edgeEffectM5134b = il2Var.m5134b();
            zM12916q1 = m12916q1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L))) + ve4Var.mo859r0(iw5Var.f15309d))) & 4294967295L), edgeEffectM5134b, canvasM10714b) || zM12916q1;
        }
        if (zM12916q1) {
            c0098cl.m1803d();
        }
    }
}
