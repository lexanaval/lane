package p000;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x35 implements z35, do8, m65, n85, tl1, l85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39671i;

    public /* synthetic */ x35(String str, ee7 ee7Var) {
        this.f39671i = (byte) 16;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        switch (this.f39671i) {
            case 0:
                if (r35Var.m9178p()) {
                    l25 l25Var = r35Var.f29892a;
                    l25Var.getClass();
                    du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                    l25Var.f18997l.getClass();
                    return;
                }
                return;
            case 1:
                aq4 aq4Var = r35Var.f29900i;
                aq4Var.m541c(26, new bf2((byte) 26));
                aq4Var.m540b();
                return;
            case 2:
                l25 l25Var2 = r35Var.f29892a;
                Objects.requireNonNull(l25Var2);
                l25Var2.m6506j0(new RunnableC0001a0(l25Var2, (byte) 15));
                return;
            default:
                throw new ClassCastException();
        }
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        kh6 kh6Var = (kh6) obj;
        switch (this.f39671i) {
            case 10:
                kh6Var.mo1017C0();
                break;
            case 11:
                kh6Var.mo1055Z();
                break;
            case 12:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22:
            case 25:
            case 27:
            default:
                kh6Var.mo1037M0();
                break;
            case 13:
                kh6Var.mo1021E0();
                break;
            case 14:
                kh6Var.mo1094u();
                break;
            case 17:
                kh6Var.mo1012A();
                break;
            case 21:
                kh6Var.mo1052W();
                break;
            case 23:
                kh6Var.mo1098w();
                break;
            case 24:
                kh6Var.mo1092t();
                break;
            case 26:
                kh6Var.mo1073j();
                break;
            case 28:
                kh6Var.mo1020E();
                break;
        }
    }

    @Override // p000.l85
    /* JADX INFO: renamed from: b */
    public final void mo6591b(kh6 kh6Var, o55 o55Var, List list) {
        switch (this.f39671i) {
            case 18:
                kh6Var.mo1097v0(list);
                break;
            default:
                kh6Var.mo1097v0(list);
                break;
        }
    }

    @Override // p000.m65
    /* JADX INFO: renamed from: d */
    public final void mo2862d(n55 n55Var, int i) {
        switch (this.f39671i) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                n55Var.getClass();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                n55Var.getClass();
                break;
            default:
                n55Var.mo5528a(i);
                break;
        }
    }

    @Override // p000.do8
    public final Object get() {
        Resources system = Resources.getSystem();
        int dimensionPixelSize = system.getDisplayMetrics().widthPixels;
        try {
            dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
        } catch (Resources.NotFoundException unused) {
        }
        return Integer.valueOf(dimensionPixelSize);
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        switch (this.f39671i) {
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                n65Var.getClass();
                throw new ClassCastException();
            case 9:
                n65Var.getClass();
                throw new ClassCastException();
            case 12:
                return n65Var.m7437p(o55Var);
            case 15:
                n65Var.getClass();
                throw new ClassCastException();
            case 16:
                l55 l55Var = n65Var.f23342e;
                n65Var.m7442u(o55Var);
                l55Var.getClass();
                return AbstractC0021ak.m351t(new b68(-6));
            case 20:
                n65Var.getClass();
                throw new ClassCastException();
            case 22:
                n65Var.getClass();
                throw new ClassCastException();
            case 25:
                n65Var.getClass();
                throw new ClassCastException();
            default:
                n65Var.getClass();
                throw new ClassCastException();
        }
    }

    public /* synthetic */ x35(byte b) {
        this.f39671i = b;
    }

    public /* synthetic */ x35(boolean z, w58 w58Var, Bundle bundle) {
        this.f39671i = (byte) 12;
    }
}
