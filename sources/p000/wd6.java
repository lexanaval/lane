package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wd6 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ef5 f38595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f38596b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f38597c;

    public wd6(int i, ef5 ef5Var, ef5 ef5Var2) {
        this.f38595a = ef5Var;
        this.f38596b = i;
        this.f38597c = ef5Var2;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        zj7 zj7Var = new zj7();
        zj7 zj7Var2 = new zj7();
        ef5 ef5Var = this.f38595a;
        int i = this.f38596b;
        return hz0.m4778j0(rt6Var, new o42(zj7Var, ef5Var, i, zj7Var2), null, new C0278hf((Object) zj7Var2, (Object) rt6Var, (Object) zj7Var, (Object) this.f38597c, i, (byte) 13), nn1Var, 6);
    }
}
