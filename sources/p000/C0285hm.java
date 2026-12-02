package p000;

import android.util.Log;

/* JADX INFO: renamed from: hm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0285hm extends iv0 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f12992j;

    public /* synthetic */ C0285hm(byte b) {
        this.f12992j = b;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: Z0 */
    public final void mo4613Z0(yj4 yj4Var, String str) {
        switch (this.f12992j) {
            case 0:
                int iOrdinal = yj4Var.ordinal();
                if (iOrdinal == 0) {
                    Log.d("[Koin]", str);
                } else if (iOrdinal == 1) {
                    Log.i("[Koin]", str);
                } else if (iOrdinal == 2) {
                    Log.w("[Koin]", str);
                } else if (iOrdinal == 3) {
                    Log.e("[Koin]", str);
                } else {
                    Log.e("[Koin]", str);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: G1 */
    private final void m4612G1(yj4 yj4Var, String str) {
    }
}
