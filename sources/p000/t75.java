package p000;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t75 implements n85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33476i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ IBinder f33477j;

    public /* synthetic */ t75(IBinder iBinder, byte b) {
        this.f33476i = b;
        this.f33477j = iBinder;
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        byte b = this.f33476i;
        IBinder iBinder = this.f33477j;
        switch (b) {
            case 0:
                try {
                    return n65Var.m7435n(o55Var, x11.m11800v(new r75(o55Var, (byte) 1), y11.m12384a(iBinder)));
                } catch (RuntimeException e) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return AbstractC0021ak.m350s(e);
                }
            case 1:
                try {
                    return n65Var.m7435n(o55Var, x11.m11800v(new r75(o55Var, (byte) 4), y11.m12384a(iBinder)));
                } catch (RuntimeException e2) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return AbstractC0021ak.m350s(e2);
                }
            default:
                try {
                    return n65Var.m7435n(o55Var, x11.m11800v(new r75(o55Var, (byte) 3), y11.m12384a(iBinder)));
                } catch (RuntimeException e3) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
                    return AbstractC0021ak.m350s(e3);
                }
        }
    }
}
