package p000;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nf8 {

    /* JADX INFO: renamed from: a */
    public static final float f23762a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: a */
    public static final kz1 m7494a(k93 k93Var) {
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        boolean zM6064c = k93Var.m6064c(e42Var.mo184b());
        Object objM6051Q = k93Var.m6051Q();
        if (zM6064c || objM6051Q == ti1.f33974a) {
            objM6051Q = new kz1(new rg2(e42Var));
            k93Var.m6083l0(objM6051Q);
        }
        return (kz1) objM6051Q;
    }
}
