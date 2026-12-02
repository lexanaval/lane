package p000;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: mj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0466mj implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22300i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0689sj f22301j;

    public /* synthetic */ C0466mj(ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj, byte b) {
        this.f22300i = b;
        this.f22301j = viewOnAttachStateChangeListenerC0689sj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22300i;
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = this.f22301j;
        switch (b) {
            case 0:
                View view = viewOnAttachStateChangeListenerC0689sj.f32407l;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                hy7 hy7Var = (hy7) obj;
                if (hy7Var.f13494j.contains(hy7Var)) {
                    bw5 snapshotObserver = viewOnAttachStateChangeListenerC0689sj.f32407l.getSnapshotObserver();
                    C0466mj c0466mj = viewOnAttachStateChangeListenerC0689sj.f32406U;
                    snapshotObserver.f3348a.m4495d(new C0058bh(hy7Var, viewOnAttachStateChangeListenerC0689sj, (byte) 4), c0466mj, hy7Var);
                }
                return dc9.f5870a;
        }
    }
}
