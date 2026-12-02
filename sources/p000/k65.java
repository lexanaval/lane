package p000;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k65 extends Handler {

    /* JADX INFO: renamed from: a */
    public boolean f17362a;

    /* JADX INFO: renamed from: b */
    public boolean f17363b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n65 f17364c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k65(n65 n65Var, Looper looper) {
        super(looper);
        this.f17364c = n65Var;
        this.f17362a = true;
        this.f17363b = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m6025a(boolean z, boolean z2) {
        boolean z3 = false;
        this.f17362a = this.f17362a && z;
        if (this.f17363b && z2) {
            z3 = true;
        }
        this.f17363b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ms3 ms3Var;
        n00 n00Var;
        int i;
        o55 o55Var;
        int iM11607e;
        n65 n65Var = this.f17364c;
        q85 q85Var = n65Var.f23344g;
        boolean z = true;
        if (message.what != 1) {
            b85.m933a(message.what, "Invalid message what=");
            return;
        }
        de6 de6Var = n65Var.f23356s;
        n65Var.m7445x();
        kz8 kz8VarM6313d1 = n65Var.f23357t.m6313d1();
        n65Var.m7445x();
        de6 de6VarM2365m = de6Var.m2365m(kz8VarM6313d1, n65Var.f23357t.m6311b1(), n65Var.f23356s.f6002k);
        n65Var.f23356s = de6VarM2365m;
        boolean z2 = this.f17362a;
        boolean z3 = this.f17363b;
        de6 de6VarM8680M0 = q85Var.m8680M0(de6VarM2365m);
        oa1 oa1Var = q85Var.f28501e;
        de6 de6VarM8679L0 = q85Var.m8679L0(de6VarM8680M0);
        b79 b79Var = de6VarM8679L0.f5990F;
        kz8 kz8Var = de6VarM8679L0.f6001j;
        ms3 ms3VarM7924w = oa1Var.m7924w();
        n00 n00Var2 = (n00) oa1Var.f25077k;
        int i2 = 0;
        while (i2 < ms3VarM7924w.size()) {
            o55 o55Var2 = (o55) ms3VarM7924w.get(i2);
            try {
                if (oa1Var.m7892I(o55Var2)) {
                    oa1Var.m7909a0();
                    hk1 hk1Var = (hk1) n00Var2.get(o55Var2);
                    hk1Var.getClass();
                    kz8 kz8Var2 = hk1Var.f12946h;
                    oa1Var.m7909a0();
                    hk1 hk1Var2 = (hk1) n00Var2.get(o55Var2);
                    hk1Var2.getClass();
                    b79 b79Var2 = hk1Var2.f12947i;
                    boolean z4 = (z2 && kz8Var.equals(kz8Var2)) ? z : false;
                    boolean z5 = (z3 && b79Var.equals(b79Var2)) ? z : false;
                    wo2 wo2VarM7888D = oa1Var.m7888D(o55Var2);
                    if (wo2VarM7888D == null) {
                        if (!n65Var.m7432j(o55Var2)) {
                            break;
                        } else {
                            iM11607e = 0;
                        }
                    } else {
                        iM11607e = wo2VarM7888D.m11607e();
                    }
                    oa1Var.m7909a0();
                    oa1Var.m7909a0();
                    oa1Var.m7909a0();
                    hk1 hk1Var3 = (hk1) n00Var2.get(o55Var2);
                    xb6 xb6Var = hk1Var3 != null ? hk1Var3.f12943e : null;
                    n65Var.m7445x();
                    xb6 xb6VarM5464t = j15.m5464t(xb6Var, n65Var.f23357t.mo1067g());
                    ms3Var = ms3VarM7924w;
                    try {
                        n55 n55Var = o55Var2.f24853e;
                        n55Var.getClass();
                        z2 = z2;
                        o55Var = o55Var2;
                        boolean z6 = z4;
                        n65Var = n65Var;
                        n00Var = n00Var2;
                        int i3 = iM11607e;
                        i = i2;
                        try {
                            n55Var.mo5532l(i3, de6VarM8679L0, xb6VarM5464t, z6, z5);
                            kz8 kz8Var3 = z6 ? kz8Var2 : kz8Var;
                            b79 b79Var3 = z5 ? b79Var2 : b79Var;
                            oa1Var.m7909a0();
                            hk1 hk1Var4 = (hk1) n00Var.get(o55Var);
                            if (hk1Var4 != null) {
                                hk1Var4.f12946h = kz8Var3;
                                hk1Var4.f12947i = b79Var3;
                            }
                        } catch (DeadObjectException unused) {
                            q85Var.f28501e.m7899Q(o55Var);
                        } catch (RemoteException e) {
                            e = e;
                            C0863x8.m11954b0("MediaSessionImpl", "Exception in " + o55Var, e);
                        }
                    } catch (DeadObjectException unused2) {
                        n00Var = n00Var2;
                        i = i2;
                        o55Var = o55Var2;
                        q85Var.f28501e.m7899Q(o55Var);
                        i2 = i + 1;
                        z2 = z2;
                        n00Var2 = n00Var;
                        ms3VarM7924w = ms3Var;
                        n65Var = n65Var;
                        z = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        n00Var = n00Var2;
                        i = i2;
                        o55Var = o55Var2;
                        C0863x8.m11954b0("MediaSessionImpl", "Exception in " + o55Var, e);
                        i2 = i + 1;
                        z2 = z2;
                        n00Var2 = n00Var;
                        ms3VarM7924w = ms3Var;
                        n65Var = n65Var;
                        z = true;
                    }
                } else {
                    n65Var = n65Var;
                    z2 = z2;
                    ms3Var = ms3VarM7924w;
                    n00Var = n00Var2;
                    i = i2;
                }
            } catch (DeadObjectException unused3) {
                ms3Var = ms3VarM7924w;
            } catch (RemoteException e3) {
                e = e3;
                ms3Var = ms3VarM7924w;
            }
            i2 = i + 1;
            z2 = z2;
            n00Var2 = n00Var;
            ms3VarM7924w = ms3Var;
            n65Var = n65Var;
            z = true;
        }
        boolean z7 = z;
        this.f17362a = z7;
        this.f17363b = z7;
    }
}
