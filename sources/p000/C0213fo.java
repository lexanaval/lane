package p000;

import android.animation.ValueAnimator;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: renamed from: fo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0213fo extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f9687a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9688b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0213fo(Object obj, Handler handler, byte b) {
        super(handler);
        this.f9687a = b;
        this.f9688b = obj;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.f9687a) {
            case 0:
                C0250go c0250go = (C0250go) this.f9688b;
                if (!c0250go.f11545m) {
                    c0250go.f11551s = !ValueAnimator.areAnimatorsEnabled();
                    c0250go.m4216e();
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        switch (this.f9687a) {
            case 1:
                ((f11) this.f9688b).mo3253d(dc9.f5870a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
