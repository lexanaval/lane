package p000;

import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm9 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f11496a;

    /* JADX INFO: renamed from: b */
    public Object f11497b;

    /* JADX INFO: renamed from: c */
    public Object f11498c;

    public gm9(IBinder iBinder) throws RemoteException {
        this.f11496a = (byte) 3;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f11497b = new Messenger(iBinder);
            this.f11498c = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f11498c = new a2a(iBinder);
            this.f11497b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4159a(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = (Map) this.f11497b;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = (Map) this.f11498c;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m1939c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((vq8) entry2.getKey()).m11095c(new C0442lw(status));
            }
        }
    }

    public final String toString() {
        switch (this.f11496a) {
            case 0:
                return "Bounds{lower=" + ((nz3) this.f11497b) + " upper=" + ((nz3) this.f11498c) + "}";
            default:
                return super.toString();
        }
    }

    public gm9(byte b) {
        this.f11496a = b;
        switch (b) {
            case 2:
                break;
            default:
                this.f11497b = Collections.synchronizedMap(new WeakHashMap());
                this.f11498c = Collections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public gm9(nz3 nz3Var, nz3 nz3Var2) {
        this.f11496a = (byte) 0;
        this.f11497b = nz3Var;
        this.f11498c = nz3Var2;
    }

    public gm9(WindowInsetsAnimation.Bounds bounds) {
        this.f11496a = (byte) 0;
        this.f11497b = nz3.m7782c(bounds.getLowerBound());
        this.f11498c = nz3.m7782c(bounds.getUpperBound());
    }
}
