package p000;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zv2 implements gs5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43968i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ FirebaseMessaging f43969j;

    public /* synthetic */ zv2(FirebaseMessaging firebaseMessaging, byte b) {
        this.f43968i = b;
        this.f43969j = firebaseMessaging;
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        boolean z;
        byte b = this.f43968i;
        FirebaseMessaging firebaseMessaging = this.f43969j;
        switch (b) {
            case 0:
                x09 x09Var = (x09) obj;
                if (!firebaseMessaging.f4848f.m12698e() || x09Var.f39532g.m10864a() == null) {
                    return;
                }
                synchronized (x09Var) {
                    z = x09Var.f39531f;
                }
                if (z) {
                    return;
                }
                x09Var.m11757e(0L);
                return;
            default:
                jb1 jb1Var = (jb1) obj;
                if (jb1Var != null) {
                    y95.m12511H(jb1Var.f15982i);
                    firebaseMessaging.m1964f();
                    return;
                }
                return;
        }
    }
}
