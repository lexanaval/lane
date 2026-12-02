package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w75 implements n85, tl1, gs5, xp4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38330i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f38331j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f38332k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w75(pa8 pa8Var, int i) {
        this.f38330i = (byte) 4;
        this.f38332k = pa8Var;
        this.f38331j = i;
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        ((kh6) obj).mo1068g0((k90) this.f38332k, this.f38331j);
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        SharedPreferences.Editor editorEdit = qp4.m8858q((Context) this.f38332k).edit();
        editorEdit.putBoolean("proxy_retention", this.f38331j);
        editorEdit.apply();
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ((zb6) obj).mo1483z(((pa8) this.f38332k).f27045v, this.f38331j ? 1 : 0);
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        byte b = this.f38330i;
        long jMo1043P0 = -9223372036854775807L;
        int iMo1077l0 = -1;
        boolean z = this.f38331j;
        Object obj = this.f38332k;
        switch (b) {
            case 0:
                try {
                    fl7 fl7VarM7323n = ms3.m7323n(s45.m9583a(o55Var.f24851c, (Bundle) obj));
                    if (!z) {
                        n65Var.m7445x();
                        iMo1077l0 = n65Var.f23357t.mo1077l0();
                        n65Var.m7445x();
                        jMo1043P0 = n65Var.f23357t.mo1043P0();
                    }
                    return n65Var.m7440s(o55Var, fl7VarM7323n, iMo1077l0, jMo1043P0);
                } catch (RuntimeException e) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return AbstractC0021ak.m350s(e);
                }
            default:
                try {
                    fl7 fl7VarM11800v = x11.m11800v(new r75(o55Var, (byte) 0), y11.m12384a((IBinder) obj));
                    if (!z) {
                        n65Var.m7445x();
                        iMo1077l0 = n65Var.f23357t.mo1077l0();
                        n65Var.m7445x();
                        jMo1043P0 = n65Var.f23357t.mo1043P0();
                    }
                    return n65Var.m7440s(o55Var, fl7VarM11800v, iMo1077l0, jMo1043P0);
                } catch (RuntimeException e2) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return AbstractC0021ak.m350s(e2);
                }
        }
    }

    public /* synthetic */ w75(Object obj, boolean z, byte b) {
        this.f38330i = b;
        this.f38332k = obj;
        this.f38331j = z;
    }
}
