package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w57 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f38250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f38251c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ fe8 f38252d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ef5 f38253e;

    public w57(int i, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, fe8 fe8Var) {
        this.f38249a = i;
        this.f38250b = ef5Var;
        this.f38251c = ef5Var2;
        this.f38252d = fe8Var;
        this.f38253e = ef5Var3;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        int i = this.f38249a;
        ef5 ef5Var = this.f38250b;
        ef5 ef5Var2 = this.f38251c;
        return hz0.m4777i0(rt6Var, new cx6(i, ef5Var, ef5Var2), new og6(i, ef5Var2, this.f38253e, ef5Var, this.f38252d), new dw3(ef5Var, ef5Var2, (byte) 15), new C0347jc(ef5Var2, (byte) 10), nn1Var);
    }
}
