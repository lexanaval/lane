package p000;

import android.view.Surface;

/* JADX INFO: renamed from: pi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0576pi {

    /* JADX INFO: renamed from: a */
    public final C0308i8 f27302a;

    /* JADX INFO: renamed from: b */
    public final C0557p f27303b;

    /* JADX INFO: renamed from: c */
    public C0651ri f27304c;

    /* JADX INFO: renamed from: d */
    public volatile C0613qi f27305d;

    /* JADX INFO: renamed from: e */
    public boolean f27306e;

    /* JADX INFO: renamed from: f */
    public C0651ri f27307f;

    /* JADX INFO: renamed from: g */
    public Surface f27308g;

    /* JADX INFO: renamed from: h */
    public Surface f27309h;

    /* JADX INFO: renamed from: i */
    public C0651ri f27310i;

    public C0576pi(C0308i8 c0308i8, C0557p c0557p) {
        this.f27302a = c0308i8;
        this.f27303b = c0557p;
        C0651ri c0651ri = new C0651ri(0, 0);
        this.f27304c = c0651ri;
        this.f27305d = new C0613qi(c0651ri, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8431a() {
        return this.f27305d.f28842b == (this.f27306e ? 1.0d : 0.0d) && this.f27305d.f28841a.m9284a() && !this.f27305d.f28841a.equals(this.f27304c);
    }

    /* JADX INFO: renamed from: b */
    public final void m8432b() {
        Surface surface = this.f27308g;
        if (surface == null || !this.f27304c.m9284a()) {
            return;
        }
        if (this.f27309h == surface && z14.m12812k(this.f27310i, this.f27304c)) {
            return;
        }
        this.f27309h = surface;
        this.f27310i = this.f27304c;
        this.f27303b.mo37c(surface);
    }
}
