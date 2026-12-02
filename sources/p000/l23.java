package p000;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l23 extends e65 implements pk9, vr5, InterfaceC0235g9, nw7, a33 {

    /* JADX INFO: renamed from: v */
    public final SignInHubActivity f18989v;

    /* JADX INFO: renamed from: w */
    public final SignInHubActivity f18990w;

    /* JADX INFO: renamed from: x */
    public final Handler f18991x;

    /* JADX INFO: renamed from: y */
    public final w23 f18992y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ SignInHubActivity f18993z;

    public l23(SignInHubActivity signInHubActivity) {
        this.f18993z = signInHubActivity;
        Handler handler = new Handler();
        this.f18989v = signInHubActivity;
        this.f18990w = signInHubActivity;
        this.f18991x = handler;
        this.f18992y = new w23();
    }

    @Override // p000.e65
    /* JADX INFO: renamed from: I */
    public final View mo2802I(int i) {
        return this.f18993z.findViewById(i);
    }

    @Override // p000.e65
    /* JADX INFO: renamed from: J */
    public final boolean mo2803J() {
        Window window = this.f18993z.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000.vr5
    /* JADX INFO: renamed from: b */
    public final ur5 mo6262b() {
        return this.f18993z.mo6262b();
    }

    @Override // p000.InterfaceC0235g9
    /* JADX INFO: renamed from: d */
    public final ig1 mo3973d() {
        return this.f18993z.f17809q;
    }

    @Override // p000.pk9
    /* JADX INFO: renamed from: e */
    public final ok9 mo1183e() {
        return this.f18993z.mo1183e();
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        return (ep3) this.f18993z.f17804l.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return this.f18993z.f4773D;
    }

    @Override // p000.a33
    /* JADX INFO: renamed from: a */
    public final void mo91a() {
    }
}
