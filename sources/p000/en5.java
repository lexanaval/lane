package p000;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class en5 extends iv0 {

    /* JADX INFO: renamed from: j */
    public CharSequence f8029j;

    @Override // p000.iv0
    /* JADX INFO: renamed from: W0 */
    public final void mo2431W0(s58 s58Var) {
        new Notification.BigTextStyle((Notification.Builder) s58Var.f31636k).setBigContentTitle(null).bigText(this.f8029j);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: g1 */
    public final String mo2432g1() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
