package p000;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: renamed from: yk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC0912yk implements View.OnDragListener, qb2 {

    /* JADX INFO: renamed from: a */
    public final rb2 f41974a = new rb2(null, 3);

    /* JADX INFO: renamed from: b */
    public final p00 f41975b = new p00(0);

    /* JADX INFO: renamed from: c */
    public final C0875xk f41976c = new C0875xk(this);

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        lb2 lb2Var = new lb2(dragEvent);
        int action = dragEvent.getAction();
        p00 p00Var = this.f41975b;
        rb2 rb2Var = this.f41974a;
        switch (action) {
            case 1:
                xj7 xj7Var = new xj7();
                C0643ra c0643ra = new C0643ra((Object) lb2Var, (Object) rb2Var, (Object) xj7Var, (byte) 18);
                if (c0643ra.mo37c(rb2Var) == l89.f19405i) {
                    vz4.m11180S(rb2Var, c0643ra);
                }
                boolean z = xj7Var.f40405i;
                j00 j00Var = new j00(p00Var);
                while (j00Var.hasNext()) {
                    ((sb2) j00Var.next()).mo8937C0(lb2Var);
                }
                return z;
            case 2:
                rb2Var.mo8938D0(lb2Var);
                return false;
            case 3:
                return rb2Var.mo8940W0(lb2Var);
            case 4:
                rb2Var.mo8939L(lb2Var);
                p00Var.clear();
                return false;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                rb2Var.mo8942y(lb2Var);
                return false;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                rb2Var.mo8941t0(lb2Var);
                return false;
            default:
                return false;
        }
    }
}
