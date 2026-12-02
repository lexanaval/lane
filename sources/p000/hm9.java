package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm9 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pm9 f13039a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ jn9 f13040b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ jn9 f13041c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f13042d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f13043e;

    public hm9(pm9 pm9Var, jn9 jn9Var, jn9 jn9Var2, int i, View view) {
        this.f13039a = pm9Var;
        this.f13040b = jn9Var;
        this.f13041c = jn9Var2;
        this.f13042d = i;
        this.f13043e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        xm9 rm9Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        pm9 pm9Var = this.f13039a;
        om9 om9Var = pm9Var.f27526a;
        om9Var.mo7674e(animatedFraction);
        float fMo7672c = om9Var.mo7672c();
        PathInterpolator pathInterpolator = km9.f18282e;
        int i = Build.VERSION.SDK_INT;
        jn9 jn9Var = this.f13040b;
        if (i >= 36) {
            rm9Var = new wm9(jn9Var);
        } else if (i >= 35) {
            rm9Var = new vm9(jn9Var);
        } else if (i >= 34) {
            rm9Var = new um9(jn9Var);
        } else if (i >= 31) {
            rm9Var = new tm9(jn9Var);
        } else if (i >= 30) {
            rm9Var = new sm9(jn9Var);
        } else {
            rm9Var = i >= 29 ? new rm9(jn9Var) : new qm9(jn9Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.f13042d & i2;
            gn9 gn9Var = jn9Var.f16496a;
            if (i3 == 0) {
                rm9Var.mo9905d(i2, gn9Var.mo1826i(i2));
            } else {
                nz3 nz3VarMo1826i = gn9Var.mo1826i(i2);
                nz3 nz3VarMo1826i2 = this.f13041c.f16496a.mo1826i(i2);
                float f = 1.0f - fMo7672c;
                rm9Var.mo9905d(i2, jn9.m5772a(nz3VarMo1826i, (int) (((double) ((nz3VarMo1826i.f24592a - nz3VarMo1826i2.f24592a) * f)) + 0.5d), (int) (((double) ((nz3VarMo1826i.f24593b - nz3VarMo1826i2.f24593b) * f)) + 0.5d), (int) (((double) ((nz3VarMo1826i.f24594c - nz3VarMo1826i2.f24594c) * f)) + 0.5d), (int) (((double) ((nz3VarMo1826i.f24595d - nz3VarMo1826i2.f24595d) * f)) + 0.5d)));
            }
        }
        km9.m6341h(this.f13043e, rm9Var.mo8781b(), Collections.singletonList(pm9Var));
    }
}
