package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: renamed from: ti */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0725ti implements x61 {

    /* JADX INFO: renamed from: a */
    public Canvas f33971a = AbstractC0762ui.f35681a;

    /* JADX INFO: renamed from: b */
    public Rect f33972b;

    /* JADX INFO: renamed from: c */
    public Rect f33973c;

    @Override // p000.x61
    /* JADX INFO: renamed from: a */
    public final void mo9333a(float f, float f2) {
        this.f33971a.scale(f, f2);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: b */
    public final void mo9334b(float f) {
        this.f33971a.rotate(f);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: c */
    public final void mo9335c(float f, long j, C0617qm c0617qm) {
        this.f33971a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: d */
    public final void mo9336d(C0951zm c0951zm, int i) {
        Canvas canvas = this.f33971a;
        if (c0951zm instanceof C0951zm) {
            canvas.clipPath(c0951zm.f43576a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            px7.m8575l("Unable to obtain android.graphics.Path");
        }
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: e */
    public final void mo9337e(C0951zm c0951zm, C0617qm c0617qm) {
        Canvas canvas = this.f33971a;
        if (c0951zm instanceof C0951zm) {
            canvas.drawPath(c0951zm.f43576a, zl5.m13047z(c0617qm));
        } else {
            px7.m8575l("Unable to obtain android.graphics.Path");
        }
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: f */
    public final void mo9338f(C0765ul c0765ul, long j, long j2, long j3, long j4, C0617qm c0617qm) {
        if (this.f33972b == null) {
            this.f33972b = new Rect();
            this.f33973c = new Rect();
        }
        Canvas canvas = this.f33971a;
        Bitmap bitmapM12813l = z14.m12813l(c0765ul);
        Rect rect = this.f33972b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.f33973c;
        rect2.getClass();
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapM12813l, rect, rect2, (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: g */
    public final void mo9339g(float f, float f2, float f3, float f4, C0617qm c0617qm) {
        this.f33971a.drawOval(f, f2, f3, f4, (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: h */
    public final void mo9340h(float f, float f2, float f3, float f4, float f5, float f6, C0617qm c0617qm) {
        this.f33971a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: i */
    public final void mo9341i() {
        this.f33971a.save();
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: j */
    public final void mo9342j(long j, long j2, C0617qm c0617qm) {
        this.f33971a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: k */
    public final void mo9343k() {
        yb4.m12587q(this.f33971a, false);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: l */
    public final void mo9344l(float f, float f2, float f3, float f4, C0617qm c0617qm) {
        this.f33971a.drawRect(f, f2, f3, f4, zl5.m13047z(c0617qm));
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: m */
    public final void mo9345m(float[] fArr) {
        if (m15.m7061v(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        a25.m72z(matrix, fArr);
        this.f33971a.concat(matrix);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: n */
    public final void mo9346n(float f, float f2, float f3, float f4, int i) {
        this.f33971a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: o */
    public final void mo9347o(float f, float f2) {
        this.f33971a.translate(f, f2);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: p */
    public final void mo9348p(C0765ul c0765ul, long j, C0617qm c0617qm) {
        this.f33971a.drawBitmap(z14.m12813l(c0765ul), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), (Paint) c0617qm.f28970b);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: q */
    public final void mo9349q() {
        this.f33971a.restore();
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: s */
    public final void mo9350s(uj7 uj7Var, C0617qm c0617qm) {
        this.f33971a.saveLayer(uj7Var.f35799a, uj7Var.f35800b, uj7Var.f35801c, uj7Var.f35802d, zl5.m13047z(c0617qm), 31);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: t */
    public final void mo9351t() {
        yb4.m12587q(this.f33971a, true);
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: u */
    public final void mo9352u(float f, float f2, float f3, float f4, float f5, float f6, C0617qm c0617qm) {
        this.f33971a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) c0617qm.f28970b);
    }
}
