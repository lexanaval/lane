package p000;

import android.view.View;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xp8 extends uz3 {

    /* JADX INFO: renamed from: A */
    public nn9 f40752A;

    /* JADX INFO: renamed from: z */
    public y73 f40753z;

    @Override // p000.pz3, p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        View viewM6449D = l14.m6449D(this);
        WeakHashMap weakHashMap = nn9.f24117w;
        nn9 nn9VarM9515n = s05.m9515n(viewM6449D);
        nn9VarM9515n.m7677a(viewM6449D);
        fm9 fm9Var = (fm9) this.f40753z.mo37c(nn9VarM9515n);
        if (!z14.m12812k(fm9Var, this.f36309y)) {
            this.f36309y = fm9Var;
            mo8582o1();
        }
        this.f40752A = nn9VarM9515n;
        super.mo3f1();
    }

    @Override // p000.pz3, p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        View viewM6449D = l14.m6449D(this);
        nn9 nn9Var = this.f40752A;
        if (nn9Var != null) {
            int i = nn9Var.f24138u - 1;
            nn9Var.f24138u = i;
            if (i == 0) {
                Field field = xj9.f40499a;
                rj9.m9303c(viewM6449D, null);
                pm9.m8453a(viewM6449D, null);
                viewM6449D.removeOnAttachStateChangeListener(nn9Var.f24139v);
            }
        }
        super.mo4g1();
    }
}
