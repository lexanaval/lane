package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n29 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y73 f23157a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f23158b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ w73 f23159c;

    public n29(y73 y73Var, boolean z, w73 w73Var) {
        this.f23157a = y73Var;
        this.f23158b = z;
        this.f23159c = w73Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        zj7 zj7Var = new zj7();
        return hz0.m4778j0(rt6Var, new xg6(zj7Var, (byte) 1), new mu3(zj7Var, rt6Var, this.f23157a, this.f23158b, this.f23159c), new kc2(zj7Var, (byte) 4), nn1Var, 4);
    }
}
