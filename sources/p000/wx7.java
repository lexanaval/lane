package p000;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wx7 {

    /* JADX INFO: renamed from: a */
    public final ky5 f39431a = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    public final void m11714a(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, k38 k38Var, qo1 qo1Var, Consumer consumer) {
        kf5 kf5Var = new kf5(0, new xx7[16]);
        m15.m7038C(k38Var.m6008a(), 0, new vx7(1, kf5Var, kf5.class, "add", "add(Ljava/lang/Object;)Z", 8, (byte) 0));
        Arrays.sort(kf5Var.f17776i, 0, kf5Var.f17778k, new b30(new y73[]{new sw7((byte) 9), new sw7((byte) 10)}, (byte) 1));
        int i = kf5Var.f17778k;
        xx7 xx7Var = (xx7) (i == 0 ? null : kf5Var.f17776i[i - 1]);
        if (xx7Var == null) {
            return;
        }
        t04 t04Var = xx7Var.f41036c;
        ji1 ji1Var = new ji1(xx7Var.f41034a, t04Var, iz1.m5358e(qo1Var), this, viewTreeObserverOnGlobalLayoutListenerC0429lj);
        im5 im5Var = xx7Var.f41037d;
        uj7 uj7VarMo635N = C0863x8.m11930E(im5Var).mo635N(im5Var, true);
        long jM9991c = t04Var.m9991c();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(viewTreeObserverOnGlobalLayoutListenerC0429lj, v15.m10878J(hz0.m4792z0(uj7VarMo635N)), new Point((int) (jM9991c >> 32), (int) (jM9991c & 4294967295L)), ji1Var);
        scrollCaptureTarget.setScrollBounds(v15.m10878J(t04Var));
        consumer.accept(scrollCaptureTarget);
    }
}
