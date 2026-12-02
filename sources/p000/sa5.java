package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sa5 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ef5 f32001a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f32002b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f32003c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ se7 f32004d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ta5 f32005e;

    public sa5(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, se7 se7Var, ta5 ta5Var) {
        this.f32001a = ef5Var;
        this.f32002b = ef5Var2;
        this.f32003c = ef5Var3;
        this.f32004d = se7Var;
        this.f32005e = ta5Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        return z14.m12816o(rt6Var, new ra5(this.f32001a, this.f32002b, this.f32003c, this.f32004d, this.f32005e, null), nn1Var);
    }
}
