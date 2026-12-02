package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf6 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f23757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w73 f23758b;

    public /* synthetic */ nf6(w73 w73Var, byte b) {
        this.f23757a = b;
        this.f23758b = w73Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f23757a;
        w73 w73Var = this.f23758b;
        switch (b) {
            case 0:
                return pq8.m8468d(rt6Var, new C0790v9(w73Var, (byte) 11), null, null, nn1Var, 13);
            case 1:
                return pq8.m8468d(rt6Var, null, null, new C0790v9(w73Var, (byte) 16), nn1Var, 7);
            case 2:
                Object objM8468d = pq8.m8468d(rt6Var, null, null, new C0790v9(w73Var, (byte) 18), nn1Var, 7);
                return objM8468d != ap1.f1423i ? dc9.f5870a : objM8468d;
            case 3:
                return pq8.m8468d(rt6Var, null, null, new C0790v9(w73Var, (byte) 23), nn1Var, 7);
            default:
                return pq8.m8468d(rt6Var, null, null, new C0790v9(w73Var, (byte) 24), nn1Var, 7);
        }
    }
}
