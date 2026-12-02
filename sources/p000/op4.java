package p000;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class op4 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ pp4 f26042i;

    public op4(pp4 pp4Var) {
        this.f26042i = pp4Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        pp4 pp4Var = this.f26042i;
        lp4 lp4Var = pp4Var.f27650v;
        Handler handler = pp4Var.f27654z;
        C0814vx c0814vx = pp4Var.f27636D;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && c0814vx != null && c0814vx.isShowing() && x >= 0 && x < c0814vx.getWidth() && y >= 0 && y < c0814vx.getHeight()) {
            handler.postDelayed(lp4Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(lp4Var);
        return false;
    }
}
