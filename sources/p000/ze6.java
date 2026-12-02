package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ze6 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f43245a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f43246b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f43247c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f43248d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f43249e;

    public /* synthetic */ ze6(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.f43245a = b;
        this.f43246b = z;
        this.f43247c = obj;
        this.f43248d = obj2;
        this.f43249e = obj3;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f43245a;
        Object obj = this.f43249e;
        Object obj2 = this.f43248d;
        Object obj3 = this.f43247c;
        boolean z = this.f43246b;
        switch (b) {
            case 0:
                return pq8.m8468d(rt6Var, new C0790v9((w73) obj3, (byte) 10), null, z ? new mw4((ue6) obj2, (y73) obj, (byte) 28) : null, nn1Var, 5);
            default:
                return !z ? dc9.f5870a : z14.m12816o(rt6Var, new sh4((mm7) obj3, (String) obj2, (ef5) obj, null, (byte) 2), nn1Var);
        }
    }
}
