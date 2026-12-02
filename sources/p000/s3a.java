package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s3a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public byte f31528a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f31529b;

    /* JADX INFO: renamed from: c */
    public gm9 f31530c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f31531d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f31532e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ y3a f31533f;

    public s3a(y3a y3aVar) {
        this.f31533f = y3aVar;
        gz9 gz9Var = new gz9(Looper.getMainLooper(), new r3a(this, (byte) 0));
        Looper.getMainLooper();
        this.f31529b = new Messenger(gz9Var);
        this.f31531d = new ArrayDeque();
        this.f31532e = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m9577a(w3a w3aVar) throws Throwable {
        Throwable th;
        s3a s3aVar;
        try {
            try {
                byte b = this.f31528a;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.f31531d.add(w3aVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.f31531d.add(w3aVar);
                        ((ScheduledExecutorService) this.f31533f.f41260d).execute(new k3a(this, (byte) 1));
                        return true;
                    }
                    this.f31531d.add(w3aVar);
                    try {
                        if (this.f31528a != 0) {
                            throw new IllegalStateException();
                        }
                        if (Log.isLoggable("MessengerIpcClient", 2)) {
                            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                        }
                        this.f31528a = (byte) 1;
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        try {
                            vk1 vk1VarM11046z = vk1.m11046z();
                            y3a y3aVar = this.f31533f;
                            try {
                                Context context = (Context) y3aVar.f41259c;
                                s3aVar = this;
                                try {
                                    if (vk1VarM11046z.m11062P(context, context.getClass().getName(), intent, s3aVar, 1)) {
                                        k3a k3aVar = new k3a(s3aVar, (byte) 0);
                                        ((ScheduledExecutorService) y3aVar.f41260d).schedule(k3aVar, 30L, TimeUnit.SECONDS);
                                    } else {
                                        s3aVar.m9578b("Unable to bind to service");
                                    }
                                } catch (SecurityException e) {
                                    e = e;
                                    s3aVar.m9579c("Unable to bind to service", e);
                                }
                                return true;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                throw th;
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            s3aVar = this;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                th = th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m9578b(String str) {
        m9579c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m9579c(String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        byte b = this.f31528a;
        if (b == 0) {
            throw new IllegalStateException();
        }
        if (b != 1 && b != 2) {
            if (b != 3) {
                return;
            }
            this.f31528a = (byte) 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.f31528a = (byte) 4;
        vk1.m11046z().m11059M((Context) this.f31533f.f41259c, this);
        ri0 ri0Var = new ri0(str, securityException);
        ArrayDeque arrayDeque = this.f31531d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((w3a) it.next()).m11335c(ri0Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f31532e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((w3a) sparseArray.valueAt(i)).m11335c(ri0Var);
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m9580d() {
        if (this.f31528a == 2 && this.f31531d.isEmpty() && this.f31532e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f31528a = (byte) 3;
            vk1.m11046z().m11059M((Context) this.f31533f.f41259c, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f31533f.f41260d).execute(new a93(this, iBinder, (byte) 16));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f31533f.f41260d).execute(new k3a(this, (byte) 2));
    }
}
