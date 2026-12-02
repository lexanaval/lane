package p000;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l25 implements bc6 {

    /* JADX INFO: renamed from: i */
    public final jz8 f18994i;

    /* JADX INFO: renamed from: j */
    public boolean f18995j;

    /* JADX INFO: renamed from: k */
    public final r35 f18996k;

    /* JADX INFO: renamed from: l */
    public final f55 f18997l;

    /* JADX INFO: renamed from: m */
    public final Handler f18998m;

    /* JADX INFO: renamed from: n */
    public final long f18999n;

    /* JADX INFO: renamed from: o */
    public boolean f19000o;

    /* JADX INFO: renamed from: p */
    public final p25 f19001p;

    public l25(Context context, c68 c68Var, Bundle bundle, f55 f55Var, Looper looper, p25 p25Var) {
        dq3 dq3Var;
        du4.m2557q(c68Var, "token must not be null");
        C0863x8.m11939N("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + fh9.f9454a + "]");
        this.f18994i = new jz8();
        this.f18999n = -9223372036854775807L;
        this.f18997l = f55Var;
        this.f18998m = new Handler(looper);
        this.f19001p = p25Var;
        r35 r35Var = new r35(context, this, c68Var, bundle, looper);
        this.f18996k = r35Var;
        IBinder iBinder = r35Var.f29896e.f3776a.f5605f;
        iBinder.getClass();
        IBinder iBinder2 = iBinder;
        int i = q85.f28499p;
        IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof dq3)) {
            bq3 bq3Var = new bq3();
            bq3Var.f3120d = iBinder2;
            dq3Var = bq3Var;
        } else {
            dq3Var = (dq3) iInterfaceQueryLocalInterface;
        }
        int iM11607e = r35Var.f29893b.m11607e();
        String packageName = r35Var.f29895d.getPackageName();
        int iMyPid = Process.myPid();
        l25 l25Var = r35Var.f29892a;
        l25Var.getClass();
        try {
            dq3Var.mo1272f0(r35Var.f29894c, iM11607e, new nk1(1011001300, 10, packageName, iMyPid, new Bundle(r35Var.f29897f), 0).m7595b());
        } catch (RemoteException e) {
            C0863x8.m11954b0("MCImplBase", "Failed to call connection request.", e);
            Objects.requireNonNull(l25Var);
            l25Var.m6506j0(new RunnableC0001a0(l25Var, (byte) 15));
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: A */
    public final void mo1012A() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(26)) {
            r35Var.m9169f(new r25(r35Var, (byte) 16));
            de6 de6Var = r35Var.f29907p;
            int i = de6Var.f6011t - 1;
            if (i >= de6Var.f6010s.f8839b) {
                r35Var.f29907p = de6Var.m2355c(i, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i, (byte) 10));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: A0 */
    public final x86 mo1013A0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f5998g : x86.f39956c;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: B */
    public final void mo1014B(int i, int i2) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(33)) {
            r35Var.m9169f(new x25(r35Var, i, i2, (byte) 1));
            de6 de6Var = r35Var.f29907p;
            f52 f52Var = de6Var.f6010s;
            if (de6Var.f6011t == i || f52Var.f8839b > i) {
                return;
            }
            int i3 = f52Var.f8840c;
            if (i3 == 0 || i <= i3) {
                r35Var.f29907p = de6Var.m2355c(i, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i, (byte) 1));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: B0 */
    public final Looper mo1015B0() {
        return this.f18998m.getLooper();
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: C */
    public final void mo1016C(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(34)) {
            r35Var.m9169f(new q25(r35Var, i, (byte) 4));
            de6 de6Var = r35Var.f29907p;
            int i2 = de6Var.f6011t + 1;
            int i3 = de6Var.f6010s.f8840c;
            if (i3 == 0 || i2 <= i3) {
                r35Var.f29907p = de6Var.m2355c(i2, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i2, (byte) 5));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: C0 */
    public final void mo1017C0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring mute().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(24)) {
            r35Var.m9169f(new r25(r35Var, (byte) 14));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f6005n != 0.0f) {
                r35Var.f29907p = de6Var.m2367o(0.0f);
                aq4Var.m541c(22, new bf2((byte) 29));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: D */
    public final int mo1018D() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f275a.f526i;
        }
        return -1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: D0 */
    public final void mo1019D0(s45 s45Var) {
        m6504S0();
        du4.m2557q(s45Var, "mediaItems must not be null");
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        } else if (r35Var.m9179q(31)) {
            r35Var.m9169f(new s25(r35Var, s45Var, (byte) 0));
            r35Var.m9161I(Collections.singletonList(s45Var), -1, -9223372036854775807L, true);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: E */
    public final void mo1020E() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring pause().");
        } else if (r35Var.m9179q(1)) {
            r35Var.m9169f(new r25(r35Var, (byte) 10));
            r35Var.m9162J(false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: E0 */
    public final void mo1021E0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(26)) {
            r35Var.m9169f(new r25(r35Var, (byte) 11));
            de6 de6Var = r35Var.f29907p;
            int i = de6Var.f6011t + 1;
            int i2 = de6Var.f6010s.f8840c;
            if (i2 == 0 || i <= i2) {
                r35Var.f29907p = de6Var.m2355c(i, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i, (byte) 3));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: F */
    public final void mo1022F(int i, int i2, List list) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0 && i <= i2);
            r35Var.m9169f(new n35(r35Var, list, i, i2, (byte) 0));
            r35Var.m9157C(i, i2, list);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: F0 */
    public final boolean mo1023F0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() && r35Var.f29907p.f6000i;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: G */
    public final void mo1024G(i69 i69Var) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(29)) {
            r35Var.m9169f(new rg1(r35Var, i69Var, (byte) 7));
            de6 de6Var = r35Var.f29907p;
            if (i69Var != de6Var.f5991G) {
                r35Var.f29907p = de6Var.m2366n(i69Var);
                aq4Var.m541c(19, new C0161e9(i69Var, (byte) 10));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: G0 */
    public final i69 mo1025G0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return !r35Var.m9178p() ? i69.f13852J : r35Var.f29907p.f5991G;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: H */
    public final boolean mo1026H() {
        return false;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: H0 */
    public final long mo1027H0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f284j;
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: I */
    public final void mo1028I(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0);
            r35Var.m9169f(new q25(r35Var, i, (byte) 2));
            r35Var.m9156B(i, i + 1);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: I0 */
    public final void mo1029I0(final int i, final long j, final List list) {
        m6504S0();
        du4.m2557q(list, "mediaItems must not be null");
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!(list.get(i2) != null)) {
                fr2.m3618q(m15.m7062w("items must not contain null, index=%s", Integer.valueOf(i2)));
                return;
            }
        }
        final r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        } else if (r35Var.m9179q(20)) {
            r35Var.m9169f(new p35() { // from class: o35
                @Override // p000.p35
                /* JADX INFO: renamed from: b */
                public final void mo92b(dq3 dq3Var, int i3) {
                    r35 r35Var2 = r35Var;
                    a45 a45Var = r35Var2.f29894c;
                    js3 js3Var = ms3.f22705j;
                    j15.m5454j(4, "initialCapacity");
                    Object[] objArrCopyOf = new Object[4];
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        List list2 = list;
                        if (i4 >= list2.size()) {
                            dq3Var.mo1291r(a45Var, i3, new y11(ms3.m7320j(i5, objArrCopyOf)), i, j);
                            return;
                        }
                        Bundle bundleM9584b = ((s45) list2.get(i4)).m9584b(r35Var2.m9177o(), true);
                        int i6 = i5 + 1;
                        int iM5258e = is3.m5258e(objArrCopyOf.length, i6);
                        if (iM5258e > objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                        }
                        objArrCopyOf[i5] = bundleM9584b;
                        i4++;
                        i5 = i6;
                    }
                }
            });
            r35Var.m9161I(list, i, j, false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: J */
    public final void mo1030J(x86 x86Var) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(13)) {
            r35Var.m9169f(new rg1(r35Var, x86Var, (byte) 8));
            if (r35Var.f29907p.f5998g.equals(x86Var)) {
                return;
            }
            r35Var.f29907p = r35Var.f29907p.m2357e(x86Var);
            aq4Var.m541c(12, new z25(x86Var, (byte) 1));
            aq4Var.m540b();
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: J0 */
    public final void mo1031J0(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(25)) {
            r35Var.m9169f(new q25(r35Var, i, (byte) 8));
            de6 de6Var = r35Var.f29907p;
            f52 f52Var = de6Var.f6010s;
            if (de6Var.f6011t == i || f52Var.f8839b > i) {
                return;
            }
            int i2 = f52Var.f8840c;
            if (i2 == 0 || i <= i2) {
                r35Var.f29907p = de6Var.m2355c(i, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i, (byte) 9));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: K */
    public final void mo1032K(long j) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (r35Var.m9179q(5)) {
            r35Var.m9169f(new l35(j, r35Var));
            r35Var.m9158F(r35.m9149j(r35Var.f29907p), j);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: K0 */
    public final void mo1033K0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekToNext().");
            return;
        }
        if (r35Var.m9179q(9)) {
            r35Var.m9169f(new r25(r35Var, (byte) 9));
            kz8 kz8Var = r35Var.f29907p.f6001j;
            if (kz8Var.m6432l() || r35Var.f29907p.f5994c.f276b) {
                return;
            }
            if (r35Var.m9174l() != -1) {
                r35Var.m9158F(r35Var.m9174l(), -9223372036854775807L);
                return;
            }
            jz8 jz8VarMo5389j = kz8Var.mo5389j(r35.m9149j(r35Var.f29907p), new jz8());
            if (!jz8VarMo5389j.f17083g || jz8VarMo5389j.f17084h == null) {
                return;
            }
            r35Var.m9158F(r35.m9149j(r35Var.f29907p), -9223372036854775807L);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: L */
    public final void mo1034L(int i, int i2) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0 && i2 >= i);
            r35Var.m9169f(new x25(r35Var, i, i2, (byte) 0));
            r35Var.m9156B(i, i2);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: L0 */
    public final void mo1035L0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekForward().");
        } else if (r35Var.m9179q(12)) {
            r35Var.m9169f(new r25(r35Var, (byte) 3));
            r35Var.m9159G(r35Var.f29907p.f5988D);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: M */
    public final void mo1036M(float f) {
        m6504S0();
        du4.m2554n("volume must be between 0 and 1", f >= 0.0f && f <= 1.0f);
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(24)) {
            r35Var.m9169f(new y25(r35Var, f, (byte) 1));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f6005n != f) {
                r35Var.f29907p = de6Var.m2367o(f);
                aq4Var.m541c(22, new pv0(f, (byte) 1));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: M0 */
    public final void mo1037M0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekBack().");
        } else if (r35Var.m9179q(11)) {
            r35Var.m9169f(new r25(r35Var, (byte) 8));
            r35Var.m9159G(-r35Var.f29907p.f5987C);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: N */
    public final void mo1038N() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
            return;
        }
        if (r35Var.m9179q(7)) {
            r35Var.m9169f(new r25(r35Var, (byte) 6));
            kz8 kz8Var = r35Var.f29907p.f6001j;
            if (kz8Var.m6432l() || r35Var.f29907p.f5994c.f276b) {
                return;
            }
            boolean z = r35Var.m9176n() != -1;
            jz8 jz8VarMo5389j = kz8Var.mo5389j(r35.m9149j(r35Var.f29907p), new jz8());
            if (jz8VarMo5389j.f17083g && jz8VarMo5389j.f17084h != null) {
                if (z) {
                    r35Var.m9158F(r35Var.m9176n(), -9223372036854775807L);
                }
            } else if (!z || r35Var.m9173k() > r35Var.f29907p.f5989E) {
                r35Var.m9158F(r35.m9149j(r35Var.f29907p), 0L);
            } else {
                r35Var.m9158F(r35Var.m9176n(), -9223372036854775807L);
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: N0 */
    public final w45 mo1039N0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f5986B : w45.f38114M;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: O */
    public final void mo1040O(float f) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(13)) {
            r35Var.m9169f(new y25(r35Var, f, (byte) 0));
            x86 x86Var = r35Var.f29907p.f5998g;
            if (x86Var.f39959a != f) {
                x86 x86Var2 = new x86(f, x86Var.f39960b);
                r35Var.f29907p = r35Var.f29907p.m2357e(x86Var2);
                aq4Var.m541c(12, new z25(x86Var2, (byte) 0));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: O0 */
    public final void mo1041O0(List list) {
        m6504S0();
        du4.m2557q(list, "mediaItems must not be null");
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                r35 r35Var = this.f18996k;
                if (!r35Var.m9178p()) {
                    C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
                    return;
                } else {
                    if (r35Var.m9179q(20)) {
                        r35Var.m9169f(new v25(r35Var, list, (byte) 1));
                        r35Var.m9161I(list, -1, -9223372036854775807L, true);
                        return;
                    }
                    return;
                }
            }
            if (!(list.get(i) != null)) {
                fr2.m3618q(m15.m7062w("items must not contain null, index=%s", Integer.valueOf(i)));
                return;
            }
            i++;
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: P */
    public final t86 mo1042P() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5992a;
        }
        return null;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: P0 */
    public final long mo1043P0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.m9173k();
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Q */
    public final void mo1044Q(boolean z) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            if (r35Var.m9179q(1)) {
                r35Var.m9169f(new b35(r35Var, z, (byte) 4));
                r35Var.m9162J(z);
            } else if (z) {
                C0863x8.m11952a0("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Q0 */
    public final long mo1045Q0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5987C;
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: R */
    public final void mo1046R(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (r35Var.m9179q(10)) {
            du4.m2555o(i >= 0);
            r35Var.m9169f(new q25(r35Var, i, (byte) 0));
            r35Var.m9158F(i, -9223372036854775807L);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: R0 */
    public final boolean mo1047R0() {
        m6504S0();
        kz8 kz8VarMo1101x0 = mo1101x0();
        return (kz8VarMo1101x0.m6432l() || kz8VarMo1101x0.mo5389j(mo1077l0(), this.f18994i).f17084h == null) ? false : true;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: S */
    public final long mo1048S() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5988D;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m6504S0() {
        if (Looper.myLooper() == this.f18998m.getLooper()) {
            return;
        }
        fr2.m3619r("MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: T */
    public final boolean mo1049T() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() && r35Var.f29907p.f6016y;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: U */
    public final long mo1050U() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.m9172i();
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: V */
    public final void mo1051V(int i, List list) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0);
            r35Var.m9169f(new t25(r35Var, i, list, (byte) 1));
            r35Var.m9165a(i, list);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: W */
    public final void mo1052W() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring unmute().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(24)) {
            float f = r35Var.f29907p.f6006o;
            r35Var.m9169f(new y25(r35Var, f, (byte) 2));
            de6 de6Var = r35Var.f29907p;
            float f2 = de6Var.f6005n;
            if (f2 == de6Var.f6006o || f2 != 0.0f) {
                return;
            }
            r35Var.f29907p = de6Var.m2367o(f);
            aq4Var.m541c(22, new pv0(f, (byte) 2));
            aq4Var.m540b();
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: X */
    public final long mo1053X() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f279e;
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Y */
    public final boolean mo1054Y() {
        m6504S0();
        kz8 kz8VarMo1101x0 = mo1101x0();
        return !kz8VarMo1101x0.m6432l() && kz8VarMo1101x0.mo5389j(mo1077l0(), this.f18994i).f17082f;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Z */
    public final void mo1055Z() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        } else if (r35Var.m9179q(8)) {
            r35Var.m9169f(new r25(r35Var, (byte) 15));
            if (r35Var.m9174l() != -1) {
                r35Var.m9158F(r35Var.m9174l(), -9223372036854775807L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6505a() {
        String str;
        Handler handler = this.f18998m;
        m6504S0();
        if (this.f18995j) {
            return;
        }
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.11.1] [");
        sb.append(fh9.f9454a);
        sb.append("] [");
        HashSet hashSet = t45.f33348a;
        synchronized (t45.class) {
            str = t45.f33349b;
        }
        sb.append(str);
        sb.append("]");
        C0863x8.m11939N("MediaController", sb.toString());
        this.f18995j = true;
        handler.removeCallbacksAndMessages(null);
        try {
            this.f18996k.m9155A();
        } catch (Exception e) {
            synchronized (C0863x8.f39932k) {
                Log.d("MediaController", C0863x8.m11964k("Exception while releasing impl", e));
            }
        }
        if (!this.f19000o) {
            this.f19000o = true;
            p25 p25Var = this.f19001p;
            p25Var.getClass();
            p25Var.m10854l(new SecurityException("Session rejected the connection request."));
            return;
        }
        du4.m2560t(Looper.myLooper() == handler.getLooper());
        f55 f55Var = this.f18997l;
        o75 o75Var = f55Var.f8845a;
        q55 q55Var = f55Var.f8846b;
        if (o75Var.m7818h(q55Var)) {
            o75Var.m7823m(q55Var);
        }
        o75Var.m7822l(q55Var, false);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: a0 */
    public final int mo1056a0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5985A;
        }
        return 1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: b */
    public final int mo1057b() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f6011t;
        }
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: b0 */
    public final void mo1058b0(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(34)) {
            r35Var.m9169f(new q25(r35Var, i, (byte) 6));
            de6 de6Var = r35Var.f29907p;
            int i2 = de6Var.f6011t - 1;
            if (i2 >= de6Var.f6010s.f8839b) {
                r35Var.f29907p = de6Var.m2355c(i2, de6Var.f6012u);
                aq4Var.m541c(30, new q25(r35Var, i2, (byte) 11));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: c */
    public final boolean mo1059c() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() && r35Var.f29907p.f5994c.f276b;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: c0 */
    public final b79 mo1060c0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f5990F : b79.f2227b;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: d */
    public final long mo1061d() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f282h;
        }
        return -9223372036854775807L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: d0 */
    public final w45 mo1062d0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f6004m : w45.f38114M;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: e */
    public final long mo1063e() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f281g;
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1064e0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() && r35Var.f29907p.f6015x;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: f */
    public final void mo1065f(int i, long j) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (r35Var.m9179q(10)) {
            du4.m2555o(i >= 0);
            r35Var.m9169f(new f35(i, j, r35Var));
            r35Var.m9158F(i, j);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: f0 */
    public final rt1 mo1066f0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f6009r : rt1.f31113d;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: g */
    public final xb6 mo1067g() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return !r35Var.m9178p() ? xb6.f40067b : r35Var.f29916y;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: g0 */
    public final void mo1068g0(k90 k90Var, boolean z) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(35)) {
            r35Var.m9169f(new a55(r35Var, k90Var, z));
            if (r35Var.f29907p.f6008q.equals(k90Var)) {
                return;
            }
            r35Var.f29907p = r35Var.f29907p.m2353a(k90Var);
            aq4Var.m541c(20, new C0161e9(k90Var, (byte) 11));
            aq4Var.m540b();
        }
    }

    @Override // p000.bc6
    public final long getDuration() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f278d;
        }
        return -9223372036854775807L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: h */
    public final void mo1069h(s45 s45Var, long j) {
        m6504S0();
        du4.m2557q(s45Var, "mediaItems must not be null");
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        } else if (r35Var.m9179q(31)) {
            r35Var.m9169f(new m35(j, r35Var, s45Var));
            r35Var.m9161I(Collections.singletonList(s45Var), -1, j, false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: h0 */
    public final void mo1070h0(w45 w45Var) {
        m6504S0();
        du4.m2557q(w45Var, "playlistMetadata must not be null");
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(19)) {
            r35Var.m9169f(new rg1(r35Var, w45Var, (byte) 6));
            if (r35Var.f29907p.f6004m.equals(w45Var)) {
                return;
            }
            r35Var.f29907p = r35Var.f29907p.m2359g(w45Var);
            aq4Var.m541c(15, new C0161e9(w45Var, (byte) 9));
            aq4Var.m540b();
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: i */
    public final boolean mo1071i() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() && r35Var.f29907p.f6013v;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: i0 */
    public final void mo1072i0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring play().");
        } else if (!r35Var.m9179q(1)) {
            C0863x8.m11952a0("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            r35Var.m9169f(new r25(r35Var, (byte) 0));
            r35Var.m9162J(true);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: j */
    public final void mo1073j() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        } else if (r35Var.m9179q(20)) {
            r35Var.m9169f(new r25(r35Var, (byte) 7));
            r35Var.m9156B(0, Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m6506j0(Runnable runnable) {
        fh9.m3531f(this.f18998m, runnable);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: k */
    public final s45 mo1074k() {
        kz8 kz8VarMo1101x0 = mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            return null;
        }
        return kz8VarMo1101x0.mo5389j(mo1077l0(), this.f18994i).f17078b;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: k0 */
    public final int mo1075k0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f275a.f525h;
        }
        return -1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: l */
    public final void mo1076l(boolean z) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(14)) {
            r35Var.m9169f(new b35(r35Var, z, (byte) 1));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f6000i != z) {
                r35Var.f29907p = de6Var.m2363k(z);
                aq4Var.m541c(9, new d35((byte) 0, z));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: l0 */
    public final int mo1077l0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35.m9149j(r35Var.f29907p);
        }
        return -1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: m */
    public final void mo1078m(o85 o85Var) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setVideoSurfaceHolder().");
            return;
        }
        if (r35Var.m9179q(27)) {
            if (o85Var == null) {
                if (r35Var.m9179q(27)) {
                    r35Var.m9166b();
                    r35Var.m9163K(null, 0, 0);
                    r35Var.m9183y(0, 0);
                    return;
                }
                return;
            }
            if (r35Var.f29884A == o85Var) {
                return;
            }
            r35Var.m9166b();
            r35Var.f29884A = o85Var;
            o85Var.f24990c = r35Var.f29899h;
            Surface surface = o85Var.f24988a;
            if (surface == null || !surface.isValid()) {
                r35Var.f29917z = null;
                r35Var.m9163K(null, 0, 0);
                r35Var.m9183y(0, 0);
            } else {
                r35Var.f29917z = surface;
                Rect rect = o85Var.f24989b;
                r35Var.m9163K(surface, rect.width(), rect.height());
                r35Var.m9183y(rect.width(), rect.height());
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: m0 */
    public final boolean mo1079m0(int i) {
        return mo1067g().m12077a(i);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: n */
    public final int mo1080n() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f280f;
        }
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: n0 */
    public final void mo1081n0(int i) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(15)) {
            r35Var.m9169f(new q25(r35Var, i, (byte) 7));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f5999h != i) {
                r35Var.f29907p = de6Var.m2361i(i);
                aq4Var.m541c(8, new h35(i, (byte) 0));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: o */
    public final long mo1082o() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5989E;
        }
        return 0L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: o0 */
    public final void mo1083o0(boolean z) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(26)) {
            r35Var.m9169f(new b35(r35Var, z, (byte) 2));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f6012u != z) {
                r35Var.f29907p = de6Var.m2355c(de6Var.f6011t, z);
                aq4Var.m541c(30, new b35(r35Var, z, (byte) 3));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: p */
    public final void mo1084p(zb6 zb6Var) {
        this.f18996k.f29900i.m539a(zb6Var);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: p0 */
    public final void mo1085p0(zb6 zb6Var) {
        m6504S0();
        du4.m2557q(zb6Var, "listener must not be null");
        this.f18996k.f29900i.m543e(zb6Var);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: q */
    public final long mo1086q() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f283i;
        }
        return -9223372036854775807L;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: q0 */
    public final void mo1087q0(s45 s45Var) {
        m6504S0();
        du4.m2557q(s45Var, "mediaItems must not be null");
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        } else if (r35Var.m9179q(31)) {
            r35Var.m9169f(new s25(r35Var, s45Var, (byte) 1));
            r35Var.m9161I(Collections.singletonList(s45Var), -1, -9223372036854775807L, true);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: r */
    public final int mo1088r() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5994c.f275a.f522e;
        }
        return -1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: r0 */
    public final void mo1089r0(int i, int i2) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0 && i2 >= 0);
            r35Var.m9169f(new x25(r35Var, i, i2, (byte) 2));
            r35Var.m9180v(i, i + 1, i2);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: s */
    public final nj9 mo1090s() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f6003l : nj9.f23951d;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: s0 */
    public final void mo1091s0(final int i, final int i2, final int i3) {
        m6504S0();
        final r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0 && i <= i2 && i3 >= 0);
            r35Var.m9169f(new p35() { // from class: c35
                @Override // p000.p35
                /* JADX INFO: renamed from: b */
                public final void mo92b(dq3 dq3Var, int i4) {
                    dq3Var.mo1296t0(r35Var.f29894c, i4, i, i2, i3);
                }
            });
            r35Var.m9180v(i, i2, i3);
        }
    }

    @Override // p000.bc6
    public final void stop() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring stop().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(3)) {
            r35Var.m9169f(new r25(r35Var, (byte) 12));
            de6 de6Var = r35Var.f29907p;
            a68 a68Var = r35Var.f29907p.f5994c;
            ac6 ac6Var = a68Var.f275a;
            boolean z = a68Var.f276b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a68 a68Var2 = r35Var.f29907p.f5994c;
            long j = a68Var2.f278d;
            long j2 = a68Var2.f275a.f523f;
            int iM5453i = j15.m5453i(j2, j);
            a68 a68Var3 = r35Var.f29907p.f5994c;
            de6 de6VarM2362j = de6Var.m2362j(new a68(ac6Var, z, jElapsedRealtime, j, j2, iM5453i, 0L, a68Var3.f282h, a68Var3.f283i, a68Var3.f275a.f523f));
            r35Var.f29907p = de6VarM2362j;
            if (de6VarM2362j.f5985A != 1) {
                r35Var.f29907p = de6VarM2362j.m2358f(1, de6VarM2362j.f5992a);
                aq4Var.m541c(4, new bf2((byte) 28));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: t */
    public final void mo1092t() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring prepare().");
            return;
        }
        if (r35Var.m9179q(2)) {
            r35Var.m9169f(new r25(r35Var, (byte) 13));
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f5985A == 1) {
                r35Var.m9164L(de6Var.m2358f(de6Var.f6001j.m6432l() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: t0 */
    public final boolean mo1093t0() {
        m6504S0();
        kz8 kz8VarMo1101x0 = mo1101x0();
        return !kz8VarMo1101x0.m6432l() && kz8VarMo1101x0.mo5389j(mo1077l0(), this.f18994i).f17083g;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: u */
    public final void mo1094u() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        } else if (r35Var.m9179q(6)) {
            r35Var.m9169f(new r25(r35Var, (byte) 5));
            if (r35Var.m9176n() != -1) {
                r35Var.m9158F(r35Var.m9176n(), -9223372036854775807L);
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: u0 */
    public final int mo1095u0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f6017z;
        }
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: v */
    public final float mo1096v() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f6005n;
        }
        return 1.0f;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: v0 */
    public final void mo1097v0(List list) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        } else if (r35Var.m9179q(20)) {
            r35Var.m9169f(new v25(r35Var, list, (byte) 0));
            r35Var.m9165a(r35Var.f29907p.f6001j.mo4336k(), list);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: w */
    public final void mo1098w() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (r35Var.m9179q(4)) {
            r35Var.m9169f(new r25(r35Var, (byte) 4));
            r35Var.m9158F(r35.m9149j(r35Var.f29907p), -9223372036854775807L);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: w0 */
    public final int mo1099w0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f5999h;
        }
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: x */
    public final k90 mo1100x() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return !r35Var.m9178p() ? k90.f17433i : r35Var.f29907p.f6008q;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: x0 */
    public final kz8 mo1101x0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return r35Var.m9178p() ? r35Var.f29907p.f6001j : kz8.f18868a;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: y */
    public final void mo1102y(final int i, final boolean z) {
        m6504S0();
        final r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
            return;
        }
        aq4 aq4Var = r35Var.f29900i;
        if (r35Var.m9179q(34)) {
            r35Var.m9169f(new p35() { // from class: a35
                @Override // p000.p35
                /* JADX INFO: renamed from: b */
                public final void mo92b(dq3 dq3Var, int i2) {
                    dq3Var.mo1283m0(r35Var.f29894c, i2, z, i);
                }
            });
            de6 de6Var = r35Var.f29907p;
            if (de6Var.f6012u != z) {
                r35Var.f29907p = de6Var.m2355c(de6Var.f6011t, z);
                aq4Var.m541c(30, new b35(r35Var, z, (byte) 0));
                aq4Var.m540b();
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: y0 */
    public final boolean mo1103y0() {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (r35Var.m9178p()) {
            return r35Var.f29907p.f6012u;
        }
        return false;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: z */
    public final f52 mo1104z() {
        m6504S0();
        r35 r35Var = this.f18996k;
        return !r35Var.m9178p() ? f52.f8833e : r35Var.f29907p.f6010s;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: z0 */
    public final void mo1105z0(int i, s45 s45Var) {
        m6504S0();
        r35 r35Var = this.f18996k;
        if (!r35Var.m9178p()) {
            C0863x8.m11952a0("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        } else if (r35Var.m9179q(20)) {
            du4.m2555o(i >= 0);
            r35Var.m9169f(new t25(r35Var, i, s45Var, (byte) 0));
            r35Var.m9157C(i, i + 1, ms3.m7323n(s45Var));
        }
    }
}
