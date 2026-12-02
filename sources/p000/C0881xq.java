package p000;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: xq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0881xq implements zj9 {

    /* JADX INFO: renamed from: a */
    public final ViewConfiguration f40756a;

    public C0881xq(ViewConfiguration viewConfiguration) {
        this.f40756a = viewConfiguration;
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: a */
    public final long mo7993a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: b */
    public final long mo7994b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: c */
    public final float mo12295c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f40756a.getScaledHandwritingSlop();
        }
        return 2.0f;
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: e */
    public final float mo12296e() {
        return this.f40756a.getScaledMaximumFlingVelocity();
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: f */
    public final float mo7996f() {
        return this.f40756a.getScaledTouchSlop();
    }

    @Override // p000.zj9
    /* JADX INFO: renamed from: g */
    public final float mo12297g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f40756a.getScaledHandwritingGestureLineMargin();
        }
        return 16.0f;
    }
}
