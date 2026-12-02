package p000;

import com.google.android.filament.Engine;
import com.google.android.filament.gltfio.Animator;

/* JADX INFO: renamed from: ho */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0287ho implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13100i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0471mo f13101j;

    public /* synthetic */ C0287ho(C0471mo c0471mo, byte b) {
        this.f13100i = b;
        this.f13101j = c0471mo;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13100i;
        C0471mo c0471mo = this.f13101j;
        switch (b) {
            case 0:
                return ((Engine) c0471mo.f22520a.f31635j).m1843i();
            default:
                c0471mo.f22522c.m2904a();
                Animator animator = c0471mo.f22533n;
                if (animator != null) {
                    animator.m1909e();
                }
                return dc9.f5870a;
        }
    }
}
