package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: renamed from: zp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0954zp implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43700i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0178eq f43701j;

    public /* synthetic */ C0954zp(C0178eq c0178eq, byte b) {
        this.f43700i = b;
        this.f43701j = c0178eq;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43700i;
        byte b2 = 3;
        dc9 dc9Var = dc9.f5870a;
        C0178eq c0178eq = this.f43701j;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj;
                View view = c0178eq.f8181a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    w73Var.mo240b();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0134di(w73Var, (byte) 3));
                    }
                }
                return dc9Var;
            case 1:
                ActionMode actionMode = c0178eq.f8188h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return dc9Var;
            case 2:
                ActionMode actionMode2 = c0178eq.f8188h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return dc9Var;
            default:
                c0178eq.f8185e.m4496e();
                return new C0198f9(c0178eq, b2);
        }
    }
}
