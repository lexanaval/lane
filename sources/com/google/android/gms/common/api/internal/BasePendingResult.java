package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p000.C0584pq;
import p000.hv0;
import p000.hy9;
import p000.hz9;
import p000.sq7;
import p000.tt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends sq7> {

    /* JADX INFO: renamed from: j */
    public static final C0584pq f4795j = new C0584pq((byte) 3);

    /* JADX INFO: renamed from: e */
    public sq7 f4800e;

    /* JADX INFO: renamed from: f */
    public Status f4801f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f4802g;

    /* JADX INFO: renamed from: h */
    public boolean f4803h;

    /* JADX INFO: renamed from: a */
    public final Object f4796a = new Object();

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f4797b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    public final ArrayList f4798c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f4799d = new AtomicReference();

    /* JADX INFO: renamed from: i */
    public boolean f4804i = false;

    public BasePendingResult(hy9 hy9Var) {
        new hv0(hy9Var != null ? hy9Var.f13507a.f5838g : Looper.getMainLooper(), (byte) 0);
        new WeakReference(hy9Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m1937a(hz9 hz9Var) {
        synchronized (this.f4796a) {
            if (m1940d()) {
                hz9Var.m4807a(this.f4801f);
            } else {
                this.f4798c.add(hz9Var);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1939c(Status status) {
        synchronized (this.f4796a) {
            if (!m1940d()) {
                m1941e(mo1938b(status));
                this.f4803h = true;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1940d() {
        return this.f4797b.getCount() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m1941e(sq7 sq7Var) {
        synchronized (this.f4796a) {
            if (this.f4803h) {
                return;
            }
            m1940d();
            tt4.m10389o("Results have already been set", !m1940d());
            tt4.m10389o("Result has already been consumed", !this.f4802g);
            this.f4800e = sq7Var;
            this.f4801f = sq7Var.mo1936a();
            this.f4797b.countDown();
            ArrayList arrayList = this.f4798c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((hz9) arrayList.get(i)).m4807a(this.f4801f);
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ sq7 mo1938b(Status status) {
        return status;
    }
}
