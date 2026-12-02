package p000;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t3a {

    /* JADX INFO: renamed from: g */
    public static final Object f33313g = new Object();

    /* JADX INFO: renamed from: h */
    public static t3a f33314h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f33315i;

    /* JADX INFO: renamed from: a */
    public final HashMap f33316a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f33317b;

    /* JADX INFO: renamed from: c */
    public volatile gz9 f33318c;

    /* JADX INFO: renamed from: d */
    public final vk1 f33319d;

    /* JADX INFO: renamed from: e */
    public final short f33320e;

    /* JADX INFO: renamed from: f */
    public final int f33321f;

    public t3a(Context context, Looper looper) {
        r3a r3aVar = new r3a(this, (byte) 1);
        this.f33317b = context.getApplicationContext();
        gz9 gz9Var = new gz9(looper, r3aVar);
        Looper.getMainLooper();
        this.f33318c = gz9Var;
        this.f33319d = vk1.m11046z();
        this.f33320e = (short) 5000;
        this.f33321f = 300000;
    }

    /* JADX INFO: renamed from: a */
    public final ok1 m10056a(o3a o3aVar, b2a b2aVar, String str) {
        ok1 ok1VarM8640a;
        HashMap map = this.f33316a;
        synchronized (map) {
            q3a q3aVar = (q3a) map.get(o3aVar);
            if (q3aVar == null) {
                q3aVar = new q3a(this, o3aVar);
                q3aVar.f28311a.put(b2aVar, b2aVar);
                ok1VarM8640a = q3aVar.m8640a(str);
                map.put(o3aVar, q3aVar);
            } else {
                this.f33318c.removeMessages(0, o3aVar);
                if (q3aVar.f28311a.containsKey(b2aVar)) {
                    String string = o3aVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                q3aVar.f28311a.put(b2aVar, b2aVar);
                byte b = q3aVar.f28312b;
                if (b == 1) {
                    b2aVar.onServiceConnected(q3aVar.f28316f, q3aVar.f28314d);
                } else if (b == 2) {
                    ok1VarM8640a = q3aVar.m8640a(str);
                }
                ok1VarM8640a = null;
            }
            if (q3aVar.f28313c) {
                return ok1.f25696n;
            }
            if (ok1VarM8640a == null) {
                ok1VarM8640a = new ok1(-1, null, null);
            }
            return ok1VarM8640a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10057b(String str, ServiceConnection serviceConnection, boolean z) {
        o3a o3aVar = new o3a(str, z);
        tt4.m10388n(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f33316a;
        synchronized (map) {
            q3a q3aVar = (q3a) map.get(o3aVar);
            if (q3aVar == null) {
                String string = o3aVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            if (!q3aVar.f28311a.containsKey(serviceConnection)) {
                String string2 = o3aVar.toString();
                StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(string2);
                throw new IllegalStateException(sb2.toString());
            }
            q3aVar.f28311a.remove(serviceConnection);
            if (q3aVar.f28311a.isEmpty()) {
                this.f33318c.sendMessageDelayed(this.f33318c.obtainMessage(0, o3aVar), this.f33320e);
            }
        }
    }
}
