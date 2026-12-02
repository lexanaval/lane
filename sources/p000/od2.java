package p000;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class od2 extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: i */
    public final nd2 f25236i;

    public od2(nd2 nd2Var) {
        this.f25236i = nd2Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            uu2 uu2Var = uu2.f36135a;
            nd2 nd2Var = this.f25236i;
            if (z14.m12812k(nd2Var, uu2Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(nd2Var instanceof vl8)) {
                fr2.m3615n();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            vl8 vl8Var = (vl8) nd2Var;
            textPaint.setStrokeWidth(vl8Var.f37252a);
            textPaint.setStrokeMiter(vl8Var.f37253b);
            int i = vl8Var.f37255d;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = vl8Var.f37254c;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            C0024an c0024an = vl8Var.f37256e;
            textPaint.setPathEffect(c0024an != null ? c0024an.f1084a : null);
        }
    }
}
