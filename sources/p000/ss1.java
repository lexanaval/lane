package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ss1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f32787a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e42 f32788b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f32789c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ cs1 f32790d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f32791e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ es1 f32792f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ zo1 f32793g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ef5 f32794h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ef5 f32795i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f32796j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f32797k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ uj7 f32798l;

    public ss1(boolean z, e42 e42Var, float f, cs1 cs1Var, long j, es1 es1Var, zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, y73 y73Var, uj7 uj7Var) {
        this.f32787a = z;
        this.f32788b = e42Var;
        this.f32789c = f;
        this.f32790d = cs1Var;
        this.f32791e = j;
        this.f32792f = es1Var;
        this.f32793g = zo1Var;
        this.f32794h = ef5Var;
        this.f32795i = ef5Var2;
        this.f32796j = ef5Var3;
        this.f32797k = y73Var;
        this.f32798l = uj7Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        if (this.f32787a) {
            return dc9.f5870a;
        }
        e42 e42Var = this.f32788b;
        return z14.m12816o(rt6Var, new rs1(this.f32789c, this.f32790d, this.f32791e, this.f32792f, e42Var.mo859r0(24.0f), e42Var.mo859r0(100.0f), this.f32793g, this.f32794h, this.f32795i, this.f32796j, this.f32797k, this.f32798l, null), nn1Var);
    }
}
