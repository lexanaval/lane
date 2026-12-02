package p000;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xi8 extends k32 implements kd2 {

    /* JADX INFO: renamed from: A */
    public RenderNode f40386A;

    /* JADX INFO: renamed from: y */
    public final C0098cl f40387y;

    /* JADX INFO: renamed from: z */
    public final il2 f40388z;

    public xi8(fp8 fp8Var, C0098cl c0098cl, il2 il2Var) {
        this.f40387y = c0098cl;
        this.f40388z = il2Var;
        m5993n1(fp8Var);
    }

    /* JADX INFO: renamed from: q1 */
    public static boolean m12197q1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e0 A[PHI: r20
  0x01e0: PHI (r20v2 boolean) = (r20v1 boolean), (r20v11 boolean) binds: [B:89:0x0196, B:96:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        boolean zM12197q1;
        boolean z;
        char c;
        float f;
        a71 a71Var = ve4Var.f36969i;
        long jMo7155h = a71Var.mo7155h();
        C0098cl c0098cl = this.f40387y;
        c0098cl.m1809j(jMo7155h);
        Canvas canvasM10714b = AbstractC0762ui.m10714b(a71Var.f301j.m7923v());
        c0098cl.f4590d.getValue();
        if (ib8.m4956e(a71Var.mo7155h())) {
            ve4Var.m11009a();
            return;
        }
        boolean zIsHardwareAccelerated = canvasM10714b.isHardwareAccelerated();
        il2 il2Var = this.f40388z;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = il2Var.f14723d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = il2Var.f14724e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = il2Var.f14725f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = il2Var.f14726g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = il2Var.f14727h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = il2Var.f14728i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = il2Var.f14729j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = il2Var.f14730k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            ve4Var.m11009a();
            return;
        }
        float fMo859r0 = ve4Var.mo859r0(30.0f);
        boolean z2 = il2.m5131f(il2Var.f14723d) || il2.m5132g(il2Var.f14727h) || il2.m5131f(il2Var.f14724e) || il2.m5132g(il2Var.f14728i);
        boolean z3 = il2.m5131f(il2Var.f14725f) || il2.m5132g(il2Var.f14729j) || il2.m5131f(il2Var.f14726g) || il2.m5132g(il2Var.f14730k);
        if (z2) {
            if (z3) {
                m12198r1().setPosition(0, 0, canvasM10714b.getWidth(), canvasM10714b.getHeight());
            } else {
                m12198r1().setPosition(0, 0, canvasM10714b.getWidth() + (j15.m5435C(fMo859r0) << 1), canvasM10714b.getHeight());
            }
        } else {
            if (!z3) {
                ve4Var.m11009a();
                return;
            }
            m12198r1().setPosition(0, 0, canvasM10714b.getWidth(), canvasM10714b.getHeight() + (j15.m5435C(fMo859r0) << 1));
        }
        RecordingCanvas recordingCanvasBeginRecording = m12198r1().beginRecording();
        boolean zM5132g = il2.m5132g(il2Var.f14729j);
        bv5 bv5Var = bv5.f3295j;
        if (zM5132g) {
            EdgeEffect edgeEffectM5133a = il2Var.f14729j;
            if (edgeEffectM5133a == null) {
                edgeEffectM5133a = il2Var.m5133a(bv5Var);
                il2Var.f14729j = edgeEffectM5133a;
            }
            m12197q1(90.0f, edgeEffectM5133a, recordingCanvasBeginRecording);
            edgeEffectM5133a.finish();
        }
        if (il2.m5131f(il2Var.f14725f)) {
            EdgeEffect edgeEffectM5135c = il2Var.m5135c();
            zM12197q1 = m12197q1(270.0f, edgeEffectM5135c, recordingCanvasBeginRecording);
            if (il2.m5132g(il2Var.f14725f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (c0098cl.m1802c() & 4294967295L));
                EdgeEffect edgeEffectM5133a2 = il2Var.f14729j;
                if (edgeEffectM5133a2 == null) {
                    edgeEffectM5133a2 = il2Var.m5133a(bv5Var);
                    il2Var.f14729j = edgeEffectM5133a2;
                }
                int i = Build.VERSION.SDK_INT;
                float fM3561d = i >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5135c) : 0.0f;
                float f2 = 1.0f - fIntBitsToFloat;
                if (i >= 31) {
                    AbstractC0209fk.m3563f(edgeEffectM5133a2, fM3561d, f2);
                } else {
                    edgeEffectM5133a2.onPull(fM3561d, f2);
                }
            }
        } else {
            zM12197q1 = false;
        }
        boolean zM5132g2 = il2.m5132g(il2Var.f14727h);
        bv5 bv5Var2 = bv5.f3294i;
        if (zM5132g2) {
            EdgeEffect edgeEffectM5133a3 = il2Var.f14727h;
            if (edgeEffectM5133a3 == null) {
                edgeEffectM5133a3 = il2Var.m5133a(bv5Var2);
                il2Var.f14727h = edgeEffectM5133a3;
            }
            m12197q1(180.0f, edgeEffectM5133a3, recordingCanvasBeginRecording);
            edgeEffectM5133a3.finish();
        }
        if (il2.m5131f(il2Var.f14723d)) {
            EdgeEffect edgeEffectM5137e = il2Var.m5137e();
            zM12197q1 = m12197q1(0.0f, edgeEffectM5137e, recordingCanvasBeginRecording) || zM12197q1;
            if (il2.m5132g(il2Var.f14723d)) {
                z = z3;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c0098cl.m1802c() >> 32));
                EdgeEffect edgeEffectM5133a4 = il2Var.f14727h;
                if (edgeEffectM5133a4 == null) {
                    edgeEffectM5133a4 = il2Var.m5133a(bv5Var2);
                    il2Var.f14727h = edgeEffectM5133a4;
                }
                c = ' ';
                int i2 = Build.VERSION.SDK_INT;
                float fM3561d2 = i2 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5137e) : 0.0f;
                if (i2 >= 31) {
                    AbstractC0209fk.m3563f(edgeEffectM5133a4, fM3561d2, fIntBitsToFloat2);
                } else {
                    edgeEffectM5133a4.onPull(fM3561d2, fIntBitsToFloat2);
                }
            } else {
                z = z3;
                c = ' ';
            }
        } else {
            z = z3;
            c = ' ';
        }
        if (il2.m5132g(il2Var.f14730k)) {
            EdgeEffect edgeEffectM5133a5 = il2Var.f14730k;
            if (edgeEffectM5133a5 == null) {
                edgeEffectM5133a5 = il2Var.m5133a(bv5Var);
                il2Var.f14730k = edgeEffectM5133a5;
            }
            m12197q1(270.0f, edgeEffectM5133a5, recordingCanvasBeginRecording);
            edgeEffectM5133a5.finish();
        }
        if (il2.m5131f(il2Var.f14726g)) {
            EdgeEffect edgeEffectM5136d = il2Var.m5136d();
            zM12197q1 = m12197q1(90.0f, edgeEffectM5136d, recordingCanvasBeginRecording) || zM12197q1;
            if (il2.m5132g(il2Var.f14726g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (c0098cl.m1802c() & 4294967295L));
                EdgeEffect edgeEffectM5133a6 = il2Var.f14730k;
                if (edgeEffectM5133a6 == null) {
                    edgeEffectM5133a6 = il2Var.m5133a(bv5Var);
                    il2Var.f14730k = edgeEffectM5133a6;
                }
                int i3 = Build.VERSION.SDK_INT;
                float fM3561d3 = i3 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5136d) : 0.0f;
                if (i3 >= 31) {
                    AbstractC0209fk.m3563f(edgeEffectM5133a6, fM3561d3, fIntBitsToFloat3);
                } else {
                    edgeEffectM5133a6.onPull(fM3561d3, fIntBitsToFloat3);
                }
            }
        }
        if (il2.m5132g(il2Var.f14728i)) {
            EdgeEffect edgeEffectM5133a7 = il2Var.f14728i;
            if (edgeEffectM5133a7 == null) {
                edgeEffectM5133a7 = il2Var.m5133a(bv5Var2);
                il2Var.f14728i = edgeEffectM5133a7;
            }
            f = 0.0f;
            m12197q1(0.0f, edgeEffectM5133a7, recordingCanvasBeginRecording);
            edgeEffectM5133a7.finish();
        } else {
            f = 0.0f;
        }
        if (il2.m5131f(il2Var.f14724e)) {
            EdgeEffect edgeEffectM5134b = il2Var.m5134b();
            boolean z4 = m12197q1(180.0f, edgeEffectM5134b, recordingCanvasBeginRecording) || zM12197q1;
            if (il2.m5132g(il2Var.f14724e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (c0098cl.m1802c() >> c));
                EdgeEffect edgeEffectM5133a8 = il2Var.f14728i;
                if (edgeEffectM5133a8 == null) {
                    edgeEffectM5133a8 = il2Var.m5133a(bv5Var2);
                    il2Var.f14728i = edgeEffectM5133a8;
                }
                int i4 = Build.VERSION.SDK_INT;
                float fM3561d4 = i4 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5134b) : f;
                float f3 = 1.0f - fIntBitsToFloat4;
                if (i4 >= 31) {
                    AbstractC0209fk.m3563f(edgeEffectM5133a8, fM3561d4, f3);
                } else {
                    edgeEffectM5133a8.onPull(fM3561d4, f3);
                }
            }
            zM12197q1 = z4;
        }
        if (zM12197q1) {
            c0098cl.m1803d();
        }
        float f4 = z ? f : fMo859r0;
        if (z2) {
            fMo859r0 = f;
        }
        ce4 layoutDirection = ve4Var.getLayoutDirection();
        C0725ti c0725ti = new C0725ti();
        c0725ti.f33971a = recordingCanvasBeginRecording;
        long jMo7155h2 = a71Var.mo7155h();
        e42 e42VarM7927z = a71Var.f301j.m7927z();
        ce4 ce4VarM7886B = a71Var.f301j.m7886B();
        x61 x61VarM7923v = a71Var.f301j.m7923v();
        long jM7889E = a71Var.f301j.m7889E();
        oa1 oa1Var = a71Var.f301j;
        dd3 dd3Var = (dd3) oa1Var.f25077k;
        oa1Var.m7905W(ve4Var);
        oa1Var.m7906X(layoutDirection);
        oa1Var.m7904V(c0725ti);
        oa1Var.m7907Y(jMo7155h2);
        oa1Var.f25077k = null;
        c0725ti.mo9341i();
        try {
            ((ct7) a71Var.f301j.f25076j).m2131x(f4, fMo859r0);
            try {
                ve4Var.m11009a();
                float f5 = -f4;
                float f6 = -fMo859r0;
                ((ct7) a71Var.f301j.f25076j).m2131x(f5, f6);
                c0725ti.mo9349q();
                oa1 oa1Var2 = a71Var.f301j;
                oa1Var2.m7905W(e42VarM7927z);
                oa1Var2.m7906X(ce4VarM7886B);
                oa1Var2.m7904V(x61VarM7923v);
                oa1Var2.m7907Y(jM7889E);
                oa1Var2.f25077k = dd3Var;
                m12198r1().endRecording();
                int iSave = canvasM10714b.save();
                canvasM10714b.translate(f5, f6);
                canvasM10714b.drawRenderNode(m12198r1());
                canvasM10714b.restoreToCount(iSave);
            } catch (Throwable th) {
                ((ct7) a71Var.f301j.f25076j).m2131x(-f4, -fMo859r0);
                throw th;
            }
        } catch (Throwable th2) {
            c0725ti.mo9349q();
            oa1 oa1Var3 = a71Var.f301j;
            oa1Var3.m7905W(e42VarM7927z);
            oa1Var3.m7906X(ce4VarM7886B);
            oa1Var3.m7904V(x61VarM7923v);
            oa1Var3.m7907Y(jM7889E);
            oa1Var3.f25077k = dd3Var;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final RenderNode m12198r1() {
        RenderNode renderNode = this.f40386A;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeM4931e = ib7.m4931e();
        this.f40386A = renderNodeM4931e;
        return renderNodeM4931e;
    }
}
