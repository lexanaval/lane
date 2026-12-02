package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dm2 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f6364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kz2 f6365b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qe8 f6366c;

    public /* synthetic */ dm2(kz2 kz2Var, qe8 qe8Var, byte b) {
        this.f6364a = b;
        this.f6365b = kz2Var;
        this.f6366c = qe8Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        switch (this.f6364a) {
            case 0:
                final byte b = 0;
                final kz2 kz2Var = this.f6365b;
                final qe8 qe8Var = this.f6366c;
                return pq8.m8468d(rt6Var, null, null, new y73() { // from class: cm2
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        qe8 qe8Var2 = qe8Var;
                        kz2 kz2Var2 = kz2Var;
                        switch (b2) {
                            case 0:
                                kz2.m6429a(kz2Var2);
                                if (qe8Var2 != null) {
                                    ((u32) qe8Var2).m10600a();
                                }
                                break;
                            default:
                                ((mz2) kz2Var2).m7372c(8, true, true);
                                if (qe8Var2 != null) {
                                    ((u32) qe8Var2).m10600a();
                                }
                                break;
                        }
                        return dc9Var;
                    }
                }, nn1Var, 7);
            default:
                final byte b2 = 1;
                final kz2 kz2Var2 = this.f6365b;
                final qe8 qe8Var2 = this.f6366c;
                return pq8.m8468d(rt6Var, null, null, new y73() { // from class: cm2
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        qe8 qe8Var3 = qe8Var2;
                        kz2 kz2Var3 = kz2Var2;
                        switch (b3) {
                            case 0:
                                kz2.m6429a(kz2Var3);
                                if (qe8Var3 != null) {
                                    ((u32) qe8Var3).m10600a();
                                }
                                break;
                            default:
                                ((mz2) kz2Var3).m7372c(8, true, true);
                                if (qe8Var3 != null) {
                                    ((u32) qe8Var3).m10600a();
                                }
                                break;
                        }
                        return dc9Var;
                    }
                }, nn1Var, 7);
        }
    }
}
