package p000;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d78 extends o01 {

    /* JADX INFO: renamed from: a */
    public ep3 f5639a;

    /* JADX INFO: renamed from: b */
    public long f5640b = 9205357640488583168L;

    /* JADX INFO: renamed from: c */
    public float[] f5641c;

    @Override // p000.o01
    /* JADX INFO: renamed from: a */
    public final void mo2272a(float f, long j, C0617qm c0617qm) {
        ep3 ep3Var = this.f5639a;
        if (ep3Var == null || !ib8.m4952a(this.f5640b, j)) {
            if (ib8.m4956e(j)) {
                this.f5639a = null;
                this.f5640b = 9205357640488583168L;
                ep3Var = null;
            } else {
                ep3Var = this.f5639a;
                if (ep3Var == null) {
                    ep3Var = new ep3((byte) 29, false);
                    this.f5639a = ep3Var;
                }
                float[] fArr = this.f5641c;
                if (fArr != null) {
                    ep3Var.m3113b0(fArr);
                }
                Shader shaderMo321c = mo321c(j);
                Matrix matrix = (Matrix) ep3Var.f8166j;
                if (matrix != null && shaderMo321c != null) {
                    shaderMo321c.setLocalMatrix(matrix);
                }
                ep3Var.f8167k = shaderMo321c;
                this.f5639a = ep3Var;
                this.f5640b = j;
            }
        }
        long jM8753d = c0617qm.m8753d();
        long j2 = bc1.f2448b;
        if (!ua9.m10669a(jM8753d, j2)) {
            c0617qm.m8759j(j2);
        }
        if (!z14.m12812k((Shader) c0617qm.f28971c, ep3Var != null ? (Shader) ep3Var.f8167k : null)) {
            c0617qm.m8763n(ep3Var != null ? (Shader) ep3Var.f8167k : null);
        }
        if (((Paint) c0617qm.f28970b).getAlpha() / 255.0f == f) {
            return;
        }
        c0617qm.m8757h(f);
    }

    /* JADX INFO: renamed from: c */
    public abstract Shader mo321c(long j);
}
