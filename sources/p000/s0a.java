package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s0a extends gz9 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0102a f31405a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0a(AbstractC0102a abstractC0102a, Looper looper) {
        super(looper, (byte) 2);
        this.f31405a = abstractC0102a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        g0a g0aVar;
        AbstractC0102a abstractC0102a = this.f31405a;
        int i = abstractC0102a.f4828w.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (g0aVar = (g0a) message.obj) != null) {
                synchronized (g0aVar) {
                    g0aVar.f10330a = null;
                }
                AbstractC0102a abstractC0102a2 = g0aVar.f10332c;
                synchronized (abstractC0102a2.f4816k) {
                    abstractC0102a2.f4816k.remove(g0aVar);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !abstractC0102a.m1948m()) {
            g0a g0aVar2 = (g0a) message.obj;
            if (g0aVar2 != null) {
                synchronized (g0aVar2) {
                    g0aVar2.f10330a = null;
                }
                AbstractC0102a abstractC0102a3 = g0aVar2.f10332c;
                synchronized (abstractC0102a3.f4816k) {
                    abstractC0102a3.f4816k.remove(g0aVar2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            abstractC0102a.f4825t = new ok1(message.arg2, null, null);
            if (!abstractC0102a.f4826u) {
                TextUtils.isEmpty(abstractC0102a.mo1378i());
            }
            ok1 ok1Var = abstractC0102a.f4825t;
            if (ok1Var == null) {
                ok1Var = new ok1(8, null, null);
            }
            abstractC0102a.f4814i.mo2111a(ok1Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            ok1 ok1Var2 = abstractC0102a.f4825t;
            if (ok1Var2 == null) {
                ok1Var2 = new ok1(8, null, null);
            }
            abstractC0102a.f4814i.mo2111a(ok1Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            abstractC0102a.f4814i.mo2111a(new ok1(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            abstractC0102a.m1952q(5, null);
            rg2 rg2Var = abstractC0102a.f4819n;
            if (rg2Var != null) {
                ((gc3) rg2Var.f30433j).mo3842P(message.arg2);
            }
            System.currentTimeMillis();
            abstractC0102a.m1951p(5, 1, null);
            return;
        }
        if (i4 == 2 && !abstractC0102a.m1947l()) {
            g0a g0aVar3 = (g0a) message.obj;
            if (g0aVar3 != null) {
                synchronized (g0aVar3) {
                    g0aVar3.f10330a = null;
                }
                AbstractC0102a abstractC0102a4 = g0aVar3.f10332c;
                synchronized (abstractC0102a4.f4816k) {
                    abstractC0102a4.f4816k.remove(g0aVar3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i5);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        g0a g0aVar4 = (g0a) message.obj;
        synchronized (g0aVar4) {
            bool = g0aVar4.f10330a;
            if (g0aVar4.f10331b) {
                String string = g0aVar4.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(string);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            AbstractC0102a abstractC0102a5 = g0aVar4.f10335f;
            int i6 = g0aVar4.f10333d;
            if (i6 != 0) {
                abstractC0102a5.m1952q(1, null);
                Bundle bundle = g0aVar4.f10334e;
                g0aVar4.mo2197b(new ok1(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!g0aVar4.mo2196a()) {
                abstractC0102a5.m1952q(1, null);
                g0aVar4.mo2197b(new ok1(8, null, null));
            }
        }
        synchronized (g0aVar4) {
            g0aVar4.f10331b = true;
        }
        synchronized (g0aVar4) {
            g0aVar4.f10330a = null;
        }
        AbstractC0102a abstractC0102a6 = g0aVar4.f10332c;
        synchronized (abstractC0102a6.f4816k) {
            abstractC0102a6.f4816k.remove(g0aVar4);
        }
    }
}
