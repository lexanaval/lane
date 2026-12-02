package p000;

import android.app.Notification;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r85 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final q55 f30127j;

    /* JADX INFO: renamed from: k */
    public int[] f30128k;

    public r85(q55 q55Var) {
        this.f30127j = q55Var;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: W0 */
    public final void mo2431W0(s58 s58Var) {
        Notification.Builder builder = (Notification.Builder) s58Var.f31636k;
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        q55 q55Var = this.f30127j;
        Notification.MediaStyle mediaSession = mediaStyle.setMediaSession(((w55) q55Var.f28379a.f23345h.f12316o.f5580j).f38237c.f3763j);
        int[] iArr = this.f30128k;
        if (iArr != null) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        builder.setStyle(mediaSession);
        Bundle bundle = new Bundle();
        bundle.putBundle("androidx.media3.session", q55Var.f28379a.f23347j.m1595a());
        builder.addExtras(bundle);
    }
}
