package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3a implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17240i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ s3a f17241j;

    public /* synthetic */ k3a(s3a s3aVar, byte b) {
        this.f17240i = b;
        this.f17241j = s3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17240i) {
            case 0:
                s3a s3aVar = this.f17241j;
                synchronized (s3aVar) {
                    if (s3aVar.f31528a == 1) {
                        s3aVar.m9578b("Timed out while binding");
                    }
                    break;
                }
                return;
            case 1:
                break;
            default:
                this.f17241j.m9578b("Service disconnected");
                return;
        }
        while (true) {
            s3a s3aVar2 = this.f17241j;
            synchronized (s3aVar2) {
                if (s3aVar2.f31528a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = s3aVar2.f31531d;
                if (arrayDeque.isEmpty()) {
                    s3aVar2.m9580d();
                    return;
                }
                w3a w3aVar = (w3a) arrayDeque.poll();
                SparseArray sparseArray = s3aVar2.f31532e;
                int i = w3aVar.f38088a;
                sparseArray.put(i, w3aVar);
                ((ScheduledExecutorService) s3aVar2.f31533f.f41260d).schedule(new a93(s3aVar2, w3aVar, (byte) 18), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(w3aVar)));
                }
                y3a y3aVar = s3aVar2.f31533f;
                Messenger messenger = s3aVar2.f31529b;
                byte b = w3aVar.f38090c;
                Message messageObtain = Message.obtain();
                messageObtain.what = b;
                messageObtain.arg1 = i;
                messageObtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", w3aVar.m11333a());
                bundle.putString("pkg", ((Context) y3aVar.f41259c).getPackageName());
                bundle.putBundle("data", w3aVar.f38091d);
                messageObtain.setData(bundle);
                try {
                    gm9 gm9Var = s3aVar2.f31530c;
                    Messenger messenger2 = (Messenger) gm9Var.f11497b;
                    if (messenger2 != null) {
                        messenger2.send(messageObtain);
                    } else {
                        a2a a2aVar = (a2a) gm9Var.f11498c;
                        if (a2aVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        a2aVar.f93i.send(messageObtain);
                    }
                } catch (RemoteException e) {
                    s3aVar2.m9578b(e.getMessage());
                }
            }
        }
    }
}
