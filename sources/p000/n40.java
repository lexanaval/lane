package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n40 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f23201a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kz2 f23202b;

    public /* synthetic */ n40(kz2 kz2Var, byte b) {
        this.f23201a = b;
        this.f23202b = kz2Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        switch (this.f23201a) {
            case 0:
                return pq8.m8468d(rt6Var, null, null, new u20(this.f23202b, (byte) 2), nn1Var, 7);
            case 1:
                return pq8.m8468d(rt6Var, null, null, new u20(this.f23202b, (byte) 8), nn1Var, 7);
            case 2:
                return pq8.m8468d(rt6Var, null, null, new u20(this.f23202b, (byte) 9), nn1Var, 7);
            default:
                return pq8.m8468d(rt6Var, null, null, new u20(this.f23202b, (byte) 10), nn1Var, 7);
        }
    }
}
