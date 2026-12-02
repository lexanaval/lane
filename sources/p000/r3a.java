package p000;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r3a implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f29948a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29949b;

    public /* synthetic */ r3a(Object obj, byte b) {
        this.f29948a = b;
        this.f29949b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.f29948a) {
            case 0:
                int i = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
                    sb.append("Received response to request: ");
                    sb.append(i);
                    Log.d("MessengerIpcClient", sb.toString());
                }
                s3a s3aVar = (s3a) this.f29949b;
                synchronized (s3aVar) {
                    SparseArray sparseArray = s3aVar.f31532e;
                    w3a w3aVar = (w3a) sparseArray.get(i);
                    if (w3aVar != null) {
                        sparseArray.remove(i);
                        s3aVar.m9580d();
                        Bundle data = message.getData();
                        if (!data.getBoolean("unsupported", false)) {
                            switch (w3aVar.f38092e) {
                                case 0:
                                    if (!data.getBoolean("ack", false)) {
                                        w3aVar.m11335c(new ri0("Invalid response to one way request", null));
                                    } else {
                                        w3aVar.m11334b(null);
                                    }
                                    break;
                                default:
                                    Bundle bundle = data.getBundle("data");
                                    if (bundle == null) {
                                        bundle = Bundle.EMPTY;
                                    }
                                    w3aVar.m11334b(bundle);
                                    break;
                            }
                        } else {
                            w3aVar.m11335c(new ri0("Not supported by GmsCore", null));
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                        sb2.append("Received response for unknown request: ");
                        sb2.append(i);
                        Log.w("MessengerIpcClient", sb2.toString());
                    }
                }
                return true;
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    t3a t3aVar = (t3a) this.f29949b;
                    synchronized (t3aVar.f33316a) {
                        o3a o3aVar = (o3a) message.obj;
                        q3a q3aVar = (q3a) t3aVar.f33316a.get(o3aVar);
                        if (q3aVar != null && q3aVar.f28311a.isEmpty()) {
                            if (q3aVar.f28313c) {
                                o3a o3aVar2 = q3aVar.f28315e;
                                t3a t3aVar2 = q3aVar.f28317g;
                                t3aVar2.f33318c.removeMessages(1, o3aVar2);
                                t3aVar2.f33319d.m11059M(t3aVar2.f33317b, q3aVar);
                                q3aVar.f28313c = false;
                                q3aVar.f28312b = (byte) 2;
                            }
                            t3aVar.f33316a.remove(o3aVar);
                        }
                        break;
                    }
                    return true;
                }
                if (i2 != 1) {
                    return false;
                }
                t3a t3aVar3 = (t3a) this.f29949b;
                synchronized (t3aVar3.f33316a) {
                    o3a o3aVar3 = (o3a) message.obj;
                    q3a q3aVar2 = (q3a) t3aVar3.f33316a.get(o3aVar3);
                    if (q3aVar2 != null && q3aVar2.f28312b == 3) {
                        String strValueOf = String.valueOf(o3aVar3);
                        StringBuilder sb3 = new StringBuilder(strValueOf.length() + 47);
                        sb3.append("Timeout waiting for ServiceConnection callback ");
                        sb3.append(strValueOf);
                        Log.e("GmsClientSupervisor", sb3.toString(), new Exception());
                        ComponentName componentName2 = q3aVar2.f28316f;
                        if (componentName2 == null) {
                            o3aVar3.getClass();
                        } else {
                            componentName = componentName2;
                        }
                        if (componentName == null) {
                            o3aVar3.getClass();
                            componentName = new ComponentName("com.google.android.gms", "unknown");
                        }
                        q3aVar2.onServiceDisconnected(componentName);
                    }
                    break;
                }
                return true;
        }
    }
}
