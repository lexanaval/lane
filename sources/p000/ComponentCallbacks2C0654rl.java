package p000;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: rl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C0654rl implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30688i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f30689j;

    public /* synthetic */ ComponentCallbacks2C0654rl(Object obj, byte b) {
        this.f30688i = b;
        this.f30689j = obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.f30688i) {
            case 0:
                return;
            default:
                C0917yp c0917yp = (C0917yp) this.f30689j;
                synchronized (c0917yp) {
                    if (((ff7) ((WeakReference) c0917yp.f42171b).get()) == null) {
                        c0917yp.m12701h();
                    }
                    break;
                }
                return;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.f30688i) {
            case 0:
                break;
            default:
                onTrimMemory(80);
                break;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        jf7 jf7VarM3495c;
        long jM4389c;
        switch (this.f30688i) {
            case 0:
                if (i >= 40) {
                    ((C0728tl) this.f30689j).m10334d();
                    return;
                }
                return;
            default:
                C0917yp c0917yp = (C0917yp) this.f30689j;
                synchronized (c0917yp) {
                    ff7 ff7Var = (ff7) ((WeakReference) c0917yp.f42171b).get();
                    if (ff7Var != null) {
                        df7 df7Var = ff7Var.f9312a;
                        if (i >= 40) {
                            jf7 jf7VarM3495c2 = ff7Var.m3495c();
                            if (jf7VarM3495c2 != null) {
                                synchronized (jf7VarM3495c2.f16166c) {
                                    ((h66) jf7VarM3495c2.f16164a.f13377c).m4393i(-1L);
                                    tf1 tf1Var = jf7VarM3495c2.f16165b;
                                    tf1Var.f33880j = 0;
                                    ((LinkedHashMap) tf1Var.f33881k).clear();
                                }
                            }
                        } else if (i >= 20) {
                            ((C0880xp) c0917yp.f42172c).m12292a(df7Var.f6057a);
                        } else if (i >= 10 && (jf7VarM3495c = ff7Var.m3495c()) != null) {
                            synchronized (jf7VarM3495c.f16166c) {
                                jM4389c = ((h66) jf7VarM3495c.f16164a.f13377c).m4389c();
                            }
                            long j = jM4389c / 2;
                            synchronized (jf7VarM3495c.f16166c) {
                                ((h66) jf7VarM3495c.f16164a.f13377c).m4393i(j);
                            }
                        }
                    } else {
                        c0917yp.m12701h();
                    }
                }
                return;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m9316b() {
    }

    /* JADX INFO: renamed from: a */
    private final void m9315a(Configuration configuration) {
    }
}
