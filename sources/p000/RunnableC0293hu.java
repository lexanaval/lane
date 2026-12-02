package p000;

import java.util.function.IntConsumer;

/* JADX INFO: renamed from: hu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0293hu implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13318i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f13319j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f13320k;

    public /* synthetic */ RunnableC0293hu(Object obj, int i, byte b) {
        this.f13318i = b;
        this.f13319j = obj;
        this.f13320k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f13318i;
        int i = this.f13320k;
        Object obj = this.f13319j;
        switch (b) {
            case 0:
                ((IntConsumer) obj).accept(i);
                break;
            case 1:
                ((IntConsumer) obj).accept(i);
                break;
            default:
                r35 r35Var = (r35) obj;
                p00 p00Var = r35Var.f29902k;
                p00Var.remove(Integer.valueOf(i));
                r35Var.f29903l.delete(i);
                c68 c68Var = r35Var.f29905n;
                if (c68Var != null && c68Var.f3776a.f5602c < 5 && p00Var.isEmpty()) {
                    r35Var.f29904m.postDelayed(new u25(r35Var, (byte) 0), 500L);
                    break;
                }
                break;
        }
    }
}
