package p000;

import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b25 {

    /* JADX INFO: renamed from: a */
    public final Object f1973a;

    /* JADX INFO: renamed from: b */
    public boolean f1974b;

    /* JADX INFO: renamed from: c */
    public byte f1975c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ c25 f1976d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f1977e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f1978f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ p75 f1979g;

    public b25(p75 p75Var, Object obj, c25 c25Var, String str, Bundle bundle) {
        this.f1979g = p75Var;
        this.f1976d = c25Var;
        this.f1977e = str;
        this.f1978f = bundle;
        this.f1973a = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m834a() {
        if (this.f1974b) {
            bf2.m1145p(this.f1973a, "sendResult() called when either sendResult() or sendError() had already been called for: ");
            return;
        }
        this.f1974b = true;
        Bundle bundle = this.f1978f;
        n00 n00Var = this.f1979g.f26911m;
        c25 c25Var = this.f1976d;
        ct7 ct7Var = c25Var.f3568e;
        String str = c25Var.f3564a;
        ct7Var.getClass();
        Object obj = n00Var.get(((Messenger) ct7Var.f5083j).getBinder());
        String str2 = this.f1977e;
        if (obj != c25Var) {
            C0863x8.m11978y("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
            return;
        }
        if ((this.f1975c & 1) != 0) {
            int i = p75.f26906t;
        }
        try {
            ct7Var.m2125r(bundle, str2, null);
        } catch (RemoteException unused) {
            C0863x8.m11952a0("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
        }
    }
}
