package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq4 {

    /* JADX INFO: renamed from: a */
    public final Thread f1474a;

    /* JADX INFO: renamed from: b */
    public final vp8 f1475b;

    /* JADX INFO: renamed from: c */
    public final yp4 f1476c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArraySet f1477d;

    /* JADX INFO: renamed from: e */
    public final ArrayDeque f1478e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque f1479f;

    /* JADX INFO: renamed from: g */
    public final Object f1480g;

    /* JADX INFO: renamed from: h */
    public boolean f1481h;

    /* JADX INFO: renamed from: i */
    public final boolean f1482i;

    public aq4(Looper looper, yp4 yp4Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f1474a = looper.getThread();
        this.f1477d = copyOnWriteArraySet;
        this.f1476c = yp4Var;
        this.f1480g = new Object();
        this.f1478e = new ArrayDeque();
        this.f1479f = new ArrayDeque();
        this.f1475b = new vp8(new Handler(looper, new wp4(this, (byte) 0)));
        this.f1482i = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m539a(Object obj) {
        synchronized (this.f1480g) {
            if (this.f1481h) {
                return;
            }
            this.f1477d.add(new zp4(obj));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m540b() {
        up8 up8Var;
        m544f();
        if (this.f1479f.isEmpty()) {
            return;
        }
        if (this.f1476c != null) {
            vp8 vp8Var = this.f1475b;
            vp8Var.getClass();
            if (!vp8Var.f37426a.hasMessages(1)) {
                vp8 vp8Var2 = this.f1475b;
                vp8Var2.getClass();
                ArrayList arrayList = vp8.f37425b;
                synchronized (arrayList) {
                    up8Var = arrayList.isEmpty() ? new up8() : (up8) arrayList.remove(arrayList.size() - 1);
                }
                Message messageObtainMessage = vp8Var2.f37426a.obtainMessage(1);
                up8Var.getClass();
                Handler handler = vp8Var2.f37426a;
                messageObtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(messageObtainMessage);
                synchronized (arrayList) {
                    if (arrayList.size() < 50) {
                        arrayList.add(up8Var);
                    }
                }
            }
        }
        boolean zIsEmpty = this.f1478e.isEmpty();
        this.f1478e.addAll(this.f1479f);
        this.f1479f.clear();
        if (zIsEmpty) {
            while (!this.f1478e.isEmpty()) {
                ((Runnable) this.f1478e.peekFirst()).run();
                this.f1478e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m541c(int i, xp4 xp4Var) {
        m544f();
        this.f1479f.add(new hg1(new CopyOnWriteArraySet(this.f1477d), i, xp4Var, (byte) 2));
    }

    /* JADX INFO: renamed from: d */
    public final void m542d() {
        m544f();
        synchronized (this.f1480g) {
            this.f1481h = true;
        }
        for (zp4 zp4Var : this.f1477d) {
            yp4 yp4Var = this.f1476c;
            zp4Var.f43724d = true;
            if (yp4Var != null && zp4Var.f43723c) {
                zp4Var.f43723c = false;
                yp4Var.mo1147b(zp4Var.f43721a, zp4Var.f43722b.m11996d());
            }
        }
        this.f1477d.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m543e(Object obj) {
        m544f();
        CopyOnWriteArraySet<zp4> copyOnWriteArraySet = this.f1477d;
        for (zp4 zp4Var : copyOnWriteArraySet) {
            if (zp4Var.f43721a.equals(obj)) {
                zp4Var.f43724d = true;
                yp4 yp4Var = this.f1476c;
                if (yp4Var != null && zp4Var.f43723c) {
                    zp4Var.f43723c = false;
                    yp4Var.mo1147b(zp4Var.f43721a, zp4Var.f43722b.m11996d());
                }
                copyOnWriteArraySet.remove(zp4Var);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m544f() {
        if (this.f1482i) {
            du4.m2560t(Thread.currentThread() == this.f1474a);
        }
    }
}
