package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w59 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f38264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f38265b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gy5 f38266c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f38267d;

    public w59(float f, ef5 ef5Var, gy5 gy5Var, int i) {
        this.f38264a = f;
        this.f38265b = ef5Var;
        this.f38266c = gy5Var;
        this.f38267d = i;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        fp8 fp8Var = (fp8) rt6Var;
        fp8Var.getClass();
        Object objM5370t = iz1.m5370t(new v59(rt6Var, this.f38264a, C0823w5.m11355R(fp8Var).f33823I.mo7996f(), ((fp8) rt6Var).mo184b() * 52.0f, this.f38265b, this.f38266c, this.f38267d, null), nn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }
}
